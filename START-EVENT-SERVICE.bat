@echo off
cd /d "%~dp0backend\event-service"
title Event Service
..\..\mvnw.cmd spring-boot:run
pause




