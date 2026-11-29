# FlashIt

FlashIt is a native Android application for creating, managing,
and studying flashcards. Built with Kotlin and Jetpack Compose,
it features a modular architecture, local data persistence,
and AI-assisted answer generation powered by YandexGPT.

## Screenshots

<p align="center">
  <img src="screenshots/main_screen.png" alt="Home screen" width="250"/>
  <img src="screenshots/card_set_screen.png" alt="Flashcard deck" width="250"/>
  <img src="screenshots/card_editor_screen.png" alt="Flashcard editor" width="250"/>
  <img src="screenshots/card_management.png" alt="Flashcard management" width="250"/>
  <img src="screenshots/cards_learning.png" alt="Study mode" width="250"/>
  <img src="screenshots/cards_learning_completed.png" alt="Completed study session" width="250"/>
</p>

## Features

- Create, edit, and delete flashcard decks
- Manage individual flashcards within a deck
- Study flashcards in randomized review sessions
- Repeat flashcards marked as unknown during a study session
- Generate answers to flashcard questions using YandexGPT
- Store flashcards and decks locally

## Tech Stack

- Kotlin
- Coroutines and Flow
- Jetpack Compose
- Navigation Compose
- Room
- Dagger Hilt
- OkHttp
- kotlinx.serialization
- YandexGPT

## Project Structure

The application follows the MVVM pattern and uses feature-based
Gradle modularization. UI state is managed with ViewModel and
StateFlow, while data access is organized through repositories
and use cases. Dependency injection is handled by Dagger Hilt.

- `app` — Application entry point and navigation
- `card_set_management` — Flashcard deck management
- `card_grid` — Flashcard browsing and management
- `card_editor` — Flashcard creation and editing
- `card_learn` — Flashcard study mode
- `core` — Shared domain models and local data persistence
- `network` — YandexGPT API integration
