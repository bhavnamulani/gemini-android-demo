# 🤖 Gemini Android Demo

> A production-ready Android app showcasing Google Gemini AI integration with modern Android stack — Jetpack Compose, MVVM, Coroutines, and Hilt.

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Gemini](https://img.shields.io/badge/Google%20Gemini-8E75B2?style=for-the-badge&logo=google&logoColor=white)

---

## ✨ Features

-  Real-time AI chat powered by **Google Gemini API**
- Fully built with **Jetpack Compose** — no XML
- Clean **MVVM architecture** with proper separation of concerns
- Dependency injection via **Hilt**
- Async operations with **Kotlin Coroutines & Flow**
- streaming responses for a smooth chat experience
- Dark & Light theme support

---

| Chat Screen | Response Stream |
|---|---|
| ![chat](#) | ![stream](#) |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM, Clean Architecture |
| AI | Google Gemini API (gemini-pro) |
| DI | Hilt |
| Async | Coroutines, StateFlow |
| Build | Gradle KTS |

---

## Getting Started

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

3. **Build & Run**
   ```bash
   ./gradlew assembleDebug
   ```

---

## Architecture

```
app/
├── data/
│   ├── repository/       # GeminiRepository
│   └── remote/           # API client setup
├── domain/
│   └── usecase/          # Business logic
├── presentation/
│   ├── viewmodel/        # ChatViewModel
│   └── ui/               # Compose screens
└── di/                   # Hilt modules
```

---

## 🔑 Key Implementation

### Streaming Gemini Response
```kotlin
viewModelScope.launch {
    geminiRepository.generateContentStream(prompt)
        .collect { chunk ->
            _uiState.update { it.copy(response = it.response + chunk) }
        }
}
```

### Hilt DI Setup
```kotlin
@Module
@InstallIn(SingletonComponent::class)
object AiModule {
    @Provides
    fun provideGeminiModel(): GenerativeModel =
        GenerativeModel(modelName = "gemini-pro", apiKey = BuildConfig.GEMINI_API_KEY)
}
```

---

## Contributing

PRs are welcome! If you find a bug or want to add a feature, feel free to open an issue.

---

## 📄 License

```
MIT License — feel free to use this in your own projects.
```

---

##  Author

**Bhavna Mulani** — 10yr Android Engineer  
[![GitHub](https://img.shields.io/badge/GitHub-bhavnamulani-181717?style=flat&logo=github)](https://github.com/bhavnamulani)

---

⭐ If this helped you, consider giving it a star!
