
@echo off
echo ========================================
echo   GENERATION DU CODE JAVA - GESTION
echo ========================================

set "SAXON=D:\SaxonHE13-1J\saxon-he-13.1.jar"
set "LIBS=D:\SaxonHE13-1J\lib\*"
set "PROJECT=%~dp0"

echo.
echo Lancement de la transformation XMI vers Java...

java -cp "%SAXON%;%LIBS%" net.sf.saxon.Transform ^
-s:"%PROJECT%model\Gestion_Location_Vehicules.xmi.uml" ^
-xsl:"%PROJECT%transformations\xmi-to-java.xsl" ^
-o:"%PROJECT%generated-code\transformation-report.txt"

if errorlevel 1 (
    echo.
    echo ERREUR : la transformation a echoue.
) else (
    echo.
    echo Transformation terminee avec succes.
)

pause
