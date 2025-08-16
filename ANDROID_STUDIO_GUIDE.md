# 📱 Android Studio Quick Start Guide

## ✅ Step 1: Android Studio Setup

Since you already have the project open in Android Studio:

1. **Wait for Gradle Sync** 
   - Android Studio should automatically start syncing
   - Look for "Gradle sync finished" in the bottom status bar
   - If not syncing, click the elephant icon 🐘 in the toolbar

2. **Fix any sync issues**
   - If you see red errors, click "Try Again" or "Sync Now"
   - Common fixes:
     - Accept Android SDK licenses: `Tools > SDK Manager > SDK Tools`
     - Install missing SDK versions (API 34)
     - Install Build Tools

## ✅ Step 2: Add Gemma Model

Run the helper script:
```powershell
.\download-gemma-model.ps1
```

Or manually:
1. Download Gemma model from [Kaggle](https://www.kaggle.com/models/google/gemma)
2. Rename to `gemma_1b_quantized.tflite`
3. Place in `app/src/main/assets/models/`

**Note:** The app works without the model but uses basic pattern matching instead of AI.

## ✅ Step 3: Build Options

### Option A: Build from Android Studio (Recommended)
1. Click the **green hammer** 🔨 icon in toolbar
2. Or use menu: `Build > Make Project`
3. To run: Click the **green play** ▶️ button

### Option B: Build from PowerShell
```powershell
# Run the build script
.\build-app.ps1

# Or directly use Gradle
.\gradlew.bat assembleDebug
```

### Option C: Build from Android Studio Terminal
1. Open Terminal tab at bottom of Android Studio
2. Run:
```bash
./gradlew assembleDebug
```

## 📍 Build Output Locations

- **Debug APK:** `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK:** `app/build/outputs/apk/release/app-release.apk`

## 🚀 Running the App

### On Emulator:
1. Click `AVD Manager` icon in toolbar
2. Create/Start an emulator (API 26+)
3. Click Run ▶️ button

### On Physical Device:
1. Enable Developer Options on phone
2. Enable USB Debugging
3. Connect via USB
4. Click Run ▶️ and select your device

## 🐛 Troubleshooting

### Gradle Sync Failed
- File > Invalidate Caches and Restart
- Check `local.properties` has correct SDK path
- Install missing SDK components

### Build Failed
- Check Java version: needs JDK 17
- Clean project: `Build > Clean Project`
- Rebuild: `Build > Rebuild Project`

### "R" Symbol Not Found
- Clean and rebuild project
- Check XML files for errors
- Sync project with Gradle

### Out of Memory
- Increase heap size in `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m
```

## 🎯 Quick Commands

```powershell
# Build debug APK
.\gradlew.bat assembleDebug

# Clean project
.\gradlew.bat clean

# Install on device
.\gradlew.bat installDebug

# Run tests
.\gradlew.bat test
```

## 📋 Checklist Before Demo

- [ ] Gradle sync successful
- [ ] Project builds without errors
- [ ] APK generated in output folder
- [ ] Accessibility service permission ready to enable
- [ ] Demo device/emulator ready

## 💡 Tips for Hackathon

1. **Use Debug Build** - Faster than release
2. **Skip Gemma Model** - App works with pattern matching
3. **Test on Emulator** - If no physical device
4. **Keep APK Ready** - For quick demos
5. **Have Web Page Open** - Shows complete solution

---

**Need help?** Check Android Studio's **Build** output tab for detailed error messages.
