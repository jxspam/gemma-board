# Build Script for Gemma Board Android App
# This script builds the Android app using Gradle

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "     Gemma Board - Android App Builder" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Check for Java
Write-Host "Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Java not found. Please install JDK 17 or higher." -ForegroundColor Red
    Write-Host "  Download from: https://adoptium.net/" -ForegroundColor Gray
    exit 1
}

# Check for Android SDK
Write-Host "Checking Android SDK..." -ForegroundColor Yellow
$sdkPath = (Get-Content local.properties | Select-String "sdk.dir").ToString().Split("=")[1]
if (Test-Path $sdkPath) {
    Write-Host "✓ Android SDK found at: $sdkPath" -ForegroundColor Green
} else {
    Write-Host "✗ Android SDK not found at: $sdkPath" -ForegroundColor Red
    Write-Host "  Please update local.properties with correct SDK path" -ForegroundColor Gray
    exit 1
}

Write-Host ""
Write-Host "Select build option:" -ForegroundColor Cyan
Write-Host "1. Build Debug APK (faster, for testing)"
Write-Host "2. Build Release APK (optimized, requires signing)"
Write-Host "3. Clean project"
Write-Host "4. Run tests"
Write-Host "5. Install on connected device"
Write-Host ""

$choice = Read-Host "Enter choice (1-5)"

switch ($choice) {
    "1" {
        Write-Host ""
        Write-Host "Building Debug APK..." -ForegroundColor Yellow
        Write-Host "This may take a few minutes on first build..." -ForegroundColor Gray
        .\gradlew.bat assembleDebug
        
        if ($LASTEXITCODE -eq 0) {
            Write-Host ""
            Write-Host "✓ Build successful!" -ForegroundColor Green
            $apkPath = "app\build\outputs\apk\debug\app-debug.apk"
            if (Test-Path $apkPath) {
                $size = [math]::Round((Get-Item $apkPath).Length / 1MB, 2)
                Write-Host "  APK location: $apkPath" -ForegroundColor Cyan
                Write-Host "  APK size: $size MB" -ForegroundColor Gray
                
                Write-Host ""
                $openFolder = Read-Host "Open output folder? (y/n)"
                if ($openFolder -eq "y") {
                    explorer.exe "app\build\outputs\apk\debug"
                }
            }
        } else {
            Write-Host "✗ Build failed. Check errors above." -ForegroundColor Red
        }
    }
    
    "2" {
        Write-Host ""
        Write-Host "Building Release APK..." -ForegroundColor Yellow
        Write-Host "Note: This requires signing configuration" -ForegroundColor Gray
        .\gradlew.bat assembleRelease
        
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✓ Release build successful!" -ForegroundColor Green
        } else {
            Write-Host "✗ Build failed. You may need to configure signing." -ForegroundColor Red
        }
    }
    
    "3" {
        Write-Host ""
        Write-Host "Cleaning project..." -ForegroundColor Yellow
        .\gradlew.bat clean
        Write-Host "✓ Project cleaned" -ForegroundColor Green
    }
    
    "4" {
        Write-Host ""
        Write-Host "Running tests..." -ForegroundColor Yellow
        .\gradlew.bat test
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✓ All tests passed!" -ForegroundColor Green
        } else {
            Write-Host "✗ Some tests failed" -ForegroundColor Red
        }
    }
    
    "5" {
        Write-Host ""
        Write-Host "Checking for connected devices..." -ForegroundColor Yellow
        $adbPath = "$sdkPath\platform-tools\adb.exe"
        
        if (Test-Path $adbPath) {
            & $adbPath devices
            Write-Host ""
            Write-Host "Building and installing..." -ForegroundColor Yellow
            .\gradlew.bat installDebug
            
            if ($LASTEXITCODE -eq 0) {
                Write-Host "✓ App installed successfully!" -ForegroundColor Green
                Write-Host ""
                $launch = Read-Host "Launch app on device? (y/n)"
                if ($launch -eq "y") {
                    & $adbPath shell am start -n com.clipboardai.debug/com.clipboardai.MainActivity
                }
            } else {
                Write-Host "✗ Installation failed" -ForegroundColor Red
            }
        } else {
            Write-Host "✗ ADB not found. Please check Android SDK installation." -ForegroundColor Red
        }
    }
    
    default {
        Write-Host "Invalid choice" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "Press any key to exit..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
