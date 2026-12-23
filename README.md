# Number Name Reveal

A small Kotlin Android app that reveals or hides six preset names from numbered image controls.

## Features

- Six numbered touch targets
- Independent show/hide interaction for each name
- Visibility state restored after activity recreation
- Single-screen Android Views interface
- Academic project compatible with Android 8.0+ (`minSdk 26`)

## Technology

- Kotlin
- Android Views
- AndroidX AppCompat
- ConstraintLayout
- Gradle Kotlin DSL

## Screenshot

![Number Name Reveal](docs/screenshots/reveal-name.png)

## Run

Open the project in Android Studio, sync Gradle, and run the `app` configuration.

From a terminal:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

On Windows, use `gradlew.bat` instead. The debug APK is generated in `app/build/outputs/apk/debug/`.

## Manual verification checklist

- Tap all six controls independently and confirm that each label toggles.
- Rotate the emulator or recreate the activity and check that the visibility state is restored.
- Confirm that all controls remain usable on a narrow display.

## Présentation française

Exercice Kotlin sur les événements tactiles, l’état de visibilité indépendant et la restauration de l’interface après recréation de l’activité.

## Portfolio professionnel / Developer portfolio

[Case studies · Études de cas](https://khaled-abidi-tech.github.io/#projects)
