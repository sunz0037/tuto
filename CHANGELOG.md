# 更新日志

## [1.0.0] - 2026-01-11

### 新增
- 微信小程序用户管理功能
- 教师招聘和学生招聘信息管理
- 收藏功能
- 联系请求功能
- 登录日志记录
- 全局CORS跨域配置
- 数据库表检查和清理工具

### 优化
- 解决Windows控制台中文乱码问题
- 优化数据库连接配置
- 完善日志编码配置
- 改进项目结构和配置文件

### 修复
- 修复数据库连接访问权限问题
- 修复日志输出编码问题
- 修复IDE项目识别问题

### 清理
- 删除小程序相关文件（应独立成项目）
- 删除临时文件和日志文件
- 删除安装文件和压缩包
- 清理旧编译输出目录
- 整理历史文档到docs目录

### 技术栈
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0
- Gradle 8.14.2
- Java 21
- HikariCP 5.0.1
- Hibernate 6.3.1

### API接口
- `/api/wechat/*` - 微信用户相关接口
- `/api/teacher-recruits/*` - 教师招聘信息接口
- `/api/student-recruits/*` - 学生招聘信息接口
- `/api/favorites/*` - 收藏功能接口
- `/api/contact-requests/*` - 联系请求接口

### 数据库
- 使用MySQL数据库（150.158.115.149:3306/tuto）
- 数据库用户：sunzuser
- 支持自动表结构更新（hibernate.ddl-auto=update）

### 启动方式
- 使用 `start.bat` 或 `start.ps1` 启动（推荐，解决编码问题）
- 使用 `gradlew.bat bootRun` 启动
- 使用 `java -jar build/libs/szc1-1.0.0.jar` 启动
