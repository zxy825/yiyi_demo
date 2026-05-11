package com.yiyi.ootd.domain.entity;

import com.yiyi.ootd.domain.enums.AiStatus;
import com.yiyi.ootd.domain.enums.PublishStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Stores one published OOTD post.
 */
@Getter
@Setter
@Entity
@Table(name = "ootd_post")
public class OotdPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "image_url", nullable = false, length = 512)
    private String imageUrl;

    @Column(name = "image_path", nullable = false, length = 512)
    private String imagePath;

    @Column(name = "manual_text", length = 300)
    private String manualText;

    @Column(name = "ai_comment", length = 500)
    private String aiComment;

    @Enumerated(EnumType.STRING)
    @Column(name = "ai_status", nullable = false, length = 32)
    private AiStatus aiStatus;

    @Column(name = "visibility", nullable = false, length = 32)
    private String visibility;

    @Enumerated(EnumType.STRING)
    @Column(name = "publish_status", nullable = false, length = 32)
    private PublishStatus publishStatus;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted;

    /**
     * Initializes default auditing values before insertion.
     */
    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (deleted == null) {
            this.deleted = Boolean.FALSE;
        }
    }

    /**
     * Refreshes the update timestamp before every update.
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

