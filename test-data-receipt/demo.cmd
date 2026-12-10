@echo off
setlocal
where mvn >nul 2>&1
if errorlevel 1 (
    echo Maven was not found. Install Maven and add its bin directory to PATH.
    exit /b 1
)
pushd "%~dp0" || exit /b 1
call mvn -q test
if errorlevel 1 (
    popd
    exit /b 1
)
if not exist "target\test-data-receipt.html" (
    echo The test run did not generate the report.
    popd
    exit /b 1
)
echo Report generated at "%CD%\target\test-data-receipt.html"
popd
