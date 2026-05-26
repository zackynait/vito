@echo off
setlocal EnableExtensions

echo ========================================
echo     REDEPLOY POAS SU TOMCAT 8.5
echo ========================================

echo 1. FERMO TOMCAT...
taskkill /f /im tomcat8.exe 2>nul
timeout /t 3 >nul

echo 2. ELIMINAZIONE VECCHIA VERSIONE...
rmdir /s /q "C:\Program Files\Apache Software Foundation\Tomcat 8.5\webapps\POAS" 2>nul
del /f /q "C:\Program Files\Apache Software Foundation\Tomcat 8.5\webapps\POAS.war" 2>nul
rmdir /s /q "C:\Program Files\Apache Software Foundation\Tomcat 8.5\work\Catalina\localhost\POAS" 2>nul

set "MVN=C:\Program Files\JetBrains\IntelliJ IDEA 2025.3.3\plugins\maven\lib\maven3\bin\mvn.cmd"
call "%MVN%" compile package -DskipTests
echo 4. COPIA NUOVO WAR...
copy /y "target\POAS.war" "C:\Program Files\Apache Software Foundation\Tomcat 8.5\webapps\"


echo 5. AVVIO TOMCAT...
cd /d "C:\Program Files\Apache Software Foundation\Tomcat 8.5\bin"
call startup.bat

echo ========================================
echo     REDEPLOY COMPLETATO CON SUCCESSO!
echo ========================================


pause
endlocal