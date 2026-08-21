@echo off
echo =========================================================
echo    Building LifeDrop Java Prototype Showcase Application
echo =========================================================
echo.

if not exist bin mkdir bin

echo Compiling Java source files...
javac -d bin -sourcepath src src\com\lifedrop\Main.java src\com\lifedrop\model\*.java src\com\lifedrop\gui\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed! Please check Java JDK setup.
    pause
    exit /b %ERRORLEVEL%
)

echo Compilation successful!
echo Launching LifeDrop Application...
echo.

java -cp bin com.lifedrop.Main
