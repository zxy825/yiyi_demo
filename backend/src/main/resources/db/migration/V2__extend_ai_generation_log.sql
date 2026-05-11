ALTER TABLE ootd_ai_generation_log
    ADD COLUMN model_name VARCHAR(100) NULL AFTER response_text,
    ADD COLUMN use_base64 TINYINT(1) NULL AFTER model_name;
