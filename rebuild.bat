@echo off
chcp 65001 >nul
REM 重新编译项目脚本

echo ====================================
echo    重新编译 SZC1 项目
echo ====================================
echo.

REM 停止所有Java进程
echo [信息] 正在停止所有Java进程...
taskkill /F /IM java.exe >nul 2>&1
if errorlevel 1 (
    echo [信息] 没有找到运行的Java进程
) else (
    echo [成功] 已停止所有Java进程
)
timeout /t 2 /nobreak >nul

REM 停止占用8080端口的进程
echo [信息] 正在检查端口8080是否被占用...
for /f "tokens=5" %%a in ('netstat -ano 2^>nul ^| findstr ":8080.*LISTENING"') do (
    echo [警告] 发现进程 %%a 占用8080端口，正在停止...
    taskkill /F /PID %%a >nul 2>&1
    if errorlevel 1 (
        echo [错误] 无法停止进程 %%a，请手动停止或使用管理员权限运行
    ) else (
        echo [成功] 已停止进程 %%a
    )
)
timeout /t 2 /nobreak >nul

REM 停止Gradle守护进程
echo [信息] 正在停止Gradle守护进程...
call gradlew.bat --stop >nul 2>&1
timeout /t 3 /nobreak >nul

REM 清理build目录
echo [信息] 正在清理build目录...
if exist build (
    rmdir /s /q build >nul 2>&1
    if errorlevel 1 (
        echo [警告] 无法完全删除build目录，可能有文件被占用
        timeout /t 2 /nobreak >nul
    ) else (
        echo [成功] 已清理build目录
    )
)

REM 清理Gradle缓存（可选）
echo [信息] 正在清理Gradle缓存...
call gradlew.bat clean --no-daemon >nul 2>&1
timeout /t 2 /nobreak >nul

REM 重新编译项目
echo.
echo [信息] 正在编译项目（这可能需要几分钟）...
call gradlew.bat clean build -x test --no-daemon
if errorlevel 1 (
    echo.
    echo [错误] 编译失败，请检查上面的错误信息
    pause
    exit /b 1
)

echo.
echo [成功] 编译完成！
echo.

REM 检查JAR文件
if exist "build\libs\szc1-1.0.0.jar" (
    echo [成功] JAR文件已生成: build\libs\szc1-1.0.0.jar
    for %%F in ("build\libs\szc1-1.0.0.jar") do echo [信息] 文件大小: %%~zF 字节
) else if exist "build\libs\szc1-0.0.1-SNAPSHOT.jar" (
    echo [成功] JAR文件已生成: build\libs\szc1-0.0.1-SNAPSHOT.jar
) else (
    echo [错误] JAR文件未生成，请检查编译错误
    pause
    exit /b 1
)

echo.
echo ====================================
echo    编译完成
echo ====================================
echo.
pause
