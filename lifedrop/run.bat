@echo off
if not exist bin\com\lifedrop\Main.class (
    echo Building project first...
    call build.bat
) else (
    echo Launching LifeDrop...
    java -cp bin com.lifedrop.Main
)
