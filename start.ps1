# PowerShell 启动脚本，解决中文乱码问题
# 设置控制台编码为UTF-8
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$OutputEncoding = [System.Text.Encoding]::UTF8
$PSDefaultParameterValues['*:Encoding'] = 'utf8'

Write-Host "====================================" -ForegroundColor Cyan
Write-Host "    启动 SZC1 后台服务" -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan
Write-Host ""

# 检查JAR文件是否存在（优先使用1.0.0版本）
$jarFile = $null
if (Test-Path "build\libs\szc1-1.0.0.jar") {
    $jarFile = "build\libs\szc1-1.0.0.jar"
} elseif (Test-Path "build\libs\szc1-0.0.1-SNAPSHOT.jar") {
    $jarFile = "build\libs\szc1-0.0.1-SNAPSHOT.jar"
}

if (-not $jarFile) {
    Write-Host "[警告] JAR文件不存在，正在编译项目..." -ForegroundColor Yellow
    .\gradlew.bat clean build -x test
    if ($LASTEXITCODE -ne 0) {
        Write-Host "[错误] 编译失败，请检查错误信息" -ForegroundColor Red
        Read-Host "按Enter键退出"
        exit 1
    }
    Write-Host "[成功] 编译完成" -ForegroundColor Green
    
    # 重新检查JAR文件
    if (Test-Path "build\libs\szc1-1.0.0.jar") {
        $jarFile = "build\libs\szc1-1.0.0.jar"
    } elseif (Test-Path "build\libs\szc1-0.0.1-SNAPSHOT.jar") {
        $jarFile = "build\libs\szc1-0.0.1-SNAPSHOT.jar"
    }
    Write-Host ""
}

# 设置JVM编码参数，确保输出UTF-8编码
$env:JAVA_OPTS = "-Dfile.encoding=UTF-8 -Dconsole.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8"

Write-Host "[信息] 启动服务中..." -ForegroundColor Green
Write-Host "[信息] 使用JAR文件: $jarFile" -ForegroundColor Cyan
Write-Host "[信息] 访问地址: http://127.0.0.1:8080" -ForegroundColor Cyan
Write-Host "[信息] API文档: http://127.0.0.1:8080/swagger-ui/index.html" -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan
Write-Host ""

# 启动服务
try {
    java $env:JAVA_OPTS.Split(' ') -jar $jarFile
} catch {
    Write-Host "[错误] 服务启动失败: $_" -ForegroundColor Red
    Read-Host "按Enter键退出"
    exit 1
}
