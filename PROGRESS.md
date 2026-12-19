# CallMind — Progress Log

This file is updated after every task. Newest entry first.
Each entry says, in plain words: what was built, what was tested, and what is next.

## Where things stand

| Milestone | What it covers | Status |
|---|---|---|
| 0 | Project, signing key, automatic build and release, welcome screen | Done. CallMind 1.0.1 published and verified |
| 1 | Sign-in, Gemini key entry and backup, Drive folders, Settings, update checker | Not started |
| 2 | Record button, import, folder watching, skip list | Not started |
| 3 | Processing queue, first listening pass, confirmation card, Conversation screen, save to Drive | Not started |
| 4 | People, Word Ledger, patterns, Before Call | Not started |
| 5 | Daily memo, reminders, phone calendar events | Not started |
| 6 | Search and export | Not started |
| 7 | Design polish, app lock, spending cap, battery walkthrough, diagnostics | Not started |

---

## 2026-12-19 — First release: CallMind 1.0.1

**What was built**
- Merged Milestone 0 into main. The release workflow published **CallMind 1.0.1** under the repository's Releases, with the app file `CallMind-1.0.1.apk` (1.4 MB) attached.

**What was tested**
- First attempt stopped at its safety check because the `KEY_ALIAS` secret was missing. Nothing was published. The owner added it and re-ran the build, and it passed.
- Downloaded the published APK and checked it independently: signed with the CallMind key (SHA-1 `F5:00:0B:D7:…:DF:E9:AE` matches), package `com.arjundixit.callmind`, version 1.0.1, Android 10 and newer.

**What is next**
- Milestone 1 (sign-in, Gemini key, Drive folders, Settings, update checker) waits for the owner's go-ahead.

**Notes for future sessions**
- Claude cannot re-run GitHub Actions builds or read or set secrets from its session (GitHub refuses it). A new release starts only when a change lands on main, or when the owner clicks "Re-run" in the Actions tab.
- Every change merged into main publishes a new version, including changes to notes like this file.

---

## 2026-12-19 — Milestone 0: project, signing key, automatic releases, welcome screen

**What was built**
- The Android app project: Kotlin, Jetpack Compose, Material 3 with our own indigo theme. Package `com.arjundixit.callmind`. Runs on Android 10 and newer.
- The welcome screen: the CallMind mark (five rounded sound bars on an indigo tile that gently "breathe"), the name, the line "Every conversation, remembered." and the version number at the bottom. It follows the phone's light or dark mode. Pictures: `app/src/test/screenshots/`.
- The app icon: the same sound-bar mark on an indigo background, including the single-colour version Android uses for themed icons.
- The release signing key at `keystore/release.jks`. Its two passwords exist nowhere in this repository; they live only in GitHub secrets.
  - SHA-1 fingerprint: `F5:00:0B:D7:43:08:64:24:F1:FA:72:80:C2:A8:E6:82:DC:DF:E9:AE` (needed for Google sign-in in Milestone 1)
  - SHA-256 fingerprint: `B2:20:E6:78:EB:9F:1E:6A:22:AD:A2:E2:A4:80:35:0D:94:28:AE:D4:A3:08:59:08:55:63:BD:82:14:D3:D2:65`
  - Valid until 2054.
- Automatic releases (`.github/workflows/release.yml`): every change that lands on main builds the app, signs it, checks it was signed with the CallMind key, and publishes it as a GitHub Release named "CallMind 1.0.N". N goes up by one each time.
- Automatic checks (`.github/workflows/check.yml`): every proposed change (pull request) is built first, so a broken change is caught before it reaches main.
- A screenshot test that draws screens on the computer without a phone, so each new screen can be shown before it is installed.

**What was tested**
- Built the signed app here with the real key: signature verified, certificate matches the CallMind key, package name correct, minimum Android 10.
- Version numbering: a test build numbered 7 came out as version 1.0.7.
- Searched every file on this computer for the two passwords after the build: found in none.
- Rendered the welcome screen in light and dark mode: both look right.
- Not yet tested: the release workflow itself. It runs for the first time when this work is merged into main.

**What is next**
- Owner: add the 3 secrets in GitHub (Settings → Secrets and variables → Actions), then merge. (Done; see the entry above.)
- Milestone 1 (sign-in, Gemini key, Drive folders, Settings, update checker) waits for the owner's go-ahead.

**Open points for the owner**
- The repository is public, so anyone can download the signing key file. It is locked with two long random passwords, which keeps it safe in practice, but the passwords must never leak: whoever has the file plus the passwords can publish fake "updates" that phones accept as genuine CallMind.
- Releases are published in this repository, but the blueprint's update checker reads releases from `callmind-site`. This needs a decision in Milestone 1: point the checker here, or also publish releases there.

---

## 2026-12-19 — Project blueprint and progress log

**What was built**
- `CLAUDE.md`: the full CallMind product blueprint, copied word for word from the owner's spec. Every future work session reads this first, so it acts as the rulebook for the whole app.
- `PROGRESS.md`: this log, with the milestone table above.

**What was tested**
- Checked that `CLAUDE.md` starts at "# CallMind — Product Blueprint" and ends at milestone 7, with nothing added, removed or reworded.
- Checked that special characters came through intact (the "—" dash and the "₹" sign).
- No app code exists yet, so there was nothing else to test.

**What is next**
- Milestone 0: set up the Android project, create the signing key, set up automatic build and release on GitHub, and build the welcome screen.
- Waiting for the owner's go-ahead before starting it.
