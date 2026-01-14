-- ============================================
-- 清理无效表和 foreign key 约束脚本
-- 数据库：tuto
-- 用途：删除 users 表及相关的 foreign key 约束
-- ============================================

USE tuto;

-- ============================================
-- 步骤1：查看所有表
-- ============================================
SELECT '=== 当前数据库中的所有表 ===' AS Info;
SHOW TABLES;

-- ============================================
-- 步骤2：检查 users 表是否存在
-- ============================================
SELECT '=== 检查 users 表是否存在 ===' AS Info;
SELECT COUNT(*) AS users_table_exists
FROM information_schema.TABLES 
WHERE TABLE_SCHEMA = 'tuto' AND TABLE_NAME = 'users';

-- ============================================
-- 步骤3：查找所有引用 users 表的外键约束
-- ============================================
SELECT '=== 查找引用 users 表的外键约束 ===' AS Info;
SELECT 
    kcu.TABLE_NAME AS '表名',
    kcu.CONSTRAINT_NAME AS '外键名称',
    kcu.COLUMN_NAME AS '列名',
    kcu.REFERENCED_TABLE_NAME AS '引用表',
    kcu.REFERENCED_COLUMN_NAME AS '引用列'
FROM 
    information_schema.KEY_COLUMN_USAGE kcu
WHERE 
    kcu.TABLE_SCHEMA = 'tuto'
    AND kcu.REFERENCED_TABLE_NAME = 'users'
ORDER BY 
    kcu.TABLE_NAME, kcu.CONSTRAINT_NAME;

-- ============================================
-- 步骤4：删除引用 users 表的外键约束
-- ============================================
-- 注意：根据步骤3的结果，手动执行对应的 ALTER TABLE 语句
-- 示例格式：
-- ALTER TABLE <table_name> DROP FOREIGN KEY <constraint_name>;

-- 如果 students 表有引用 users 的外键（user_id）
-- ALTER TABLE students DROP FOREIGN KEY IF EXISTS fk_students_user_id;
-- ALTER TABLE students DROP FOREIGN KEY IF EXISTS FK_students_user_id;
-- ALTER TABLE students DROP FOREIGN KEY IF EXISTS students_ibfk_1;

-- 如果 wechat_users 表有引用 users 的外键（user_id）
-- ALTER TABLE wechat_users DROP FOREIGN KEY IF EXISTS fk_wechat_users_user_id;
-- ALTER TABLE wechat_users DROP FOREIGN KEY IF EXISTS FK_wechat_users_user_id;
-- ALTER TABLE wechat_users DROP FOREIGN KEY IF EXISTS wechat_users_ibfk_1;

-- ============================================
-- 步骤5：动态生成删除外键的SQL（用于复制执行）
-- ============================================
SELECT '=== 自动生成删除外键的SQL语句 ===' AS Info;
SELECT 
    CONCAT(
        'ALTER TABLE `', TABLE_NAME, '` DROP FOREIGN KEY `', CONSTRAINT_NAME, '`;'
    ) AS '执行此SQL删除外键'
FROM 
    information_schema.KEY_COLUMN_USAGE
WHERE 
    TABLE_SCHEMA = 'tuto'
    AND REFERENCED_TABLE_NAME = 'users';

-- ============================================
-- 步骤6：删除 users 表的列（如果外键已删除但列还在）
-- ============================================
-- 注意：只有在删除外键后才能删除列

-- 如果 students 表有 user_id 列
-- ALTER TABLE students DROP COLUMN IF EXISTS user_id;

-- 如果 wechat_users 表有 user_id 列
-- ALTER TABLE wechat_users DROP COLUMN IF EXISTS user_id;

-- ============================================
-- 步骤7：删除 users 表
-- ============================================
DROP TABLE IF EXISTS users;

-- ============================================
-- 步骤8：验证删除结果
-- ============================================
SELECT '=== 验证：users 表是否已删除 ===' AS Info;
SELECT COUNT(*) AS users_table_exists_after_drop
FROM information_schema.TABLES 
WHERE TABLE_SCHEMA = 'tuto' AND TABLE_NAME = 'users';

SELECT '=== 验证：是否还有引用 users 的外键 ===' AS Info;
SELECT COUNT(*) AS remaining_fk_to_users
FROM information_schema.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'tuto' AND REFERENCED_TABLE_NAME = 'users';

-- ============================================
-- 步骤9：查看其他可能的无效表
-- ============================================
-- 代码中定义的有效表：
--   - wechat_users
--   - students  
--   - contact_requests
--   - login_logs
--   - teacher_recruits
--   - student_recruits
--   - departments

SELECT '=== 可能的无效表（不在代码定义中） ===' AS Info;
SELECT TABLE_NAME AS '表名'
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'tuto'
    AND TABLE_NAME NOT IN (
        'wechat_users',
        'students',
        'contact_requests',
        'login_logs',
        'teacher_recruits',
        'student_recruits',
        'departments'
    )
    AND TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME;

-- ============================================
-- 步骤10：查看当前所有有效的外键关系
-- ============================================
SELECT '=== 当前所有有效的外键关系 ===' AS Info;
SELECT 
    kcu.TABLE_NAME AS '表名',
    kcu.CONSTRAINT_NAME AS '外键名称',
    kcu.COLUMN_NAME AS '列名',
    kcu.REFERENCED_TABLE_NAME AS '引用表',
    kcu.REFERENCED_COLUMN_NAME AS '引用列'
FROM 
    information_schema.KEY_COLUMN_USAGE kcu
WHERE 
    kcu.TABLE_SCHEMA = 'tuto'
    AND kcu.REFERENCED_TABLE_NAME IS NOT NULL
ORDER BY 
    kcu.TABLE_NAME, kcu.CONSTRAINT_NAME;

