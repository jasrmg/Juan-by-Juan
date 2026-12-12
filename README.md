# Juan-by-Juan

[![CI](https://img.shields.io/github/actions/workflow/status/jasrmg/Juan-by-Juan/pipeline-ci.yml?branch=main&label=CI&logo=githubactions&logoColor=white&style=for-the-badge)](https://github.com/jasrmg/Juan-by-Juan/actions/workflows/pipeline-ci.yml)

A Flutter-based, offline-first bill-splitting app that lets users itemize expenses, assign who pays for each item, and calculate accurate per-person totals using local SQLite storage.

## Features

### Core Functionality
- **Add Items**: Create a list of items with names and prices (stored as integer centavos for precision)
- **Add People**: Define who's splitting the bill
- **Split Assignment**: Assign items to one or multiple people with automatic fair splitting
- **Smart Calculation**: Integer-based math ensures accurate splits down to the centavo
- **Summary View**: See leaderboard sorted by highest to lowest amount owed
- **Person Breakdown**: Tap any person to view their items and percentage of total bill
- **Bill History**: View all saved bills with pagination (10 per page)
- **Pin Bills**: Pin important bills to keep them at the top
- **Bill Details**: View complete breakdown of any saved bill
- **Offline-First**: All data stored locally in SQLite - no internet required

### Technical Features
- **App Flavors**: Dev, QAT, UAT, and production. Dev, QAT, and UAT show a corner ribbon. Production stays plain.
- **Light & Dark Mode**: Automatic theme switching based on system preferences
- **Input Validation**: Prevents empty names, negative prices, and duplicate entries
- **Error Handling**: Centralized error management with user-friendly messages
- **Clean Architecture**: Organized folder structure with GetX state management
- **Reusable Components**: Modular UI components for consistency

## Tech Stack

- **Framework**: Flutter 3.x
- **State Management**: GetX 4.7.3
- **Database**: SQLite (sqflite 2.4.2)
- **Environment Config**: flutter_dotenv 5.2.1
- **Architecture**: Clean Architecture with GetX pattern

## Running the App

### Prerequisites
- Flutter SDK 3.10.7 or higher
- Android Studio / VS Code
- Physical device or emulator

### Run Commands

**Dev**
```bash
flutter run --flavor dev --dart-define=FLAVOR=dev
```

**UAT (User Acceptance Testing)**
```bash
flutter run --flavor uat --dart-define=FLAVOR=uat
```

**QAT (Quality Assurance Testing)**
```bash
flutter run --flavor qat --dart-define=FLAVOR=qat
```

**PROD (Production)**
```bash
flutter run --flavor prod --dart-define=FLAVOR=prod
```

### Build Commands

**Android APK**
```bash
flutter build apk --flavor prod --dart-define=FLAVOR=prod
```

**Android App Bundle**
```bash
flutter build appbundle --flavor prod --dart-define=FLAVOR=prod
```

## Pipeline

[![A pull request uploads dev, main uploads qat, and a manual run uploads uat or production](docs/juan-pipeline.svg)](docs/juan-pipeline.svg)

Pull requests, merges to `main`, and a manual run call the [Sirius](https://github.com/jasrmg/Sirius) workflows, version 1.2.0. A pull request builds the dev apk, runs the Flutter tests, and uploads it to Firebase App Distribution for the `juan-dev` group. A merge to `main` does the same for qat and `juan-qat`. The CD workflow builds uat or prod and uploads it to that group. The four Android apps use different application ids, so they install side by side. `validate / Task - Pipeline result` is required to merge.

## Project Structure

```
lib/
├── core/
│   ├── configurations/     # App bindings, flavors, routes
│   ├── constants/          # App-wide constants
│   ├── data/              # Database helper, bill calculator
│   ├── error/             # Custom exceptions, error handler
│   ├── models/            # Data models (Bill, Item, Person)
│   └── theme/             # App theme configuration
├── features/
│   ├── components/        # Reusable UI components
│   └── pages/            # App screens (Items, People, Split, Summary, History)
└── utils/                # Utility functions (currency formatter)
```

## Database Schema

- **bills**: Stores completed bills with total amount and pin status
- **items**: Individual items linked to bills
- **people**: People involved in each bill with their total amounts
- **item_person_splits**: Junction table tracking who pays for each item

## Security & Best Practices

- Money stored as integer centavos (no floating-point errors)
- Input validation on all user entries
- Safe SQLite queries (no string concatenation)
- Debug logging only in non-production builds
- Graceful error handling with user feedback

## License

Copyright © 2026 jasrmg.dev. All rights reserved.
