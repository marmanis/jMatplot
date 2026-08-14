@echo off
REM ============================================================
REM  generate-gallery.bat
REM
REM  Compiles jMatplot and renders all 41 gallery examples to
REM  JPEG files under HTML-gallery\images\ using jMatplot's
REM  own rendering pipeline (Figure.savefig).
REM
REM  Prerequisites: JDK 17+ and Maven 3.x on PATH.
REM  Run from the project root directory.
REM ============================================================

echo [1/2] Compiling jMatplot...
call mvn compile -q
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Maven compile failed.
    echo         Make sure JDK 17+ is on PATH: java -version
    pause
    exit /b 1
)

echo [2/2] Rendering gallery images with jMatplot...
call mvn exec:java -q
if %ERRORLEVEL% neq 0 (
    echo [ERROR] GalleryRenderer failed. Check the output above for details.
    pause
    exit /b 1
)

echo [3/3] Rendering 3D gallery images with jMatplot...
call mvn exec:java -Dexec.mainClass=org.marmanis.jMatplot.galleries.Gallery3DRenderer -q
if %ERRORLEVEL% neq 0 (
    echo [ERROR] Gallery3DRenderer failed. Check the output above for details.
    pause
    exit /b 1
)

echo.
echo Done! Open HTML-gallery\index.html in your browser to see the results.
pause
