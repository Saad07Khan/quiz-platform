@echo off
echo.
echo Starting MINE Quiz Platform...
echo.

REM Check if GEMINI_API_KEY is set
if "%GEMINI_API_KEY%"=="" (
    echo Warning: GEMINI_API_KEY environment variable is not set!
    echo Please set it with: set GEMINI_API_KEY=your-api-key
    echo.
    set /p api_key="Enter your Gemini API key now (or press Enter to skip): "
    if not "%api_key%"=="" (
        set GEMINI_API_KEY=%api_key%
    )
)

echo Starting backend server...
cd backend
start "Backend Server" cmd /c "mvn spring-boot:run"
cd ..

echo.
echo Waiting for backend to start...
timeout /t 10 /nobreak > nul

echo.
echo Starting frontend server...
cd frontend
start "Frontend Server" cmd /c "npm run dev"
cd ..

echo.
echo MINE Quiz Platform is running!
echo.
echo Frontend: http://localhost:3000
echo Backend:  http://localhost:8080
echo H2 Console: http://localhost:8080/h2-console
echo.
echo Press any key to exit...
pause > nul
