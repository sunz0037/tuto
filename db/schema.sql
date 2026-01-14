-- ============================================
-- 家教平台数据库建表语句
-- 数据库：tuto
-- 字符集：utf8mb4
-- 排序规则：utf8mb4_unicode_ci
-- ============================================

-- 使用数据库
USE tuto;

-- ============================================
-- 1. 微信用户表（wechat_users）
-- ============================================
CREATE TABLE IF NOT EXISTS `wechat_users` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `openid` VARCHAR(100) NOT NULL COMMENT '微信用户唯一标识',
  `unionid` VARCHAR(100) DEFAULT NULL COMMENT '同一用户在不同小程序/公众号下的唯一标识',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '用户昵称',
  `gender` INT DEFAULT NULL COMMENT '用户性别：0-未知，1-男，2-女',
  `language` VARCHAR(200) DEFAULT NULL COMMENT '用户语言',
  `city` VARCHAR(100) DEFAULT NULL COMMENT '用户所在城市',
  `province` VARCHAR(100) DEFAULT NULL COMMENT '用户所在省份',
  `country` VARCHAR(100) DEFAULT NULL COMMENT '用户所在国家',
  `avatar_url` VARCHAR(500) DEFAULT NULL COMMENT '用户头像URL',
  `active` BIT(1) DEFAULT 1 COMMENT '状态：1-激活，0-禁用',
  `created_at` DATETIME DEFAULT NULL COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_openid` (`openid`),
  UNIQUE KEY `uk_unionid` (`unionid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='微信用户表';

-- ============================================
-- 2. 教师招聘信息表（teacher_recruits）
-- ============================================
CREATE TABLE IF NOT EXISTS `teacher_recruits` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `wechat_user_id` BIGINT NOT NULL COMMENT '关联微信用户ID',
  `subject` VARCHAR(50) NOT NULL COMMENT '学科',
  `student_target` VARCHAR(100) NOT NULL COMMENT '授课对象',
  `learning_goal` TEXT NOT NULL COMMENT '学习目标',
  `teacher_education` VARCHAR(50) NOT NULL COMMENT '教师学历要求',
  `teaching_format` VARCHAR(50) NOT NULL COMMENT '授课形式',
  `teaching_time` TEXT NOT NULL COMMENT '授课时间',
  `teaching_location` VARCHAR(200) NOT NULL COMMENT '授课地点',
  `salary_range` VARCHAR(50) NOT NULL COMMENT '薪资标准',
  `payment_method` VARCHAR(50) NOT NULL COMMENT '结算方式',
  `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人称呼',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系手机',
  `contact_wechat` VARCHAR(50) DEFAULT NULL COMMENT '联系微信',
  `teacher_major` VARCHAR(100) NOT NULL COMMENT '专业要求',
  `teacher_gender` VARCHAR(20) NOT NULL COMMENT '性别要求',
  `remark` TEXT DEFAULT NULL COMMENT '其他补充',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-草稿，1-发布中，2-已结束',
  `deleted` BIT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除标识：0-未删除，1-已删除',
  `created_at` DATETIME NOT NULL COMMENT '发布时间',
  `updated_at` DATETIME NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_wechat_user_id` (`wechat_user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_created_at` (`created_at`),
  CONSTRAINT `fk_teacher_recruit_wechat_user` FOREIGN KEY (`wechat_user_id`) REFERENCES `wechat_users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教师招聘信息表';

-- ============================================
-- 3. 学生招聘信息表（student_recruits）
-- ============================================
CREATE TABLE IF NOT EXISTS `student_recruits` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `wechat_user_id` BIGINT NOT NULL COMMENT '关联微信用户ID',
  `teacher_gender` VARCHAR(20) NOT NULL COMMENT '教师性别',
  `good_subjects` VARCHAR(100) NOT NULL COMMENT '擅长授课科目',
  `teacher_education` VARCHAR(50) NOT NULL COMMENT '教师学历',
  `teaching_format` VARCHAR(50) NOT NULL COMMENT '授课形式',
  `teaching_time` TEXT NOT NULL COMMENT '授课时间',
  `teaching_area` VARCHAR(200) NOT NULL COMMENT '授课区域',
  `salary_range` VARCHAR(50) NOT NULL COMMENT '薪资标准',
  `payment_method` VARCHAR(50) NOT NULL COMMENT '结算方式',
  `introduction` TEXT NOT NULL COMMENT '个人简介',
  `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人称呼',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系手机',
  `contact_wechat` VARCHAR(50) NOT NULL COMMENT '联系微信',
  `teacher_school` VARCHAR(100) NOT NULL COMMENT '教师学校',
  `teacher_major` VARCHAR(100) NOT NULL COMMENT '教师专业',
  `remark` TEXT DEFAULT NULL COMMENT '其他补充',
  `status` INT NOT NULL DEFAULT 1 COMMENT '状态：0-草稿，1-发布中，2-已结束',
  `deleted` BIT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除标识：0-未删除，1-已删除',
  `created_at` DATETIME NOT NULL COMMENT '发布时间',
  `updated_at` DATETIME NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_wechat_user_id` (`wechat_user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_created_at` (`created_at`),
  CONSTRAINT `fk_student_recruit_wechat_user` FOREIGN KEY (`wechat_user_id`) REFERENCES `wechat_users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生招聘信息表';

-- ============================================
-- 4. 收藏表（favorites）
-- ============================================
CREATE TABLE IF NOT EXISTS `favorites` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `wechat_user_id` BIGINT NOT NULL COMMENT '微信用户ID',
  `recruit_id` BIGINT NOT NULL COMMENT '招聘信息ID',
  `recruit_type` VARCHAR(20) NOT NULL COMMENT '招聘信息类型：teacher-教师招聘，student-学生招聘',
  `created_at` DATETIME DEFAULT NULL COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_recruit` (`wechat_user_id`, `recruit_id`, `recruit_type`),
  KEY `idx_wechat_user_id` (`wechat_user_id`),
  KEY `idx_recruit` (`recruit_id`, `recruit_type`),
  CONSTRAINT `fk_favorite_wechat_user` FOREIGN KEY (`wechat_user_id`) REFERENCES `wechat_users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';

-- ============================================
-- 5. 登录日志表（login_logs）
-- ============================================
CREATE TABLE IF NOT EXISTS `login_logs` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `wechat_user_id` BIGINT NOT NULL COMMENT '关联微信用户ID',
  `login_time` DATETIME NOT NULL COMMENT '登录时间',
  `ip_address` VARCHAR(50) DEFAULT NULL COMMENT '登录IP地址',
  `user_agent` VARCHAR(500) DEFAULT NULL COMMENT '登录设备信息',
  `status` INT NOT NULL DEFAULT 1 COMMENT '登录状态：0-失败，1-成功',
  `remark` VARCHAR(200) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`id`),
  KEY `idx_wechat_user_id` (`wechat_user_id`),
  KEY `idx_login_time` (`login_time`),
  KEY `idx_status` (`status`),
  CONSTRAINT `fk_login_log_wechat_user` FOREIGN KEY (`wechat_user_id`) REFERENCES `wechat_users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='登录日志表';

-- ============================================
-- 6. 联系请求表（contact_requests）
-- ============================================
CREATE TABLE IF NOT EXISTS `contact_requests` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `recruit_id` BIGINT NOT NULL COMMENT '招聘信息ID',
  `recruit_type` VARCHAR(20) NOT NULL COMMENT '招聘信息类型：teacher-教师招聘，student-学生招聘',
  `requester_openid` VARCHAR(100) NOT NULL COMMENT '请求者的openid',
  `target_openid` VARCHAR(100) NOT NULL COMMENT '目标发布者的openid',
  `status` INT NOT NULL DEFAULT 0 COMMENT '请求状态：0-待处理，1-已同意，2-已拒绝',
  `created_at` DATETIME DEFAULT NULL COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_recruit` (`recruit_id`, `recruit_type`),
  KEY `idx_requester_openid` (`requester_openid`),
  KEY `idx_target_openid` (`target_openid`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='联系请求表';

-- ============================================
-- 建表完成
-- ============================================
