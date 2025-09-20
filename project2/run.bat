@echo off
echo Starting Spring Boot Application...
echo.

REM Set JAVA_HOME if not set
if "%JAVA_HOME%"=="" (
    echo Setting JAVA_HOME to default JDK location...
    set JAVA_HOME=C:\Users\anton\.jdks\openjdk-21.0.2
)

echo JAVA_HOME: %JAVA_HOME%
echo.

REM Run the application
echo Running: %JAVA_HOME%\bin\java -jar target\project2-0.0.1-SNAPSHOT.jar
echo.

REM First try to compile
echo Compiling...
call mvnw.cmd clean compile -q
if %ERRORLEVEL% neq 0 (
    echo Compilation failed. Trying to run anyway...
)

REM Try to run
echo Starting application...
call mvnw.cmd spring-boot:run

pause