@echo off
echo ==============================
echo  Simulador de Batalha Mistica
echo ==============================
echo.

echo Verificando Java...
java -version >nul 2>&1
if errorlevel 1 (
    echo ERRO: Java nao encontrado!
    echo Instale o Java 8 ou superior para executar este programa.
    pause
    exit /b 1
)

echo Iniciando simulador...
java -jar simulador-batalha-1.0.0-jar-with-dependencies.jar

pause