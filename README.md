# TrendAna

TrendAna is an Android app for **social media sentiment analysis**. Users paste a post URL, the app validates it, simulates pulling comments, cleaning text, and classifying sentiment, then shows breakdowns, word insights, filtered comments, history, profile, and settings.

This project uses **Kotlin**, **Jetpack Compose**, **Material 3**, **MVVM**, **Navigation Compose**, and a **clean-style layer split** (`ui`, `navigation`, `viewmodel`, `domain`, `data`). Analysis and auth are backed by **mock repositories** so everything runs offline; **Room** stores analysis history and **DataStore** stores session + settings.

## Running the app

1. **You need a device or emulator.** Android Studio cannot install the APK if nothing is connected.  
   - **Emulator:** **Tools → Device Manager** (or the elephant icon) → **Create device** if needed → press **Play** to start a virtual phone.  
   - **Physical phone:** Enable **Developer options** → **USB debugging**, connect USB, accept the debugging prompt.

2. **Pick that device in the toolbar** (next to the Run ▶ button). The dropdown must show your emulator or phone, not “No devices”.

3. **Run:** Click **Run → Run ‘app’** (or the green ▶). The first build can take a few minutes.

4. **If Gradle says `No connected devices`:** No emulator is running and no phone is attached. Start one from Device Manager and run again.

5. **If the app installs but crashes immediately:** Open **Logcat**, filter by **package** `com.example.apriltrendana`, reproduce the crash, and read the stack trace (often `FATAL EXCEPTION`).

## Project structure

| Layer / area | Responsibility |
|--------------|----------------|
| `ui/theme` | Material 3 theme, TrendAna-focused colors and typography. |
| `ui/components` | Reusable composables (logo, bottom bar, donut chart, checklist, word cloud). |
| `ui/screens` | One file per screen composable (splash, auth, analyse, results, etc.). |
| `navigation` | Route constants and the single root `NavHost`, including nested “main” shell with bottom navigation. |
| `viewmodel` | `ViewModel`s, UI state, navigation events for analysis. |
| `domain/model` | Core entities: `User`, `CommentItem`, `SentimentLabel`, `AnalysisResult`, `HistoryItem`, `SettingsState`, `SessionState`. |
| `domain/repository` | Repository interfaces + `AnalysisProgress` sealed type. |
| `data/local` | Room (`AppDatabase`, `HistoryEntity`, `HistoryDao`), DataStore wrappers (`SettingsPreferencesStore`, `SessionPreferencesStore`), seed data. |
| `data/mock` | Stop-word list, word frequency, mock comments, URL/title helpers. |
| `data/repository` | `*RepositoryImpl` classes implementing domain contracts. |
| Root | `MainActivity`, `TrendAnaApplication`, `AppContainer` (manual DI without Hilt). |

## Step-by-step: where each file lives

Place new Kotlin sources under:

`app/src/main/java/com/example/apriltrendana/`

Suggested layout (files created for this app):

1. **Application & DI**  
   - `TrendAnaApplication.kt`  
   - `AppContainer.kt`

2. **Domain**  
   - `domain/model/` — `User.kt`, `CommentItem.kt`, `SentimentLabel.kt`, `WordCount.kt`, `AnalysisResult.kt`, `HistoryItem.kt`, `SettingsState.kt`, `SessionState.kt`  
   - `domain/repository/` — `AnalysisProgress.kt`, `AnalysisRepository.kt`, `HistoryRepository.kt`, `SettingsRepository.kt`, `SessionRepository.kt`

3. **Data**  
   - `data/local/` — `AppDatabase.kt`, `HistoryEntity.kt`, `HistoryDao.kt`, `HistoryMappers.kt`, `HistorySeed.kt`, `PreferencesStore.kt`  
   - `data/mock/` — `StopWords.kt`, `WordFrequencyAnalyzer.kt`, `MockCommentProvider.kt`, `CampaignTitleResolver.kt`  
   - `data/repository/` — `AnalysisRepositoryImpl.kt`, `HistoryRepositoryImpl.kt`, `SettingsRepositoryImpl.kt`, `SessionRepositoryImpl.kt`

4. **ViewModels**  
   - `viewmodel/` — `SplashViewModel.kt`, `WelcomeViewModel.kt`, `AuthLoginViewModel.kt`, `AuthSignUpViewModel.kt`, `AnalyseViewModel.kt`, `ResultsViewModel.kt`, `CommentsViewModel.kt`, `HistoryViewModel.kt`, `SettingsViewModel.kt`, `ProfileViewModel.kt`, `AppViewModelFactory.kt`

5. **UI**  
   - `ui/theme/` — `Color.kt`, `Theme.kt`, `Type.kt`  
   - `ui/components/` — `TrendAnaLogo.kt`, `TrendAnaBottomBar.kt`, `AnalysisProgressChecklist.kt`, `SentimentDonutChart.kt`, `WordCloudPlaceholder.kt`  
   - `ui/screens/` — `SplashScreen.kt`, `WelcomeScreen.kt`, `LoginScreen.kt`, `SignUpScreen.kt`, `AnalyseScreen.kt`, `InvalidUrlScreen.kt`, `ResultsScreen.kt`, `CommentsScreen.kt`, `HistoryScreen.kt`, `SettingsScreen.kt`, `ProfileScreen.kt`

6. **Navigation**  
   - `navigation/` — `TrendAnaRoutes.kt`, `TrendAnaNavGraph.kt`

7. **Entry**  
   - `MainActivity.kt`  
   - `AndroidManifest.xml` (register `android:name=".TrendAnaApplication"`)

## Gradle dependencies (required)

Configured via **version catalog** `gradle/libs.versions.toml` and `app/build.gradle.kts`:

| Capability | Artifacts / plugins |
|------------|---------------------|
| Compose BOM + UI | `androidx.compose:compose-bom`, `material3`, `ui`, `ui-tooling-preview`, `material-icons-extended` |
| Core & Activity | `androidx.core:core-ktx`, `activity-compose` |
| Lifecycle / ViewModel / compose integration | `lifecycle-runtime-ktx`, `lifecycle-viewmodel-compose`, `lifecycle-runtime-compose` |
| Navigation | `androidx.navigation:navigation-compose` |
| Coroutines | `kotlinx-coroutines-android` |
| Room | `room-runtime`, `room-ktx`, KSP `room-compiler` |
| DataStore | `datastore-preferences` |
| Build | Android Gradle Plugin, Kotlin, Compose compiler plugin, **KSP** |

## Feature notes

- **URL rules**: empty URL shows inline validation; URL must contain `instagram`, `facebook`, `twitter`, or `x.com` (case-insensitive) or the app navigates to **Invalid URL**.  
- **Guest mode**: session stored in DataStore; profile account actions are disabled with an explanatory card; mock snackbars describe “real” flows.  
- **Dark mode**: `Settings` toggle persists via DataStore; `MainActivity` applies `AprilTrendAnaTheme(darkTheme = settings.darkTheme)`.  
- **History**: seeded mock rows on first DB open; new runs append via `HistoryRepository.appendFromAnalysis`.  
- **States**: empty history list, empty comment tab, null analysis on results, loading indicators on auth and analysis pipeline.

## How to replace mock data with a real API later

1. **Keep domain contracts** (`AnalysisRepository`, `SessionRepository`, etc.) stable so the rest of the app stays unchanged.

2. **Add a remote layer** under `data/remote/` (e.g. Retrofit + OkHttp, typed DTOs, mappers DTO → domain models). Do **not** leak DTOs into `viewmodel` or `ui`.

3. **Swap implementations** in `AppContainer`: bind `AnalysisRepository` to `AnalysisRepositoryApi` instead of `AnalysisRepositoryImpl`, or use an interface + factory.

4. **Network behavior**: in the real `analyze` implementation, emit the same `AnalysisProgress` stages (or map backend streaming/WebSockets into those states). Replace `MockCommentProvider` with API responses; keep `WordFrequencyAnalyzer` on-device or move to server if desired.

5. **Auth**: replace `SessionRepositoryImpl` with a version that exchanges credentials for tokens, stores them in **EncryptedSharedPreferences** or **DataStore** (secure), and refreshes session.

6. **History**: optionally sync Room with server IDs or replace local cache with remote paging; keep `HistoryRepository` as the single entry point.

7. **Error handling**: map HTTP/IO errors to user-facing messages in the repository or a thin use-case layer; continue exposing `AnalysisProgress.Failure` or `Result` types.

8. **Testing**: retain mock implementations in `test/` or a `debug/**` source set to run UI tests without a backend.

---

**Package namespace**: `com.example.apriltrendana` (matches Android Studio project). Rename when you publish.

**Build**: `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`).
