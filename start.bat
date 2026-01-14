@echo off
chcp 65001 >nul
REM 设置控制台代码页为UTF-8（65001），解决中文显示乱码问题

echo ====================================
echo    启动 SZC1 后台服务
echo ====================================
echo.

REM 停止占用8080端口的进程
echo [信息] 正在检查端口8080是否被占用...
for /f "tokens=5" %%a in ('netstat -ano 2^>nul ^| findstr ":8080.*LISTENING"') do (
    echo [警告] 发现进程 %%a 占用8080端口，正在停止...
    taskkill /F /PID %%a >nul 2>&1
    if errorlevel 1 (
        echo [错误] 无法停止进程 %%a，请手动停止或使用管理员权限运行
        pause
        exit /b 1
    ) else (
        echo [成功] 已停止进程 %%a
        timeout /t 2 /nobreak >nul
    )
)

REM 停止Gradle守护进程（避免编译冲突）
echo [信息] 正在停止Gradle守护进程...
call gradlew.bat --stop >nul 2>&1
timeout /t 2 /nobreak >nul

REM 检查JAR文件是否存在（优先使用1.0.0版本，如果不存在则使用旧版本或编译）
if not exist "build\libs\szc1-1.0.0.jar" (
    if not exist "build\libs\szc1-0.0.1-SNAPSHOT.jar" (
        echo [警告] JAR文件不存在，正在编译项目...
        call gradlew.bat clean build -x test
        if errorlevel 1 (
            echo [错误] 编译失败，请检查错误信息
            pause
            exit /b 1
        )
        echo [成功] 编译完成
        echo.
    )
)

REM 设置JVM编码参数，确保输出UTF-8编码
set JAVA_OPTS=-Dfile.encoding=UTF-8 -Dconsole.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8

echo [信息] 启动服务中...
echo [信息] 访问地址: http://127.0.0.1:8080
echo [信息] API文档: http://127.0.0.1:8080/swagger-ui/index.html
echo ====================================
echo.

REM 启动服务（优先使用1.0.0版本）
if exist "build\libs\szc1-1.0.0.jar" (
    java %JAVA_OPTS% -jar build\libs\szc1-1.0.0.jar
) else (
    java %JAVA_OPTS% -jar build\libs\szc1-0.0.1-SNAPSHOT.jar
)

REM 如果服务退出，暂停以查看错误信息
if errorlevel 1 (
    echo.
    echo [错误] 服务启动失败，请检查上面的错误信息
    pause
)
