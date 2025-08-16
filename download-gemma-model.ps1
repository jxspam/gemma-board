# Download Gemma Model Script for Windows PowerShell
# This script helps download the Gemma model for the Android app

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "  Gemma Model Download Helper" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# Model directory
$modelDir = "app\src\main\assets\models"
$modelPath = "$modelDir\gemma_1b_quantized.tflite"

# Check if model already exists
if (Test-Path $modelPath) {
    Write-Host "✓ Model already exists at: $modelPath" -ForegroundColor Green
    $size = (Get-Item $modelPath).Length / 1MB
    Write-Host "  File size: $([math]::Round($size, 2)) MB" -ForegroundColor Gray
    exit 0
}

Write-Host "The Gemma model needs to be downloaded manually due to size and licensing." -ForegroundColor Yellow
Write-Host ""
Write-Host "OPTION 1: Download from Kaggle (Recommended)" -ForegroundColor Green
Write-Host "==========================================="
Write-Host "1. Visit: https://www.kaggle.com/models/google/gemma" -ForegroundColor Cyan
Write-Host "2. Sign in to Kaggle (free account required)"
Write-Host "3. Look for 'gemma-2b-it' or 'gemma-1.1-2b-it' model"
Write-Host "4. Download the TensorFlow Lite (.tflite) version"
Write-Host "5. Rename to: gemma_1b_quantized.tflite"
Write-Host "6. Place in: $modelDir"
Write-Host ""

Write-Host "OPTION 2: Use Gemma from Hugging Face" -ForegroundColor Green
Write-Host "======================================"
Write-Host "1. Visit: https://huggingface.co/google/gemma-2b" -ForegroundColor Cyan
Write-Host "2. Look for TensorFlow Lite export"
Write-Host "3. Download the .tflite file"
Write-Host "4. Rename and place as above"
Write-Host ""

Write-Host "OPTION 3: Create a Mock Model (For Testing Only)" -ForegroundColor Yellow
Write-Host "================================================"
Write-Host "For hackathon demo purposes, you can create a small mock file:"
Write-Host ""

$createMock = Read-Host "Create a mock model file for testing? (y/n)"
if ($createMock -eq "y") {
    # Create a small mock file
    $mockContent = [byte[]](0..255)
    [System.IO.File]::WriteAllBytes($modelPath, $mockContent)
    Write-Host "✓ Created mock model at: $modelPath" -ForegroundColor Green
    Write-Host "  Note: This is just for testing. AI features won't work with mock." -ForegroundColor Yellow
} else {
    Write-Host ""
    Write-Host "After downloading, place the model here:" -ForegroundColor Cyan
    Write-Host "  $modelPath" -ForegroundColor White
    Write-Host ""
    Write-Host "The app will work without the model but will use basic categorization." -ForegroundColor Gray
}

Write-Host ""
Write-Host "Press any key to continue..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
