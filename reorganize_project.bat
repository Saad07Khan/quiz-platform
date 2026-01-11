@echo off
REM Script to reorganize flattened MINE Quiz Platform files
REM Run this in the directory where all files are currently located

echo.
echo Reorganizing MINE Quiz Platform files...
echo.

REM Create directory structure
echo Creating directory structure...

REM Backend structure
mkdir backend\src\main\java\com\mine\quiz\model 2>nul
mkdir backend\src\main\java\com\mine\quiz\repository 2>nul
mkdir backend\src\main\java\com\mine\quiz\service 2>nul
mkdir backend\src\main\java\com\mine\quiz\controller 2>nul
mkdir backend\src\main\java\com\mine\quiz\dto 2>nul
mkdir backend\src\main\java\com\mine\quiz\config 2>nul
mkdir backend\src\main\resources 2>nul
mkdir backend\src\test\java 2>nul

REM Frontend structure
mkdir frontend\src\components 2>nul
mkdir frontend\src\pages 2>nul
mkdir frontend\src\services 2>nul
mkdir frontend\public 2>nul

echo Directories created
echo.

REM Move Backend files
echo Moving backend files...

REM Model files
move Article.java backend\src\main\java\com\mine\quiz\model\ 2>nul
move Quiz.java backend\src\main\java\com\mine\quiz\model\ 2>nul
move Question.java backend\src\main\java\com\mine\quiz\model\ 2>nul

REM Repository files
move ArticleRepository.java backend\src\main\java\com\mine\quiz\repository\ 2>nul
move QuizRepository.java backend\src\main\java\com\mine\quiz\repository\ 2>nul

REM Service files
move ArticleService.java backend\src\main\java\com\mine\quiz\service\ 2>nul
move QuizService.java backend\src\main\java\com\mine\quiz\service\ 2>nul
move QuizGenerationService.java backend\src\main\java\com\mine\quiz\service\ 2>nul

REM Controller files
move ArticleController.java backend\src\main\java\com\mine\quiz\controller\ 2>nul
move QuizController.java backend\src\main\java\com\mine\quiz\controller\ 2>nul

REM DTO files
move ArticleDTO.java backend\src\main\java\com\mine\quiz\dto\ 2>nul
move QuestionDTO.java backend\src\main\java\com\mine\quiz\dto\ 2>nul
move QuizDTO.java backend\src\main\java\com\mine\quiz\dto\ 2>nul
move QuizResultDTO.java backend\src\main\java\com\mine\quiz\dto\ 2>nul

REM Config files
move DataInitializer.java backend\src\main\java\com\mine\quiz\config\ 2>nul
move WebConfig.java backend\src\main\java\com\mine\quiz\config\ 2>nul
move AsyncConfig.java backend\src\main\java\com\mine\quiz\config\ 2>nul

REM Main application
move QuizPlatformApplication.java backend\src\main\java\com\mine\quiz\ 2>nul

REM Resources
move application.properties backend\src\main\resources\ 2>nul

REM Maven files
move pom.xml backend\ 2>nul

echo Backend files moved
echo.

REM Move Frontend files
echo Moving frontend files...

REM Components
move Header.jsx frontend\src\components\ 2>nul

REM Pages
move ArticleList.jsx frontend\src\pages\ 2>nul
move ArticleDetail.jsx frontend\src\pages\ 2>nul
move QuizPage.jsx frontend\src\pages\ 2>nul

REM Services
move api.js frontend\src\services\ 2>nul

REM Root src files
move App.jsx frontend\src\ 2>nul
move main.jsx frontend\src\ 2>nul
move index.css frontend\src\ 2>nul

REM Root frontend files
move index.html frontend\ 2>nul
move package.json frontend\ 2>nul
move vite.config.js frontend\ 2>nul
move tailwind.config.js frontend\ 2>nul
move postcss.config.js frontend\ 2>nul
move .env.example frontend\ 2>nul

echo Frontend files moved
echo.

echo Reorganization complete!
echo.
echo Next steps:
echo 1. cd backend ^&^& mvn clean install
echo 2. cd frontend ^&^& npm install
echo 3. Follow QUICK_START.md to run the app
echo.
echo Your project is now properly organized!
echo.
pause
