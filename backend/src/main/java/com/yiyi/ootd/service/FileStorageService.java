package com.yiyi.ootd.service;

import com.yiyi.ootd.common.BusinessException;
import com.yiyi.ootd.config.StorageProperties;
import com.yiyi.ootd.dto.FileUploadResponse;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Base64;
import java.util.Set;
import java.util.UUID;

/**
 * Stores uploaded OOTD images on the local filesystem.
 */
@Service
public class FileStorageService {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".jpg", ".jpeg", ".png", ".webp");

    private final StorageProperties storageProperties;

    public FileStorageService(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    /**
     * Saves one uploaded image to the local disk and returns its public URL.
     *
     * @param file image file
     * @return upload result
     */
    public FileUploadResponse store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("请选择要上传的图片");
        }

        String extension = extractExtension(file.getOriginalFilename());
        LocalDate today = LocalDate.now();
        String relativePath = today.getYear() + "/" + today.getMonthValue() + "/" + today.getDayOfMonth();
        String fileName = UUID.randomUUID() + extension;
        Path targetDirectory = Paths.get(storageProperties.getUploadDir(), relativePath).toAbsolutePath().normalize();
        Path targetPath = targetDirectory.resolve(fileName);

        try {
            Files.createDirectories(targetDirectory);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            throw new BusinessException("图片保存失败");
        }

        String filePath = relativePath + "/" + fileName;
        String fileUrl = storageProperties.getUrlPrefix() + "/" + filePath.replace("\\", "/");
        return new FileUploadResponse(fileUrl, filePath, fileName);
    }

    /**
     * Reads one stored image and converts it to a data URL for vision models.
     *
     * @param filePath relative stored file path
     * @return data URL string
     */
    public String readAsDataUrl(String filePath) {
        if (!StringUtils.hasText(filePath)) {
            throw new BusinessException("图片路径不能为空");
        }

        try {
            Path uploadRootPath = Paths.get(storageProperties.getUploadDir()).toAbsolutePath().normalize();
            Path normalizedFilePath = uploadRootPath.resolve(filePath).normalize();
            if (!normalizedFilePath.startsWith(uploadRootPath)) {
                throw new BusinessException("图片路径不合法");
            }

            if (!Files.exists(normalizedFilePath)) {
                throw new BusinessException("图片文件不存在");
            }

            byte[] fileBytes = Files.readAllBytes(normalizedFilePath);
            String mimeType = resolveMimeType(normalizedFilePath);
            return "data:" + mimeType + ";base64," + Base64.getEncoder().encodeToString(fileBytes);
        } catch (InvalidPathException exception) {
            throw new BusinessException("图片路径不合法");
        } catch (IOException exception) {
            throw new BusinessException("图片读取失败");
        }
    }

    /**
     * Extracts and validates the file extension.
     *
     * @param originalFilename source filename
     * @return normalized extension
     */
    private String extractExtension(String originalFilename) {
        if (!StringUtils.hasText(originalFilename) || !originalFilename.contains(".")) {
            throw new BusinessException("图片格式不支持");
        }

        String extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new BusinessException("仅支持 jpg、jpeg、png、webp 图片");
        }
        return extension;
    }

    /**
     * Resolves the MIME type for an uploaded image.
     *
     * @param filePath image path
     * @return mime type
     */
    private String resolveMimeType(Path filePath) {
        String filename = filePath.getFileName().toString().toLowerCase();
        if (filename.endsWith(".png")) {
            return "image/png";
        }
        if (filename.endsWith(".webp")) {
            return "image/webp";
        }
        return "image/jpeg";
    }
}
