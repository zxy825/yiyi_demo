package com.yiyi.ootd.repository;

import com.yiyi.ootd.domain.entity.OotdPost;
import com.yiyi.ootd.domain.enums.PublishStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Handles persistence for OOTD posts.
 */
public interface OotdPostRepository extends JpaRepository<OotdPost, Long> {

    /**
     * Queries non-deleted public posts by publish status.
     *
     * @param visibility    visibility value
     * @param publishStatus publish status
     * @param deleted       deleted flag
     * @return matching posts
     */
    List<OotdPost> findTop20ByVisibilityAndPublishStatusAndDeletedOrderByCreatedAtDesc(
            String visibility,
            PublishStatus publishStatus,
            Boolean deleted
    );
}

