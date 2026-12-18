# Gemini Android Demo

**Generative AI integration for native Android | Kotlin · Jetpack Compose · Firebase AI**

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white) ![Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white) ![Firebase](https://img.shields.io/badge/Firebase%20AI-FFCA28?logo=firebase&logoColor=black)

A personal proof of concept demonstrating how to integrate AI text generation into a Compose UI with asynchronous requests and reactive screen state.

## Implemented features

- Compose chat interface with user messages and generated responses.
- Google Gemini model integration through Firebase AI.
- Reactive message and loading state using StateFlow.
- Additional job-list and scrolling-form sample screens.

## Architecture

```mermaid
flowchart LR
    UI[ChatScreen] --> VM[ChatViewModel]
    VM --> R[GeminiRepository]
    R --> AI[Firebase AI / Gemini]
    VM -->|Messages and loading state| UI
```

| Area | Technology |
| --- | --- |
| UI | Jetpack Compose, Material 3 |
| Presentation | MVVM, ViewModel, StateFlow |
| AI | Firebase AI Kotlin SDK |
| Concurrency | Coroutines, viewModelScope |
| Build | Gradle Kotlin DSL, version catalog |

### Design decisions and boundaries

- The repository wraps the model request in a suspending function.
- The ViewModel owns message and loading state, rather than placing API calls in UI code.
- Chat history is currently in memory; each model call sends an individual prompt.
- Errors currently return as text; typed error states, retry and cancellation-safe handling are improvement opportunities.

## Getting started

1. Clone the repository and open it in an Android Studio version compatible with the Gradle configuration. Install Android SDK 36.
2. Set up your own Firebase Android project for application ID `com.bhavna.geminidemo`, enable Firebase AI for the configured backend and use your own `app/google-services.json`.
3. Sync Gradle and run on a device/emulator with API 28 or newer.

```bash
git clone https://github.com/bhavnamulani/gemini-android-demo.git
cd gemini-android-demo
./gradlew assembleDebug
```

Model availability depends on your Firebase configuration, service access and quotas. Do not commit private credentials or server-side keys.

## Source layout

```text
app/src/main/java/com/bhavna/geminidemo/
├── data/GeminiRepository.kt
├── ui/
│   ├── ChatScreen.kt
│   ├── ChatViewModel.kt
│   ├── AvailableJobsScreen.kt
│   ├── ScrollViewScreenForm.kt
│   └── theme/
└── MainActivity.kt
```

## Roadmap

- [ ] Add real screenshots and demo recording.
- [ ] Introduce typed UI state, retry and cancellation handling.
- [ ] Inject the AI repository and add fake-backed tests.
- [ ] Review App Check, usage limits and privacy.
- [ ] Add verified build and test workflow.
- [ ] Explore conversational context and RAG in future enhancements.

This is an AI integration demo, not a production service or a completed RAG system. Builds and functional tests have not been independently verified.

## Author

[Bhavna Mulani](https://github.com/bhavnamulani) · Senior Android Developer
