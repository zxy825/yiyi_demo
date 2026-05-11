package com.yiyi.ootd.service;

import com.yiyi.ootd.common.BusinessException;
import com.yiyi.ootd.domain.entity.OotdAiGenerationLog;
import com.yiyi.ootd.domain.enums.AiStatus;
import com.yiyi.ootd.config.AiProperties;
import com.yiyi.ootd.dto.AiCommentResponse;
import com.yiyi.ootd.integration.ai.QwenVlClient;
import com.yiyi.ootd.repository.OotdAiGenerationLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Orchestrates AI comment generation for uploaded OOTD images.
 */
@Service
public class AiCommentService {

    private final QwenVlClient qwenVlClient;
    private final OotdAiGenerationLogRepository aiGenerationLogRepository;
    private final FileStorageService fileStorageService;
    private final AiProperties aiProperties;

    public AiCommentService(
            QwenVlClient qwenVlClient,
            OotdAiGenerationLogRepository aiGenerationLogRepository,
            FileStorageService fileStorageService,
            AiProperties aiProperties
    ) {
        this.qwenVlClient = qwenVlClient;
        this.aiGenerationLogRepository = aiGenerationLogRepository;
        this.fileStorageService = fileStorageService;
        this.aiProperties = aiProperties;
    }

    /**
     * Generates a comment and converts all failures into stable frontend states.
     *
     * @param imageUrl   image url
     * @param imagePath  local image path
     * @param manualText manual story text
     * @return generation result
     */
    public AiCommentResponse generateComment(String imageUrl, String imagePath, String manualText) {
        String prompt = buildPrompt(manualText);
        OotdAiGenerationLog log = new OotdAiGenerationLog();
        log.setImageUrl(imageUrl);
        log.setRequestPrompt(prompt);
        log.setModelName(aiProperties.getModel());
        log.setUseBase64(Boolean.TRUE);

        try {
            String imageDataUrl = fileStorageService.readAsDataUrl(imagePath);
            String comment = qwenVlClient.generateComment(prompt, imageDataUrl);
            log.setStatus(AiStatus.SUCCESS.name());
            log.setResponseText(comment);
            aiGenerationLogRepository.save(log);
            return new AiCommentResponse(AiStatus.SUCCESS.name(), comment, null);
        } catch (BusinessException exception) {
            log.setStatus(AiStatus.FAILED.name());
            log.setErrorMessage(exception.getMessage());
            aiGenerationLogRepository.save(log);
            return new AiCommentResponse(AiStatus.FAILED.name(), null, exception.getMessage());
        }
    }

    /**
     * Builds a concise prompt for social-style OOTD commentary.
     *
     * @param manualText user-provided story text
     * @return prompt text
     */
    private String buildPrompt(String manualText) {
        StringBuilder builder = new StringBuilder();
        builder.append("你要为 OOTD 图片生成一句短中文哲思，用于让用户获得被理解、被看见的情绪认同感。");
        builder.append("这不是普通穿搭点评，不要停留在服装款式、颜色、搭配技巧的表层描述，而是根据画面中的穿搭、姿态、氛围和场景，提炼一种用户当下的情绪、人格状态或关系气候。");
        builder.append("输出要求：只输出 1 句；长度控制在 12 到 28 个中文字符；要像一句可以直接放在卡片上的文案；自然、克制、有留白。");
        builder.append("风格参考：城市情绪型、人格身份型、情绪共鸣型、关系氛围型、成长记录型。");
        builder.append("示例语气包括：东京下雨天，总有人穿灰色大衣逃避现实。今天的你像一个拒绝被定义的冷淡诗人。你今天看起来，不太想被世界打扰。像刚结束一段关系的人，却依然保持体面。你最近开始越来越偏爱低饱和颜色了。");
        builder.append("禁止事项：不要输出超过 1 句；不要分点；不要加引号；不要解释原因；不要直接夸好看、时尚、高级；不要编造看不清的细节；不要推断年龄、职业、身材、身份或隐私；不要输出敏感内容。");
        builder.append("如果图片信息有限，优先输出克制的情绪感受句，不要为了完整而写长。");
        if (StringUtils.hasText(manualText)) {
            builder.append("用户补充文案：").append(manualText.trim()).append("。请适度吸收这段语境，让文案更懂用户，但不要复述原文。");
        }
        return builder.toString();
    }
}
