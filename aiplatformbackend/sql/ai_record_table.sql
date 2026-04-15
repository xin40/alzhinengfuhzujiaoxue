CREATE TABLE ai_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    question TEXT COMMENT '学生提问内容',
    ai_answer TEXT COMMENT 'AI返回结果',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
