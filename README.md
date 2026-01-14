# SZC1 家教平台后台管理系统 v1.0.0

基于Spring Boot和Gradle构建的家教平台后台管理系统，提供微信小程序用户管理、教师招聘、学生招聘、收藏、联系请求等功能。

## 版本信息

- **版本**: 1.0.0
- **发布日期**: 2026-01-11
- **Spring Boot**: 3.2.0
- **Java**: 21
- **Gradle**: 8.14.2
- **数据库**: MySQL 8.0

## 技术栈

- **Spring Boot 3.2.0** - 应用框架
- **Spring Data JPA** - 数据持久化
- **Hibernate 6.3.1** - ORM框架
- **MySQL 8.0** - 关系型数据库
- **HikariCP 5.0.1** - 数据库连接池
- **Gradle 8.14.2** - 构建工具
- **Java 21** - 编程语言
- **Swagger/OpenAPI 3** - API文档

## 项目结构

```
szc1/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/szc1/
│       │       ├── Szc1Application.java       # 启动类
│       │       ├── config/                    # 配置类
│       │       │   └── CorsConfig.java        # CORS跨域配置
│       │       ├── controller/                # 控制器层
│       │       │   ├── WechatUserController.java
│       │       │   ├── TeacherRecruitController.java
│       │       │   ├── StudentRecruitController.java
│       │       │   ├── FavoriteController.java
│       │       │   └── ContactRequestController.java
│       │       ├── service/                   # 服务层
│       │       ├── repository/                # 数据访问层
│       │       ├── entity/                    # 实体类
│       │       ├── dto/                       # 数据传输对象
│       │       └── util/                      # 工具类
│       └── resources/
│           ├── application.properties         # 应用配置
│           └── static/                        # 静态资源（前端页面）
├── db/                                        # 数据库脚本
│   ├── schema.sql
│   └── insert_recruits_data.sql
├── docs/                                      # 文档目录
├── build.gradle                               # Gradle构建配置
├── settings.gradle                            # Gradle设置
├── start.bat                                  # Windows启动脚本
├── start.ps1                                  # PowerShell启动脚本
├── .gitignore                                 # Git忽略文件
├── CHANGELOG.md                               # 更新日志
└── README.md                                  # 项目说明
```

## 功能特性

### 核心功能

1. **微信用户管理**
   - 微信登录（code换取openid）
   - 用户信息保存和更新
   - 登录日志记录

2. **招聘信息管理**
   - 教师招聘信息发布和管理
   - 学生招聘信息发布和管理
   - 支持草稿功能

3. **收藏功能**
   - 用户收藏教师/学生招聘信息
   - 收藏列表查询
   - 取消收藏

4. **联系请求**
   - 用户提交联系请求
   - 联系请求管理

5. **数据统计**
   - 用户登录统计
   - 招聘信息统计
   - 收藏统计

## API接口

### 微信用户相关
- `POST /api/wechat/login` - 微信登录（code换取openid）
- `POST /api/wechat/user` - 保存/更新用户信息

### 教师招聘
- `GET /api/teacher-recruits` - 获取教师招聘列表
- `GET /api/teacher-recruits/{id}` - 获取教师招聘详情
- `POST /api/teacher-recruits` - 创建教师招聘
- `PUT /api/teacher-recruits/{id}` - 更新教师招聘
- `DELETE /api/teacher-recruits/{id}` - 删除教师招聘
- `GET /api/teacher-recruits/user/{userId}` - 获取用户的教师招聘列表
- `GET /api/teacher-recruits/drafts` - 获取草稿列表

### 学生招聘
- `GET /api/student-recruits` - 获取学生招聘列表
- `GET /api/student-recruits/{id}` - 获取学生招聘详情
- `POST /api/student-recruits` - 创建学生招聘
- `PUT /api/student-recruits/{id}` - 更新学生招聘
- `DELETE /api/student-recruits/{id}` - 删除学生招聘
- `GET /api/student-recruits/user/{userId}` - 获取用户的学生招聘列表
- `GET /api/student-recruits/drafts` - 获取草稿列表

### 收藏功能
- `GET /api/favorites` - 获取用户收藏列表
- `POST /api/favorites/{id}/{type}` - 添加收藏
- `DELETE /api/favorites/{id}/{type}` - 取消收藏
- `GET /api/favorites/check/{id}/{type}` - 检查是否已收藏

### 联系请求
- `POST /api/contact-requests` - 提交联系请求
- `GET /api/contact-requests` - 获取联系请求列表

### API文档
- Swagger UI: http://127.0.0.1:8080/swagger-ui/index.html
- OpenAPI JSON: http://127.0.0.1:8080/v3/api-docs

## 启动和运行

### 前置要求

- Java 21 或更高版本
- MySQL 8.0 或更高版本
- Gradle 8.x（项目包含Gradle Wrapper，无需单独安装）

### 启动方式

#### 方式1: 使用启动脚本（推荐）

**Windows批处理脚本**:
```cmd
start.bat
```

**PowerShell脚本**:
```powershell
.\start.ps1
```

#### 方式2: 使用Gradle命令

```bash
# 编译并打包
.\gradlew.bat build

# 运行应用
.\gradlew.bat bootRun

# 或直接运行JAR文件
java -jar build\libs\szc1-1.0.0.jar
```

#### 方式3: IDE中运行

1. 导入Gradle项目到IDE（IntelliJ IDEA、Eclipse等）
2. 运行 `Szc1Application` 主类

### 访问地址

- 应用地址: http://127.0.0.1:8080
- API文档: http://127.0.0.1:8080/swagger-ui/index.html
- 前端页面: http://127.0.0.1:8080/login.html

## 数据库配置

数据库配置在 `src/main/resources/application.properties` 文件中：

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://150.158.115.149:3306/tuto?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.datasource.username=sunzuser
spring.datasource.password=sunz123456

# JPA/Hibernate配置
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 数据库初始化

数据库脚本位于 `db/` 目录：
- `schema.sql` - 数据库表结构
- `insert_recruits_data.sql` - 测试数据

## 配置说明

### 编码配置

项目已配置UTF-8编码，解决Windows控制台中文乱码问题：
- JVM参数: `-Dfile.encoding=UTF-8`
- 日志编码: UTF-8
- 数据库连接: UTF-8

### CORS配置

已配置全局CORS跨域支持，允许小程序访问所有API接口。

## 开发说明

### 项目编码规范

- 源代码使用UTF-8编码
- 代码格式化使用Red Hat Java扩展
- 自动导入优化配置

### IDE配置

项目已配置VS Code/Cursor的Java开发环境：
- `.vscode/settings.json` - IDE设置
- `.vscode/launch.json` - 调试配置
- `.vscode/extensions.json` - 推荐扩展

## 注意事项

1. **数据库访问权限**: 确保数据库服务器已配置IP白名单，允许访问
2. **端口占用**: 默认端口8080，确保未被其他程序占用
3. **编码问题**: 使用提供的启动脚本（start.bat或start.ps1）可避免控制台乱码
4. **日志文件**: 日志文件会自动生成，建议定期清理
5. **前端文件**: 前端静态文件位于 `src/main/resources/static` 目录

## 版本历史

详细版本历史请查看 [CHANGELOG.md](CHANGELOG.md)

## 文档

更多详细文档请查看 `docs/` 目录：
- User相关代码清理报告.md
- 信息发布和草稿功能检查报告.md
- 数据库表清理说明.md
- 检查接口和数据保存情况.md
- 问题分析与解决方案.md

## 许可证

本项目为私有项目，仅供内部使用。

## 联系方式

如有问题或建议，请联系项目维护团队。
