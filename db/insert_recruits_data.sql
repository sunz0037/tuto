-- ============================================
-- 招聘信息表数据插入脚本
-- 数据库：tuto
-- 说明：插入学生招聘信息和教师招聘信息的测试数据
-- 注意：执行前请确保 wechat_users 表中已有对应的用户数据
-- ============================================

-- 使用数据库
USE tuto;

-- ============================================
-- 辅助查询：查看 wechat_users 表中的用户ID
-- 执行以下查询可以获取 wechat_user_id 的值
-- ============================================
-- SELECT id, openid, nickname FROM wechat_users;
-- 
-- 如果 wechat_users 表中还没有数据，需要先插入微信用户数据：
-- 可以参考 schema.sql 中的 wechat_users 表结构，或执行以下示例：
-- 
-- INSERT INTO `wechat_users` (`openid`, `nickname`, `gender`, `city`, `province`, `country`, `active`, `created_at`, `updated_at`)
-- VALUES 
-- ('openid_001', '小明', 1, '北京', '北京', '中国', 1, NOW(), NOW()),
-- ('openid_002', '小红', 2, '上海', '上海', '中国', 1, NOW(), NOW());
-- 
-- 然后执行上面的 SELECT 查询获取 id，再修改下面 INSERT 语句中的 wechat_user_id
-- ============================================

-- ============================================
-- 1. 学生招聘信息表（student_recruits）
-- 说明：教师/学生发布的寻找学生的信息
-- ============================================

-- 注意：wechat_user_id 需要根据实际 wechat_users 表中的 id 进行修改
-- 假设 wechat_users 表中有 id=1 和 id=2 的用户

-- 方法1：直接使用数值（需要先查询 wechat_users 表获取 id）
-- 方法2：使用子查询根据 openid 自动获取 wechat_user_id（推荐）
-- 下面示例中使用方法1，如果需要使用方法2，可以将 wechat_user_id 值改为：
-- (SELECT id FROM wechat_users WHERE openid = 'openid_001' LIMIT 1)

-- 学生招聘信息示例 1：数学、物理教师
INSERT INTO `student_recruits` (
    `wechat_user_id`,
    `teacher_gender`,
    `good_subjects`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_area`,
    `salary_range`,
    `payment_method`,
    `introduction`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_school`,
    `teacher_major`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    1,  -- wechat_user_id（请根据实际情况修改）
    '男',
    '数学、物理',
    '硕士',
    '一对一辅导',
    '周末上午9:00-12:00',
    '北京市海淀区',
    '300-500元/小时',
    '按小时结算',
    '我是一名数学硕士，有3年辅导经验，擅长帮助学生提高数学成绩。',
    '王老师',
    '13800138001',
    'teacher_wang',
    '清华大学',
    '应用数学',
    NULL,
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 学生招聘信息示例 2：英语、语文教师
INSERT INTO `student_recruits` (
    `wechat_user_id`,
    `teacher_gender`,
    `good_subjects`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_area`,
    `salary_range`,
    `payment_method`,
    `introduction`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_school`,
    `teacher_major`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    2,  -- wechat_user_id（请根据实际情况修改）
    '女',
    '英语、语文',
    '本科',
    '小班辅导（3-5人）',
    '周一至周五晚上19:00-21:00',
    '上海市浦东新区',
    '200-300元/小时',
    '按周结算',
    '我是一名英语专业毕业生，有2年教学经验，擅长英语听说读写全面提升。',
    '李老师',
    '13900139002',
    'teacher_li',
    '上海交通大学',
    '英语语言文学',
    NULL,
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 学生招聘信息示例 3：化学、生物教师
INSERT INTO `student_recruits` (
    `wechat_user_id`,
    `teacher_gender`,
    `good_subjects`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_area`,
    `salary_range`,
    `payment_method`,
    `introduction`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_school`,
    `teacher_major`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    1,  -- wechat_user_id（请根据实际情况修改）
    '不限',
    '化学、生物',
    '本科',
    '一对一辅导',
    '周六、周日全天',
    '北京市朝阳区',
    '250-400元/小时',
    '按次结算',
    '生物化学专业，有丰富的实验教学经验，能够帮助学生理解复杂的化学和生物概念。',
    '赵老师',
    '13700137003',
    'teacher_zhao',
    '北京理工大学',
    '生物化学',
    '可提供实验辅导',
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 学生招聘信息示例 4：计算机、编程教师
INSERT INTO `student_recruits` (
    `wechat_user_id`,
    `teacher_gender`,
    `good_subjects`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_area`,
    `salary_range`,
    `payment_method`,
    `introduction`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_school`,
    `teacher_major`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    2,  -- wechat_user_id（请根据实际情况修改）
    '男',
    '计算机编程、Python、Java',
    '硕士',
    '线上/线下均可',
    '工作日晚上或周末',
    '上海市徐汇区',
    '350-600元/小时',
    '按月结算',
    '计算机科学硕士，5年编程教学经验，擅长Python、Java等语言教学，帮助学生参加编程竞赛。',
    '刘老师',
    '13600136004',
    'teacher_liu',
    '复旦大学',
    '计算机科学与技术',
    '可提供在线编程环境',
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- ============================================
-- 2. 教师招聘信息表（teacher_recruits）
-- 说明：家长发布的寻找教师的信息
-- ============================================

-- 方法1：直接使用数值（需要先查询 wechat_users 表获取 id）
-- 方法2：使用子查询根据 openid 自动获取 wechat_user_id（推荐）
-- 下面示例中使用方法1，如果需要使用方法2，可以将 wechat_user_id 值改为：
-- (SELECT id FROM wechat_users WHERE openid = 'openid_001' LIMIT 1)

-- 教师招聘信息示例 1：寻找数学教师
INSERT INTO `teacher_recruits` (
    `wechat_user_id`,
    `subject`,
    `student_target`,
    `learning_goal`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_location`,
    `salary_range`,
    `payment_method`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_major`,
    `teacher_gender`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    1,  -- wechat_user_id（请根据实际情况修改）
    '数学',
    '高中一年级学生',
    '提高数学成绩，备战期末考试',
    '本科及以上',
    '一对一辅导',
    '每周一、三、五晚上18:30-20:30',
    '北京市朝阳区',
    '250-400元/小时',
    '按月结算',
    '张女士',
    '13700137001',
    'parent_zhang',
    '数学相关专业',
    '不限',
    NULL,
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 教师招聘信息示例 2：寻找英语教师
INSERT INTO `teacher_recruits` (
    `wechat_user_id`,
    `subject`,
    `student_target`,
    `learning_goal`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_location`,
    `salary_range`,
    `payment_method`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_major`,
    `teacher_gender`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    2,  -- wechat_user_id（请根据实际情况修改）
    '英语',
    '初中三年级学生',
    '提高英语听说能力，备战中考',
    '本科及以上',
    '一对一辅导',
    '每周二、四、六上午10:00-12:00',
    '上海市徐汇区',
    '200-350元/小时',
    '按次结算',
    '王先生',
    '13600136002',
    'parent_wang',
    '英语相关专业',
    '不限',
    NULL,
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 教师招聘信息示例 3：寻找物理教师
INSERT INTO `teacher_recruits` (
    `wechat_user_id`,
    `subject`,
    `student_target`,
    `learning_goal`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_location`,
    `salary_range`,
    `payment_method`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_major`,
    `teacher_gender`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    1,  -- wechat_user_id（请根据实际情况修改）
    '物理',
    '高中二年级学生',
    '强化物理基础知识，提高解题能力，准备物理竞赛',
    '硕士及以上',
    '一对一辅导',
    '每周日14:00-17:00',
    '北京市海淀区',
    '300-500元/小时',
    '按月结算',
    '李女士',
    '13500135005',
    'parent_li',
    '物理学相关专业',
    '不限',
    '需要有竞赛辅导经验',
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 教师招聘信息示例 4：寻找语文教师
INSERT INTO `teacher_recruits` (
    `wechat_user_id`,
    `subject`,
    `student_target`,
    `learning_goal`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_location`,
    `salary_range`,
    `payment_method`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_major`,
    `teacher_gender`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    2,  -- wechat_user_id（请根据实际情况修改）
    '语文',
    '小学五年级学生',
    '提高阅读理解能力，加强作文写作训练',
    '本科及以上',
    '一对一辅导',
    '每周六上午9:00-11:00',
    '上海市浦东新区',
    '150-250元/小时',
    '按周结算',
    '陈先生',
    '13400134006',
    'parent_chen',
    '汉语言文学相关专业',
    '不限',
    '需要有小学教学经验',
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- 教师招聘信息示例 5：寻找化学教师
INSERT INTO `teacher_recruits` (
    `wechat_user_id`,
    `subject`,
    `student_target`,
    `learning_goal`,
    `teacher_education`,
    `teaching_format`,
    `teaching_time`,
    `teaching_location`,
    `salary_range`,
    `payment_method`,
    `contact_name`,
    `contact_phone`,
    `contact_wechat`,
    `teacher_major`,
    `teacher_gender`,
    `remark`,
    `status`,
    `deleted`,
    `created_at`,
    `updated_at`
) VALUES (
    1,  -- wechat_user_id（请根据实际情况修改）
    '化学',
    '高中三年级学生',
    '巩固化学基础，提高实验操作能力，备战高考',
    '本科及以上',
    '一对一辅导',
    '每周一、三、五晚上19:00-21:00',
    '北京市西城区',
    '280-450元/小时',
    '按月结算',
    '周女士',
    '13300133007',
    'parent_zhou',
    '化学相关专业',
    '不限',
    '希望有实验操作指导',
    1,  -- status: 1-发布中
    0,  -- deleted: 0-未删除
    NOW(),
    NOW()
);

-- ============================================
-- 数据插入完成
-- ============================================

-- 查询验证数据
-- SELECT COUNT(*) FROM student_recruits;
-- SELECT COUNT(*) FROM teacher_recruits;
