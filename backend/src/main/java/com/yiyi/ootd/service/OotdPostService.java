package com.yiyi.ootd.service;

import com.yiyi.ootd.common.BusinessException;
import com.yiyi.ootd.domain.entity.OotdPost;
import com.yiyi.ootd.domain.enums.AiStatus;
import com.yiyi.ootd.domain.enums.PublishStatus;
import com.yiyi.ootd.domain.enums.VisibilityType;
import com.yiyi.ootd.dto.CreateOotdPostRequest;
import com.yiyi.ootd.dto.OotdPostItemResponse;
import com.yiyi.ootd.dto.OotdPostListResponse;
import com.yiyi.ootd.dto.PublishPostResponse;
import com.yiyi.ootd.repository.OotdPostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Handles publish and square-feed read operations for OOTD posts.
 */
@Service
public class OotdPostService {

    private static final Long DEFAULT_USER_ID = 1L;
    private static final String DEFAULT_USER_NAME = "穿搭爱好者";
    private static final String DEFAULT_AVATAR_URL = "https://picsum.photos/seed/profile/120/120";

    private final OotdPostRepository ootdPostRepository;

    public OotdPostService(OotdPostRepository ootdPostRepository) {
        this.ootdPostRepository = ootdPostRepository;
    }

    /**
     * Persists one OOTD publish request.
     *
     * @param request publish request
     * @return publish result
     */
    @Transactional
    public PublishPostResponse publish(CreateOotdPostRequest request) {
        AiStatus aiStatus = parseAiStatus(request.getAiStatus());
        VisibilityType visibilityType = parseVisibility(request.getVisibility());

        OotdPost post = new OotdPost();
        post.setUserId(DEFAULT_USER_ID);
        post.setImageUrl(request.getImageUrl());
        post.setImagePath(request.getImagePath());
        post.setManualText(trimToNull(request.getManualText()));
        post.setAiComment(trimToNull(request.getAiComment()));
        post.setAiStatus(aiStatus);
        post.setVisibility(visibilityType.getValue());
        post.setPublishStatus(PublishStatus.PUBLISHED);
        post.setPublishedAt(LocalDateTime.now());

        OotdPost savedPost = ootdPostRepository.save(post);
        return new PublishPostResponse(savedPost.getId(), savedPost.getPublishedAt());
    }

    /**
     * Returns the public square feed.
     *
     * @return square feed payload
     */
    @Transactional(readOnly = true)
    public OotdPostListResponse listPublicPosts() {
        List<OotdPostItemResponse> items = ootdPostRepository
                .findTop20ByVisibilityAndPublishStatusAndDeletedOrderByCreatedAtDesc(
                        VisibilityType.PUBLIC.getValue(),
                        PublishStatus.PUBLISHED,
                        Boolean.FALSE
                )
                .stream()
                .map(this::toItemResponse)
                .toList();
        return new OotdPostListResponse(items);
    }

    /**
     * Maps one entity to the frontend card structure.
     *
     * @param post persisted post
     * @return feed card response
     */
    private OotdPostItemResponse toItemResponse(OotdPost post) {
        String displayText = StringUtils.hasText(post.getManualText()) ? post.getManualText() : post.getAiComment();
        if (!StringUtils.hasText(displayText)) {
            displayText = "今日 OOTD";
        }

        return new OotdPostItemResponse(
                post.getId(),
                post.getImageUrl(),
                displayText,
                DEFAULT_USER_NAME,
                DEFAULT_AVATAR_URL,
                "0",
                false
        );
    }

    /**
     * Parses AI status and rejects unsupported values.
     *
     * @param aiStatus raw ai status
     * @return parsed enum
     */
    private AiStatus parseAiStatus(String aiStatus) {
        try {
            return AiStatus.valueOf(aiStatus.toUpperCase());
        } catch (Exception exception) {
            throw new BusinessException("AI 状态不合法");
        }
    }

    /**
     * Parses visibility and rejects unsupported values.
     *
     * @param visibility raw visibility
     * @return parsed enum
     */
    private VisibilityType parseVisibility(String visibility) {
        try {
            return VisibilityType.fromValue(visibility);
        } catch (Exception exception) {
            throw new BusinessException("可见范围不合法");
        }
    }

    /**
     * Converts blank strings to null so the database stores cleaner values.
     *
     * @param value raw string
     * @return trimmed value or null
     */
    private String trimToNull(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        return value.trim();
    }
}
