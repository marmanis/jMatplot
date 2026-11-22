@echo off
echo Compiling and launching GalleryExplorer...
call mvn compile exec:java -Dexec.mainClass=com.marmanis.jMatplot.examples.GalleryExplorer -Dexec.args="%*"
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Failed to launch GalleryExplorer.
    pause
    exit /b 1
)
