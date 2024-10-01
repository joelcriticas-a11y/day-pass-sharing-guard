# day-pass-sharing-guard — step-up check for members

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

Asks a member for a face check only when a risk rule fires, so most sessions are never interrupted. A wall tablet at the entrance identifies members and sends an unlock signal to the door controller.

> Usable as a starting point; not hardened for production.

## Features

- Readable risk rules in plain Kotlin
- State machine: idle, need face, checking, cleared, blocked
- A match for someone else is a block
- Works with any sign-in you already have

## Quick start

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`. Sync Gradle in Android Studio (JDK 17). Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.80 | similarity needed to count as the same member |
| `Policy.LIVENESS` | 0.50 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 6 | seconds before the same member can trigger again |
| `Policy.MAX_FAILS` | 4 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `RiskRules.kt`
- `StepUpViewModel.kt`
- `Ui.kt`

## Roadmap

- [x] Readable risk rules in plain Kotlin
- [ ] Load rules from a JSON file so they can change without a release
- [ ] Add a velocity rule (too many events per hour)
- [ ] Log rule hits for tuning
- [ ] Unit tests for each rule

## Related

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.

## License

MIT. See `LICENSE`.
