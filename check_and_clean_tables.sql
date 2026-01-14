-- ============================================
-- 数据库表检查和清理脚本
-- 用途：检查无效表并删除外键约束和表
-- 数据库：tuto
-- ============================================

USE tuto;

-- ============================================
-- 步骤1：查看所有表
-- ============================================
SELECT '当前数据库中的所有表：' AS Info;
SHOW TABLES;

-- ============================================
-- 步骤2：查看所有外键约束
-- ============================================
SELECT '所有外键约束：' AS Info;
SELECT 
    CONSTRAINT_NAME AS '外键名称',
    TABLE_NAME AS '表名',
    COLUMN_NAME AS '列名',
    REFERENCED_TABLE_NAME AS '引用表',
    REFERENCED_COLUMN_NAME AS '引用列'
FROM 
    information_schema.KEY_COLUMN_USAGE
WHERE 
    TABLE_SCHEMA = 'tuto'
    AND REFERENCED_TABLE_NAME IS NOT NULL
ORDER BY 
    TABLE_NAME, CONSTRAINT_NAME;

-- ============================================
-- 步骤3：检查 users 表是否存在（已从代码中删除）
-- ============================================
SELECT '检查 users 表是否存在：' AS Info;
SELECT COUNT(*) AS 'users表存在(1=存在,0=不存在)' 
FROM information_schema.TABLES 
WHERE TABLE_SCHEMA = 'tuto' AND TABLE_NAME = 'users';

-- ============================================
-- 步骤4：删除引用 users 表的外键（如果存在）
-- ============================================
-- 注意：根据实际检查结果执行以下语句

-- 如果 students 表有引用 users 的外键
-- ALTER TABLE students DROP FOREIGN KEY IF EXISTS fk_students_user_id;

-- 如果 wechat_users 表有引用 users 的外键
-- ALTER TABLE wechat_users DROP FOREIGN KEY IF EXISTS fk_wechat_users_user_id;

-- 或者使用动态SQL删除所有引用 users 的外键
SET @sql = NULL;
SELECT GROUP_CONCAT(
    CONCAT('ALTER TABLE ', TABLE_NAME, ' DROP FOREIGN KEY ', CONSTRAINT_NAME, ';')
    SEPARATOR '\n'
) INTO @sql
FROM information_schema.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'tuto'
    AND REFERENCED_TABLE_NAME = 'users';

SELECT @sql AS '删除users表外键的SQL（复制执行）';

-- ============================================
-- 步骤5：删除 users 表（如果存在）
-- ============================================
-- DROP TABLE IF EXISTS users;

-- ============================================
-- 步骤6：检查其他可能的无效表
-- ============================================
-- 代码中定义的有效表：
-- - wechat_users
-- - students
-- - contact_requests
-- - login_logs
-- - teacher_recruits
-- - student_recruits
-- - departments

-- 查看不在有效列表中的表
SELECT '可能的无效表：' AS Info;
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
    AND TABLE_TYPE = 'BASE TABLE';

-- ============================================
-- 步骤7：查看指定表的外键（替换 'table_name'）
-- ============================================
-- SELECT 
--     CONSTRAINT_NAME AS '外键名称',
--     COLUMN_NAME AS '列名',
--     REFERENCED_TABLE_NAME AS '引用表',
--     REFERENCED_COLUMN_NAME AS '引用列'
-- FROM 
--     information_schema.KEY_COLUMN_USAGE
-- WHERE 
--     TABLE_SCHEMA = 'tuto'
--     AND TABLE_NAME = 'table_name'
--     AND REFERENCED_TABLE_NAME IS NOT NULL;

