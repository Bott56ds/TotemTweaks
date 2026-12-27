@echo off
where java >nul 2>nul || (echo Install Java 25 first.& pause & exit /b 1)
echo This project needs Gradle 9.5.1 and Java 25.
gradle clean build --no-daemon
if errorlevel 1 (echo Build failed. See the error above.& pause & exit /b 1)
echo Built jar files are in build\libs\
pause
