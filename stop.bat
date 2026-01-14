@echo off
chcp 65001 >nul
REM 停止后台服务脚本

echo ====================================
echo    停止 SZC1 后台服务
echo ====================================
echo.

REM 查找占用8080端口的进程
echo [信息] 正在查找占用8080端口的进程...
for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8080.*LISTENING"') do (
    set PID=%%a
    echo [信息] 找到进程ID: %%a
    taskkill /F /PID %%a >nul 2>&1
    if errorlevel 1 (
        echo [警告] 无法停止进程 %%a，可能需要管理员权限
    ) else (
        echo [成功] 已停止进程 %%a
    )
)

REM 停止所有Java进程（可选，谨慎使用）
echo.
echo [信息] 正在停止所有Java进程...
taskkill /F /IM java.exe >nul 2>&1
if errorlevel 1 (
    echo [信息] 没有找到运行的Java进程
) else (
    echo [成功] 已停止所有Java进程
)

REM 停止Gradle守护进程（可选）
echo.
echo [信息] 正在停止Gradle守护进程...
cd /d "%~dp0"
call gradlew.bat --stop >nul 2>&1
if errorlevel 1 (
    echo [信息] 没有找到Gradle守护进程
) else (
    echo [成功] 已停止Gradle守护进程
)

echo.
echo ====================================
echo    停止完成
echo ====================================
echo.
pause
