@echo off
chcp 65001 >nul
title 启动 Tomcat 服务器
echo ============================================
echo  社团活动系统 - Tomcat 启动脚本
echo ============================================
echo.
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_321
set CATALINA_HOME=C:\Tools\apache-tomcat-9.0.124
echo JAVA_HOME=%JAVA_HOME%
echo CATALINA_HOME=%CATALINA_HOME%
echo.
echo 启动 Tomcat...
call "%CATALINA_HOME%\bin\catalina.bat" run
pause
