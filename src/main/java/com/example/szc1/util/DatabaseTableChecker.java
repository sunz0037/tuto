package com.example.szc1.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.*;

/**
 * 数据库表检查工具
 * 用于检查无效表和外键约束
 */
@Component
public class DatabaseTableChecker {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseTableChecker.class);

    @Autowired(required = false)
    private JdbcTemplate jdbcTemplate;

    // 代码中定义的有效表名
    private static final Set<String> VALID_TABLES = Set.of(
            "wechat_users",
            "contact_requests",
            "login_logs",
            "teacher_recruits",
            "student_recruits",
            "favorites"
    );

    @PostConstruct
    public void checkAndReport() {
        if (jdbcTemplate == null) {
            logger.info("JdbcTemplate not configured, skipping database table check");
            return;
        }

        try {
            logger.info("========== Starting database table check ==========");
            
            // 1. 获取所有表
            List<String> allTables = getAllTables();
            logger.info("All tables in database: {}", allTables);
            
            // 2. 找出无效表
            List<String> invalidTables = findInvalidTables(allTables);
            if (invalidTables.isEmpty()) {
                logger.info("No invalid tables found");
            } else {
                logger.warn("Found invalid tables: {}", invalidTables);
                
                // 3. 检查每个无效表的外键
                for (String tableName : invalidTables) {
                    checkForeignKeys(tableName);
                }
            }
            
            // 4. 检查引用无效表的外键
            checkForeignKeysToInvalidTables(invalidTables);
            
            logger.info("========== Database table check completed ==========");
        } catch (Exception e) {
            logger.error("Error checking database tables: {}", e.getMessage(), e);
        }
    }

    /**
     * 获取数据库中的所有表
     */
    private List<String> getAllTables() {
        String sql = "SHOW TABLES";
        return jdbcTemplate.queryForList(sql, String.class);
    }

    /**
     * 找出无效表（不在有效表列表中的表）
     */
    private List<String> findInvalidTables(List<String> allTables) {
        List<String> invalidTables = new ArrayList<>();
        for (String table : allTables) {
            if (!VALID_TABLES.contains(table)) {
                invalidTables.add(table);
            }
        }
        return invalidTables;
    }

    /**
     * 检查指定表的外键约束
     */
    private void checkForeignKeys(String tableName) {
        String sql = "SELECT " +
                "    CONSTRAINT_NAME, " +
                "    COLUMN_NAME, " +
                "    REFERENCED_TABLE_NAME, " +
                "    REFERENCED_COLUMN_NAME " +
                "FROM " +
                "    information_schema.KEY_COLUMN_USAGE " +
                "WHERE " +
                "    TABLE_SCHEMA = DATABASE() " +
                "    AND TABLE_NAME = ? " +
                "    AND REFERENCED_TABLE_NAME IS NOT NULL";
        
        List<Map<String, Object>> foreignKeys = jdbcTemplate.queryForList(sql, tableName);
        
        if (foreignKeys.isEmpty()) {
            logger.info("  Table {} has no foreign key constraints", tableName);
        } else {
            logger.info("  Foreign key constraints for table {}:", tableName);
            for (Map<String, Object> fk : foreignKeys) {
                logger.info("    - {} ({} -> {}.{})", 
                    fk.get("CONSTRAINT_NAME"),
                    fk.get("COLUMN_NAME"),
                    fk.get("REFERENCED_TABLE_NAME"),
                    fk.get("REFERENCED_COLUMN_NAME"));
            }
        }
    }

    /**
     * 检查引用无效表的外键
     */
    private void checkForeignKeysToInvalidTables(List<String> invalidTables) {
        if (invalidTables.isEmpty()) {
            return;
        }
        
        String placeholders = String.join(",", Collections.nCopies(invalidTables.size(), "?"));
        String sql = "SELECT " +
                "    CONSTRAINT_NAME, " +
                "    TABLE_NAME, " +
                "    COLUMN_NAME, " +
                "    REFERENCED_TABLE_NAME " +
                "FROM " +
                "    information_schema.KEY_COLUMN_USAGE " +
                "WHERE " +
                "    TABLE_SCHEMA = DATABASE() " +
                "    AND REFERENCED_TABLE_NAME IN (" + placeholders + ")";
        
        List<Map<String, Object>> foreignKeys = jdbcTemplate.queryForList(sql, invalidTables.toArray());
        
        if (!foreignKeys.isEmpty()) {
            logger.warn("Found foreign keys referencing invalid tables:");
            for (Map<String, Object> fk : foreignKeys) {
                logger.warn("  - Table: {}, Foreign Key: {}, References: {}", 
                    fk.get("TABLE_NAME"),
                    fk.get("CONSTRAINT_NAME"),
                    fk.get("REFERENCED_TABLE_NAME"));
            }
        }
    }
}

