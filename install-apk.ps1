# Gemma Board APK Installation Script
# This script helps install the APK on connected devices or emulators

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "       Gemma Board - APK Installer" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Check if APK exists
$apkPath = "app\build\outputs\apk\debug\app-debug.apk"
if (-not (Test-Path $apkPath)) {
    Write-Host "✗ APK not found. Building..." -ForegroundColor Yellow
    .\gradlew.bat assembleDebug
    if ($LASTEXITCODE -ne 0) {
        Write-Host "✗ Build failed" -ForegroundColor Red
        exit 1
    }
}

$apkSize = [math]::Round((Get-Item $apkPath).Length / 1MB, 2)
Write-Host "✓ APK found: app-debug.apk ($apkSize MB)" -ForegroundColor Green
Write-Host ""

# Check for connected devices
Write-Host "Checking for devices..." -ForegroundColor Yellow
$devices = adb devices | Select-Object -Skip 1 | Where-Object { $_ -match '\S' }

if ($devices.Count -eq 0) {
    Write-Host "✗ No devices connected" -ForegroundColor Red
    Write-Host ""
    Write-Host "Options:" -ForegroundColor Cyan
    Write-Host "1. Connect Android device via USB"
    Write-Host "   - Enable Developer Options"
    Write-Host "   - Enable USB Debugging"
    Write-Host "   - Connect USB cable"
    Write-Host ""
    Write-Host "2. Start Android Emulator"
    Write-Host "   - Open Android Studio"
    Write-Host "   - Click AVD Manager"
    Write-Host "   - Start an emulator"
    Write-Host ""
    Write-Host "3. Connect via WiFi (adb connect <ip>)"
    Write-Host ""
    
    $retry = Read-Host "Press Enter to check again, or 'q' to quit"
    if ($retry -ne 'q') {
        & $PSCommandPath
    }
    exit 0
}

Write-Host "✓ Found device(s):" -ForegroundColor Green
$devices | ForEach-Object { Write-Host "  $_" -ForegroundColor Gray }
Write-Host ""

# Uninstall old version if exists
Write-Host "Checking for existing installation..." -ForegroundColor Yellow
$installed = adb shell pm list packages | Select-String "com.clipboardai"
if ($installed) {
    Write-Host "Found existing installation. Uninstalling..." -ForegroundColor Yellow
    adb uninstall com.clipboardai.debug 2>$null
    adb uninstall com.clipboardai 2>$null
    Write-Host "✓ Old version removed" -ForegroundColor Green
}

# Install APK
Write-Host ""
Write-Host "Installing Gemma Board..." -ForegroundColor Yellow
$result = adb install -r $apkPath 2>&1

if ($result -like "*Success*") {
    Write-Host "✓ Installation successful!" -ForegroundColor Green
    Write-Host ""
    
    # Launch app
    $launch = Read-Host "Launch app now? (y/n)"
    if ($launch -eq 'y') {
        Write-Host "Launching Gemma Board..." -ForegroundColor Yellow
        adb shell am start -n com.clipboardai.debug/com.clipboardai.MainActivity
        Write-Host "✓ App launched" -ForegroundColor Green
    }
    
    Write-Host ""
    Write-Host "Next steps:" -ForegroundColor Cyan
    Write-Host "1. Go to Settings > Accessibility" -ForegroundColor White
    Write-Host "2. Find 'Gemma Board Clipboard Monitor'" -ForegroundColor White
    Write-Host "3. Enable the service" -ForegroundColor White
    Write-Host "4. Start copying text to test!" -ForegroundColor White
    
} else {
    Write-Host "✗ Installation failed" -ForegroundColor Red
    Write-Host $result -ForegroundColor Gray
    
    if ($result -like "*INSTALL_FAILED_INSUFFICIENT_STORAGE*") {
        Write-Host "Solution: Free up space on device" -ForegroundColor Yellow
    }
    elseif ($result -like "*INSTALL_FAILED_VERSION_DOWNGRADE*") {
        Write-Host "Solution: Uninstall existing app first" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "Press any key to exit..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
