package com.yiyi.ootd.integration.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yiyi.ootd.common.BusinessException;
import com.yiyi.ootd.config.AiProperties;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Calls Qwen VL through DashScope's OpenAI-compatible chat completions API.
 */
@Component
@RequiredArgsConstructor
public class QwenVlClient {

    private static final Logger log = LoggerFactory.getLogger(QwenVlClient.class);

    private final RestTemplate restTemplate;
    private final AiProperties aiProperties;
    private final ObjectMapper objectMapper;

    /**
     * Sends one image and prompt to the visual model and returns generated text.
     *
     * @param prompt       prompt text
     * @param imageDataUrl base64 data URL
     * @return generated comment
     */
    public String generateComment(String prompt, String imageDataUrl) {
        if (!StringUtils.hasText(aiProperties.getApiKey())) {
            throw new BusinessException("通义千问 API Key 未配置");
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(aiProperties.getApiKey());

        Map<String, Object> requestBody = Map.of(
                "model", aiProperties.getModel(),
                "messages", List.of(
                        Map.of(
                                "role", "system",
                                "content", "你是一名擅长情绪共鸣文案的中文编辑。请基于用户上传的穿搭图片，输出一句短而克制、让用户感觉被理解的哲思文案，不要写成普通穿搭点评。"
                        ),
                        Map.of(
                                "role", "user",
                                "content", List.of(
                                        Map.of(
                                                "type", "image_url",
                                                "image_url", Map.of("url", imageDataUrl)
                                        ),
                                        Map.of("type", "text", "text", prompt)
                                )
                        )
                )
        );

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    aiProperties.getBaseUrl() + aiProperties.getChatPath(),
                    new HttpEntity<>(requestBody, headers),
                    String.class
            );
            return extractContent(response.getBody());
        } catch (HttpStatusCodeException exception) {
            String responseBody = exception.getResponseBodyAsString();
            log.error("Qwen VL call failed, status={}, body={}", exception.getStatusCode(), responseBody);
            throw new BusinessException(extractErrorMessage(responseBody, "视觉模型调用失败"));
        } catch (RestClientException exception) {
            log.error("Qwen VL request failed", exception);
            throw new BusinessException("视觉模型调用失败");
        }
    }

    /**
     * Extracts the generated message content from the API response.
     *
     * @param responseBody raw JSON body
     * @return generated content
     */
    private String extractContent(String responseBody) {
        try {
            JsonNode rootNode = objectMapper.readTree(responseBody);
            JsonNode contentNode = rootNode.path("choices").path(0).path("message").path("content");
            if (contentNode.isTextual() && StringUtils.hasText(contentNode.asText())) {
                return contentNode.asText().trim();
            }

            if (contentNode.isArray() && !contentNode.isEmpty()) {
                JsonNode firstItem = contentNode.get(0);
                JsonNode textNode = firstItem.path("text");
                if (textNode.isTextual() && StringUtils.hasText(textNode.asText())) {
                    return textNode.asText().trim();
                }
            }

            throw new BusinessException("视觉模型返回内容为空");
        } catch (BusinessException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new BusinessException("视觉模型返回解析失败");
        }
    }

    /**
     * Extracts a readable error message from the provider response.
     *
     * @param responseBody raw error body
     * @param fallback     fallback message
     * @return readable error
     */
    private String extractErrorMessage(String responseBody, String fallback) {
        if (!StringUtils.hasText(responseBody)) {
            return fallback;
        }

        try {
            JsonNode rootNode = objectMapper.readTree(responseBody);
            JsonNode messageNode = rootNode.path("error").path("message");
            if (messageNode.isTextual() && StringUtils.hasText(messageNode.asText())) {
                return messageNode.asText();
            }
            JsonNode codeNode = rootNode.path("message");
            if (codeNode.isTextual() && StringUtils.hasText(codeNode.asText())) {
                return codeNode.asText();
            }
            return fallback;
        } catch (Exception exception) {
            return fallback;
        }
    }
}
