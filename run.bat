@echo off
if not exist out mkdir out
javac -d out src\StudentRegistrationSystem.java
if errorlevel 1 (
  echo Compilation failed. Check that the JDK is installed and javac is on PATH.
  pause
  exit /b 1
)
java -cp out StudentRegistrationSystem
