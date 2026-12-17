@echo off
chcp 65001 >nul
title 启动项目 MySQL 实例 (端口3306)
echo ============================================
echo  社团活动系统 - MySQL 数据库启动脚本
echo ============================================
echo.
echo 正在启动 MySQL (数据目录: E:\MySQL\clubdb_data) ...
start "club-mysql" "E:\MySQL\install\bin\mysqld.exe" --defaults-file="E:\MySQL\clubdb_my.ini" --console
echo.
echo 等待数据库启动...
timeout /t 5 /nobreak >nul
echo.
echo 测试连接 (账号 root / 密码 123456):
"E:\MySQL\install\bin\mysql.exe" -h 127.0.0.1 -P 3306 -u root -p123456 -e "SELECT VERSION() AS MySQL版本; SHOW DATABASES;"
echo.
pause
