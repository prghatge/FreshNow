# FreshNow 🌿

> Farm-fresh groceries, vegetables & medicines delivered in **20 minutes**.

Built with **Kotlin Multiplatform** and **Compose Multiplatform** — one shared UI codebase running on Desktop (JVM) and Android.

---

## Features

| Screen | Description |
|--------|-------------|
| Sign In | Email + password auth with password visibility toggle |
| Sign Up | Full registration — name, email, phone, password |
| Home | Category grid, search bar, 20-min delivery banner, fresh & medicine rows |
| Product Detail | Freshness badge, farm source info, quantity picker, Rx gate for medicines |
| Prescription Upload | Required for all Rx medicines — file, camera or gallery upload |
| Cart | Line items, quantity controls, free delivery, price breakdown |
| Payment | Credit card / Debit card / Meal Pass selector with card form |
| Order Confirmation | Animated success, 20-min ETA, live 4-step delivery tracker |

---

## Tech Stack

| Technology | Version | Role |
|------------|---------|------|
| Kotlin Multiplatform | 2.0.21 | Shared logic + UI across platforms |
| Compose Multiplatform | 1.7.1 | Single declarative UI tree |
| Material3 | bundled | Design system base |
| Gradle | 8.9 | Build system with version catalog |
| Java | 21 (Temurin) | JVM runtime for desktop |
| Kotlinx Coroutines | 1.9.0 | Async primitives |

---

## Project Structure

```
FreshNow/
├── composeApp/
│   └── src/
│       ├── commonMain/kotlin/com/freshnow/app/
│       │   ├── theme/          # Color, Type, Theme — earthy palette, no bright colors
│       │   ├── data/           # Product, CartItem, Category models + sample data
│       │   ├── navigation/     # Sealed Screen route definitions
│       │   ├── components/     # FreshNowButton, TextField, FreshBadge, DeliveryBanner
│       │   ├── screens/        # 8 screen composables (one per JIRA story)
│       │   └── App.kt          # Root composable — state-driven screen router
│       ├── desktopMain/        # main() entry point, 430×900 window
│       └── androidMain/        # MainActivity, AndroidManifest.xml
├── gradle/
│   ├── libs.versions.toml      # Central version catalog
│   └── wrapper/
└── settings.gradle.kts
```

---

## Architecture

```
┌─────────────┐   ┌──────┐   ┌────────────┐
│   Theme     │   │ Data │   │ Navigation │
│ Color/Type  │   │Models│   │  Routes    │
└──────┬──────┘   └──┬───┘   └─────┬──────┘
       │             │             │
       ▼             ▼             │
┌─────────────────────────┐        │
│      Components         │        │
│  Button · TextField     │        │
│  FreshBadge · Banner    │        │
└─────────────┬───────────┘        │
              ▼                    │
┌─────────────────────────┐        │
│        Screens          │        │
│  SignIn · Home · Cart   │        │
│  Payment · Confirm …    │        │
└─────────────┬───────────┘        │
              ▼          ◄─────────┘
         ┌─────────┐
         │  App.kt │   (state-driven router)
         └────┬────┘
       ┌──────┴───────┐
       ▼              ▼
  Desktop (JVM)    Android
```

### Key design decisions

- **No ViewModel layer yet** — screens use `remember { mutableStateOf() }` directly. Ready to lift into ViewModels + StateFlow when adding a real backend.
- **No navigation library** — App.kt uses a simple `when (currentScreen)` switch. Swap for `androidx.navigation` when multi-back-stack is needed.
- **No hardcoded hex** — all colors come from `theme/Color.kt` tokens, bound to the Material3 `lightColorScheme`.
- **Prescription gate** — `requiresPrescription` on `Product` controls both UI (Rx badge, upload prompt) and cart add eligibility.

---

## JIRA Stories

All 8 stories are tracked in JIRA project **FN** at [ailearnings.atlassian.net](https://ailearnings.atlassian.net):

| Key | Summary |
|-----|---------|
| FN-1 | Sign In Screen — User authentication |
| FN-2 | Sign Up Screen — New user registration |
| FN-3 | Home Screen — Browse categories and fresh products |
| FN-4 | Product Detail Screen — View product info and add to cart |
| FN-5 | Prescription Upload — Upload Rx for medicines |
| FN-6 | Cart Screen — Manage shopping basket |
| FN-7 | Payment Screen — Pay via Credit, Debit or Meal Pass |
| FN-8 | Order Confirmation — 20-minute delivery tracking |

---

## Running the App

### Desktop (macOS / Windows / Linux)
```bash
# Requires Java 21+
./gradlew :composeApp:run
```

### Android
Open in Android Studio → Run on emulator or device (minSdk 26).

---

## Tests

```bash
./gradlew :composeApp:desktopTest
```

**69 unit tests** across 5 test files:

| Test File | Stories | Coverage |
|-----------|---------|----------|
| `ModelsTest` | FN-4, FN-6 | Product model, cart calculations, sample data integrity |
| `NavigationTest` | All | Route correctness, uniqueness, placeholder params |
| `SignInValidationTest` | FN-1 | Email/password validation, blank field handling |
| `SignUpValidationTest` | FN-2 | Registration field validation, phone format |
| `CartLogicTest` | FN-6, FN-7 | Increment/decrement, removal, totals, payment rules |
| `PrescriptionTest` | FN-5 | Rx gate, upload submit state, add-to-cart eligibility |
| `OrderConfirmationTest` | FN-8 | Order ID format, 20-min ETA, delivery step state |

---

## Design System

**Palette** — no bright colors, earthy and muted:

| Token | Hex | Usage |
|-------|-----|-------|
| Background | `#F7F5F0` | Page background |
| Primary | `#2C5F2E` | Deep forest green — buttons, links |
| Primary Light | `#7A9E7E` | Muted sage — secondary elements |
| Accent | `#C4956A` | Warm terracotta — highlights |
| Text Primary | `#1C1C1C` | Body text |
| Text Secondary | `#6B6B6B` | Captions, labels |

---

*Generated as part of a Cursor AI end-to-end demo: Figma → JIRA → Code → Tests → PR → Docs*
