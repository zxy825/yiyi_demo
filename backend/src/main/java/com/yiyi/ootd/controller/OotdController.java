package com.yiyi.ootd.controller;

import com.yiyi.ootd.common.ApiResponse;
import com.yiyi.ootd.dto.AiCommentRequest;
import com.yiyi.ootd.dto.AiCommentResponse;
import com.yiyi.ootd.dto.CreateOotdPostRequest;
import com.yiyi.ootd.dto.OotdPostListResponse;
import com.yiyi.ootd.dto.PublishPostResponse;
import com.yiyi.ootd.service.AiCommentService;
import com.yiyi.ootd.service.OotdPostService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes OOTD publish and square-feed endpoints.
 */
@RestController
@RequestMapping("/api/ootd")
public class OotdController {

    private final AiCommentService aiCommentService;
    private final OotdPostService ootdPostService;

    public OotdController(AiCommentService aiCommentService, OotdPostService ootdPostService) {
        this.aiCommentService = aiCommentService;
        this.ootdPostService = ootdPostService;
    }

    /**
     * Generates one AI fashion comment for the uploaded image.
     *
     * @param request generation request
     * @return AI generation result
     */
    @PostMapping("/ai-comment")
    public ApiResponse<AiCommentResponse> generateAiComment(@Valid @RequestBody AiCommentRequest request) {
        return ApiResponse.success(
                aiCommentService.generateComment(request.getImageUrl(), request.getImagePath(), request.getManualText())
        );
    }

    /**
     * Publishes one OOTD post.
     *
     * @param request publish request
     * @return publish result
     */
    @PostMapping("/posts")
    public ApiResponse<PublishPostResponse> createPost(@Valid @RequestBody CreateOotdPostRequest request) {
        return ApiResponse.success(ootdPostService.publish(request));
    }

    /**
     * Returns the public square feed list.
     *
     * @return public posts
     */
    @GetMapping("/posts")
    public ApiResponse<OotdPostListResponse> listPublicPosts() {
        return ApiResponse.success(ootdPostService.listPublicPosts());
    }
}
