# CallMind — Product Blueprint

## Working with the owner
- The owner (Arjun) is not technical. Explain everything in plain language. Never ask him to run commands or edit code; do it yourself.
- After every task, update PROGRESS.md: what was built, what was tested, what is next.
- Do one milestone at a time. Never start the next milestone unasked.

## What the app does
1. Brings in audio: an in-app record button; import via Android Share and a file picker (WhatsApp audio, recorder files, any audio); watching one recordings folder the user picks.
2. Processes it: Hinglish transcript with speaker labels ("Me" and the other person) and timestamps; title, summary, facts, promises, amounts, dates.
3. Profiles every person: history, Word Ledger, behaviour patterns.
4. Reminds: a daily memo at the user's chosen time; reminders for promises due (both directions).
5. Briefs before a call: a 30-second "Before Call" view on each person.
6. Searches everything and jumps to the exact moment in the audio.
7. Exports a transcript, a profile, a date range or everything.

## Principles
- Simple and premium. One main action per screen. Plain words only; never show "token", "API", "sync" or error codes to the user.
- No server. Each user signs in with Google and uses their own Drive for storage and their own Gemini API key for intelligence. The developer never receives user data.
- FREE TIER BY DEFAULT. Design for Gemini free-tier limits: a persistent processing queue; on rate-limit or quota errors, back off and retry, and when the daily quota is used up, pause until it resets and show "Waiting for tomorrow's free quota". The same code must work on the paid tier with no changes. Settings shows which tier the key appears to be on, and a one-line note that the paid tier keeps data out of Google's product improvement.
- Evidence first: every extracted fact, promise and pattern stores the quote and timestamp it came from. Nothing without a source is shown.
- Behaviour, not character: patterns describe observed actions ("delayed 3 of 4 payments"), never personality labels. No pattern is shown until it has at least 3 pieces of evidence.
- The app never sends messages or acts on the user's behalf. It drafts and reminds; the user decides.

## Technology
- Kotlin, Jetpack Compose, Material 3 with a custom theme. Minimum Android 10 (API 29). Package com.arjundixit.callmind.
- Room (SQLite) with FTS5 for the on-phone index. The index can always be rebuilt from Drive.
- WorkManager for the processing queue. A foreground service (type microphone) for recording.
- Google sign-in via Credential Manager; Drive access via the Authorization API with ONLY the scopes drive.file and drive.appdata. Never request any other Google scope. Reminders go to the phone's own calendar provider and notifications, not the Google Calendar API.
- Drive REST API v3. Gemini REST API (generativelanguage.googleapis.com); use the Files API for audio over 20 MB.
- Gemini key stored with Android Keystore-backed encryption, plus an encrypted backup in the Drive appDataFolder so a reinstall restores it after sign-in.
- Audio saved as mono AAC, 16 kHz, about 24 kbps, in 5-minute chunks while recording.
- Remote config: on launch, fetch config.json from https://raw.githubusercontent.com/psychologymatters561-design/callmind-site/main/config.json holding model names and prompt versions; fall back to bundled defaults. It never contains secrets.
- Models: a low-cost audio-capable Gemini model for the listening pass, a smarter Flash model for text analysis. Both must be available on the free tier. Check current model names in Google's Gemini docs at build time.
- Update checker: compare the app version with the latest release at https://api.github.com/repos/psychologymatters561-design/callmind-site/releases/latest and show "Update available" with a download link.

## Drive structure (created automatically on first sign-in)
CallMind/
  01_Conversations/YYYY/MM/  one folder per conversation: original audio (never edited), transcript.md, data.json
  02_People/  one profile.md per person
  03_Reminders/  ledger.json
  04_Exports/
  99_System/  playbook.md (user corrections), settings.json, index backup
Files have one permanent home by date and are never moved. People and topics are links in the index, not folders.

## Processing pipeline (spend as little as possible)
- Gate 0, on the phone, free: skip audio under 30 seconds, skip numbers on the skip list, skip duplicates, trim long silences.
- Pass 1, one call to the low-cost audio model: return JSON with transcript segments (speaker, start time, text), title, one-line headline, 5-line summary, facts, promises (who, to whom, what, due date), amounts in rupees, dates, people mentioned, topics. Instructions: write Hinglish as spoken; normalise amounts ("dhai crore" = ₹2.5 Cr) and places; mark unclear audio as [unclear], never guess.
- Confirmation card: amounts, dates and promises are shown for a one-tap confirm or fix before they count.
- Pass 2, text only, smart model, only for conversations over 2 minutes: update the person's rolling profile using Pass 1 JSON plus the current profile (capped at about 1,500 words). Never resend old transcripts.
- Patterns (promise kept %, average delay, contradictions, payment behaviour) are computed by code from the Word Ledger. The AI only writes the plain-language interpretation.
- Before Call briefing is generated only when opened, and cached until the next conversation with that person.
- Search uses the on-phone index first; the AI reads only the top 5 matching snippets when the user asks a question.
- Monthly spending cap and usage meter in rupees (estimated from token counts); processing pauses at the cap.

## Screens
1. Home: search bar at the top; today's memo (due promises, who to call, what's pending); a large round Record button and an Import button.
2. People: list with a reliability dot (green reliable, amber watch, red repeated broken promises). Person page tabs: Before Call, History, Patterns, plus Export.
   - Before Call: where things stand, open promises both ways, amounts under negotiation, their concerns, suggested opening, 3 questions to ask, things to avoid.
   - History: every conversation, newest first, each with its one-line headline.
   - Patterns: promise reliability, consistency (contradictions with both quotes), payment behaviour, negotiation style, how they decide, communication habits, relationship trend. Each with evidence links. Users can dispute a pattern; disputes are saved to playbook.md and respected from then on.
3. Conversation: headline, summary, then the full transcript; tapping a line plays the audio from that moment; download button.
4. Settings: account, Gemini key (test, replace), recordings folder, skip list, memo time, reminders on/off, monthly cap and usage meter, fingerprint lock, battery-setup walkthrough, Send Diagnostics, about and version.

## Search
One search bar across conversations, people, promises and topics. Results show the matching sentence, person, date and a play button that jumps to the moment.

## Export
Scope: one conversation, one person, a date range, or everything. Formats: PDF, Markdown, and LLM Pack (one Markdown file with a context header explaining what it is, then profile, timeline and transcripts, sized to fit other AI tools). Option to hide names and phone numbers. Uses the Android Share menu.

## Design
Premium and calm: dark and light themes, one accent colour (deep indigo), generous spacing, large readable type, smooth transitions, no clutter. Every wait shows progress in words. Every error says what happened and what to do, in one plain sentence.

## Safety
Fingerprint app lock. No analytics or third-party trackers. Send Diagnostics exports a log file with no transcripts, names or keys.

## Milestones
0. Project, signing key, GitHub Actions build and release, welcome screen.
1. Sign-in, key entry and backup, Drive folders, Settings, update checker.
2. Record button, import, folder watching, skip list.
3. Queue, Pass 1, confirmation card, Conversation screen, save to Drive.
4. People, Word Ledger, patterns, Before Call.
5. Daily memo, reminders, phone calendar events.
6. Search and export.
7. Design polish, app lock, spending cap, battery walkthrough, diagnostics.
