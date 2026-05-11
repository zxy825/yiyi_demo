CREATE TABLE IF NOT EXISTS ootd_post (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL DEFAULT 1,
    image_url VARCHAR(512) NOT NULL,
    image_path VARCHAR(512) NOT NULL,
    manual_text VARCHAR(300) NULL,
    ai_comment VARCHAR(500) NULL,
    ai_status VARCHAR(32) NOT NULL,
    visibility VARCHAR(32) NOT NULL,
    publish_status VARCHAR(32) NOT NULL,
    published_at DATETIME NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) NOT NULL DEFAULT 0,
    INDEX idx_visibility_status (visibility, publish_status),
    INDEX idx_created_at (created_at)
);

CREATE TABLE IF NOT EXISTS ootd_ai_generation_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    image_url VARCHAR(512) NOT NULL,
    request_prompt TEXT NOT NULL,
    response_text TEXT NULL,
    status VARCHAR(32) NOT NULL,
    error_message VARCHAR(500) NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_status_created_at (status, created_at)
);
