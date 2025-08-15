# Gemma Board - Local AI Clipboard Manager

[![Platform](https://img.shields.io/badge/platform-Android-green.svg)](https://www.android.com)
[![API](https://img.shields.io/badge/API-26%2B-brightgreen.svg)](https://android-arsenal.com/api?level=26)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

## 🚀 UQCS Hackathon 2025 Project

Transform your Android clipboard into an AI-powered productivity tool with **Gemma Board**. Running entirely on your device using Google's Gemma AI model, your data never leaves your phone.

## ✨ Features

### Smart Categorization
Automatically organizes your clips into 10 intelligent categories:
- **Contacts** - Phone numbers, emails, social handles
- **Addresses** - Locations, GPS coordinates
- **Links** - URLs and web resources
- **Codes** - OTPs, passwords, tracking numbers
- **Messages** - Notes, drafts, quotes
- **Financial** - Prices, account numbers
- **Schedule** - Dates, times, appointments
- **Identity** - IDs, documents
- **Products** - Shopping items, models
- **General** - Everything else

### Complete Privacy
- 100% on-device processing with Gemma 3:1B
- No internet required - works offline
- No cloud storage or sync
- Your clipboard data stays yours

### Key Features
- Unlimited clipboard history
- AI-powered search
- Automatic text cleaning and formatting
- Duplicate detection
- Sensitive data warnings
- Glass morphism UI design

## 📱 Requirements

- Android 10+ (API 26+)
- ~2GB storage for Gemma model
- 4GB+ RAM recommended

## 🛠️ Building the Project

### Prerequisites
- Android Studio Arctic Fox or newer
- JDK 17
- Android SDK 34

### Build Steps

1. Clone the repository:
```bash
git clone https://github.com/yourusername/gemma-board.git
cd gemma-board
```

2. Add the Gemma model:
   - Download the quantized Gemma 1B model (TensorFlow Lite format)
   - Place it in: `app/src/main/assets/models/gemma_1b_quantized.tflite`

3. Build the project:
```bash
./gradlew assembleDebug
```

4. Install on device:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 🚀 Quick Deploy

For quick deployment to a connected device:
```bash
chmod +x deploy.sh
./deploy.sh
```

## 📋 Usage

1. **Enable Accessibility Service:**
   - Go to Settings → Accessibility
   - Find "Gemma Board"
   - Toggle ON
   - Accept permissions

2. **Start Copying:**
   - Copy any text normally
   - Open Gemma Board to see categorized items
   - Search, favorite, or manage your clips

## 🌐 Landing Page

The project includes a glass morphism web landing page in the `web/` directory. To view:
```bash
cd web
python -m http.server 8000
# Open http://localhost:8000
```

## 🏗️ Project Structure

```
gemma-board/
├── app/                    # Android app module
│   ├── src/main/
│   │   ├── java/           # Kotlin source code
│   │   ├── res/            # Resources
│   │   └── assets/         # Model files
├── web/                    # Landing page
└── README.md
```

## 🤝 Contributing

This is a hackathon project created for UQCS Hackathon 2025. Feel free to fork and improve!

## 📄 License

MIT License - see LICENSE file for details

## 🙏 Acknowledgments

- UQCS Hackathon 2025 organizers
- Google for the Gemma AI model
- Android Jetpack libraries

---

**Built with ❤️ at UQCS Hackathon 2025**
