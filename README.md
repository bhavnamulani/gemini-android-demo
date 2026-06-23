# 🤖 Gemini Android Demo

> A beginner-friendly Android app demonstrating Google Gemini AI integration using Jetpack Compose and MVVM — clean, simple, no over-engineering.

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Gemini](https://img.shields.io/badge/Google%20Gemini-8E75B2?style=for-the-badge&logo=google&logoColor=white)

---

## ✨ Features

- 💬 AI chat powered by **Google Gemini API**
- 🎨 Fully built with **Jetpack Compose** — no XML
- 🏗️ Simple **MVVM architecture**
- ⚡ Async with **Kotlin Coroutines & StateFlow**
- 📋 Multiple screens — Chat, Available Jobs, Scroll Form

---

## 📸 Screenshots

<!-- Add screenshots here -->
| Chat Screen | Jobs Screen |
|---|---|
| ![chat](#) | ![jobs](#) |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM |
| AI | Google Gemini SDK |
| Async | Coroutines, StateFlow |
| Build | Gradle KTS |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 26+
- Google Gemini API Key → [Get it here](https://makersuite.google.com/app/apikey)

### Setup

1. **Clone the repo**
   ```bash
   git clone https://github.com/bhavnamulani/gemini-android-demo.git
   cd gemini-android-demo
   ```

2. **Add your API key** in `local.properties`
   ```
   GEMINI_API_KEY=your_api_key_here
   ```

3. **Build & Run** in Android Studio or:
   ```bash
   ./gradlew assembleDebug
   ```

---

## 🏗️ Project Structure

```
com.bhavna.geminidemo/
├── data/
│   └── GeminiRepository       # Handles Gemini API calls
├── ui/
│   ├── theme/                 # App theme
│   ├── ChatScreen.kt          # Main AI chat UI
│   ├── ChatViewModel.kt       # Chat state & logic
│   ├── AvailableJobsScreen.kt # Jobs listing screen
│   └── ScrollViewScreenForm.kt# Form screen
└── MainActivity.kt            # Entry point & navigation
```

---

## 👨‍💻 Author

**Bhavna Mulani** — Senior Android Engineer  
[![GitHub](https://img.shields.io/badge/GitHub-bhavnamulani-181717?style=flat&logo=github)](https://github.com/bhavnamulani)

---

⭐ If this helped you, consider giving it a star!
