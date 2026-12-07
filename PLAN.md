# PlayPhoenix — Project Build & Recovery Plan

## Goal

Turn the current decompiled Google Play Music 8.22.8261-1.P snapshot into a reproducible Android Gradle project. The result must **build from a clean checkout on GitHub Actions and install and run as an app**, not merely pass a Java compile or produce an APK that immediately crashes.

The repository currently contains decompiled Java under `sources/`, Android resources and a manifest under `resources/`, and the original APK under `bin/og/`. It has no Gradle project or wrapper. The manifest identifies package `com.google.android.music`, `minSdkVersion` 16, `targetSdkVersion` 28, and `compileSdkVersion` 29. Treat those as initial compatibility clues, not unquestionable final settings.

## Definition of “working”

At minimum, the Phase 03 release candidate must:

1. Build reproducibly from a clean clone using the checked-in Gradle wrapper and documented commands.
2. Produce a valid, installable debug APK in GitHub Actions.
3. Install and launch on an Android emulator without a fatal startup exception.
4. Reach a usable library/player screen and play a known local audio fixture (or a local device audio file) through the app's real playback path. Include a basic test proving playback starts and can be stopped.
5. Keep online/network-dependent behavior from preventing offline startup or local playback.
6. Run the repository's automated tests and Android lint/build checks selected by the project without failures.

This acceptance target does **not** promise that the original Google Play Music cloud service, Google account sign-in, subscriptions, casting, or remote catalogue will work: the project is based on an old decompilation and those services may be retired, gated, or dependent on unavailable proprietary infrastructure. Any such limitation must be documented honestly; do not claim a remote feature works based solely on its source code being present.

## PHASE 00 — Establish a reproducible baseline

### Work

- Record the repository layout, tracked files, original APK/decompilation provenance, package/version metadata, manifest components, resource layout, and current Git state.
- Identify the exact decompiler/toolchain if recoverable and compare the decompiled resources and Java sources against the included DEX/APK. Keep the original snapshot available for reference; do not overwrite it as a build output.
- Inventory all Android and Google-specific dependencies: framework APIs, AndroidX/support libraries, Google Play services, generated `R`/BuildConfig classes, embedded vendor code, reflection, native libraries, and resources/assets required at runtime.
- Produce a compile-risk list from decompiler artifacts, including `UnsupportedOperationException("Method not decompiled")`, missing/invalid constructs, package-private API use, synthetic/decompiler-generated classes, and incompatible Android APIs.
- Verify resource and manifest consistency (referenced resources exist, duplicate/invalid declarations, exported-component requirements, permissions, application class, launch activity, and process names).
- Define the smallest real end-to-end local-playback scenario and identify the app screens, services, permissions, and test fixture it needs.
- Add a short `README.md` later in the project setup with the app's origin, build instructions, supported scope, and known service limitations.

### Exit criteria

- A checked-in inventory/risk note identifies what is present, what is missing, and the planned build path.
- The original sources/resources remain intact and reproducible build inputs are distinguishable from generated files.
- A named local-playback acceptance flow and test approach are agreed before build fixes begin.

## PHASE 01 — Port to a conventional Gradle Android project

### Work

- Create a standard single-module Android application project (`settings.gradle`, root and module Gradle files, `gradle.properties`, `app/`, and checked-in Gradle wrapper).
- Move or map the existing source, manifest, assets, and resources into Gradle source sets without losing resource qualifiers. Keep changes reviewable and avoid duplicating large generated trees.
- Pin compatible Gradle, Android Gradle Plugin, JDK, SDK/build-tools, and dependency versions. Start with the manifest's API 29 compile target and API 16 minimum, then adjust only when an evidenced toolchain/API constraint requires it. Document every intentional compatibility change.
- Reconstruct dependency declarations from the source/resource imports and the APK contents. Prefer supported Maven artifacts where available; use local jars only when necessary, with provenance and licenses recorded. Do not silently depend on machine-local Android SDK paths or unpublished credentials.
- Resolve manifest/resource generation under AGP (including `namespace`, generated `R`, and any formerly implicit package behavior). Keep the existing application ID unless a documented install/signing conflict requires a deliberate change.
- Add a `.gitignore` for Gradle/Android build output, local SDK settings, IDE files, and signing material. Do not commit generated APKs, keystores, credentials, or machine-specific configuration.
- Establish initial Gradle tasks for debug assemble, Java/Kotlin compile as applicable, and unit tests. Add a minimal GitHub Actions workflow that sets up the pinned JDK/Android SDK and runs the build on pushes and pull requests.

### Exit criteria

- `./gradlew --version` and `./gradlew :app:assembleDebug` run from a clean checkout using documented prerequisites.
- CI executes the same Gradle wrapper command and produces an APK artifact.
- The build is reproducible without local-only files, manual IDE steps, or secrets.

## PHASE 02 — Recover compilation and runtime behavior

### Work

- Fix compile failures systematically, grouped by root cause. Make the smallest maintainable patches and document any decompiler repair; do not hide broad failures with blanket exclusions or weaken compiler checks.
- Restore or replace generated code only where needed. Resolve missing classes/dependencies, duplicate classes, removed framework APIs, obsolete support-library usage, and resource/manifest build errors.
- Review decompiler-stubbed methods on the app startup, navigation, library, and playback paths. Reconstruct the needed behavior from callers, related classes, and the original APK where possible. If a nonessential retired feature cannot be recovered, isolate it behind a clear unavailable state rather than allowing it to crash the app.
- Add unit tests for repaired logic and manifest/resource checks. Add a small licensed or project-created audio fixture for device/emulator playback testing; do not use copyrighted commercial audio.
- Make startup and local playback robust when offline, unauthenticated, or without Google Play services. Gate cloud-only entry points and provide a usable local-library path; request runtime permissions only when needed.
- Run emulator diagnostics and fix crashes, missing resources, strict-mode/permission issues, and foreground/background service behavior encountered in the acceptance flow.
- Add dependency/license and security checks appropriate to the recovered project. Remove accidental secrets and avoid treating embedded production tokens/keys from the original app as credentials to reuse.

### Exit criteria

- The app installs and launches in an emulator build locally, including without a signed-in Google account or network connection.
- The local music browsing/playback path is implemented rather than stubbed and has automated coverage.
- There are no known startup or local-playback blockers; all remaining unsupported legacy/cloud features are listed with a reason.

## PHASE 03 — Make the app and GitHub CI release-ready

### Work

- Complete the user-visible local music flow: launch, discover or load local/test audio, start playback, show playback state, and stop/exit without crashing. Preserve the existing app UI and architecture where feasible instead of substituting a blank demo screen.
- Add reliable automated checks: unit tests; Android lint (with narrowly scoped, documented suppressions only); debug APK assembly; and an emulator instrumentation/smoke test that installs and launches the APK and exercises playback using the local fixture. If emulator playback automation is not supported on a runner, provide a deterministic instrumentation test for the player state and separately document the manual device check—do not silently drop the functional acceptance requirement.
- Configure GitHub Actions for clean-checkout builds on pull requests and the main development branch. Use pinned Java/Gradle/Android SDK versions, cache only safe build dependencies, upload the debug APK and test/lint reports on success (and useful logs on failure), and never require signing or service-account secrets for CI.
- Verify the workflow from a clean checkout and fix all issues it finds: missing wrapper permissions, dependency resolution, SDK packages, resource merge, DEX/desugaring, manifest merger, tests, and emulator installation/launch.
- Add final build/run instructions and troubleshooting notes to `README.md`, including the APK artifact location and explicit limits of any unavailable Google Play Music services.
- Perform a final clean build and inspect the APK's package ID, version, manifest, launchable activity, and installability. Do not ship a release-signed APK unless a project owner supplies a legitimate signing process outside the repository.

### Release gate — all required

- [ ] Clean checkout: `./gradlew clean :app:assembleDebug` succeeds.
- [ ] GitHub Actions runs the same build successfully on a pull request and uploads the APK.
- [ ] Unit tests and lint pass (or have individually justified documented exceptions).
- [ ] Emulator smoke test installs and launches the APK with no fatal exception.
- [ ] Local audio playback is exercised end-to-end; the test verifies playback state changes and stop/cleanup behavior.
- [ ] Startup and local playback work without cloud access, account credentials, or proprietary CI secrets.
- [ ] Build/run instructions, known limitations, and dependency provenance are documented.
- [ ] No keystore, service-account credential, generated build output, or copyrighted test audio is committed.

**Phase 03 is not complete if CI only compiles code or emits an APK that cannot launch and play local audio.**

## Ongoing constraints and decisions

- Keep patches minimal, traceable, and tested; preserve a note when behavior is inferred because the decompiled method body is unavailable.
- Prefer restoring code needed for the defined working-app scope over attempting to revive every historical feature at once.
- Keep cloud streaming, Google sign-in, casting, billing, and account sync as separate follow-up capabilities unless their dependencies and service availability can be verified. The local app must not be blocked on them.
- Do not lower test quality or silently remove manifest components/resources to get a green build. Any intentional removal or replacement needs a rationale and regression coverage.

---

# REVIVAL EXTENSION (Phases 04+)

Phases 00–03 above are **frozen**. Do not edit them. Everything below is additive and builds on their outputs. If an earlier phase's output lacks something these phases need (e.g. network inventory, UI baseline), do it in Phase 04 instead of reopening 00–03.

## Revival goals

1. **Free and keyless.** No paid services, no API keys the maintainer must buy or hide. Anyone must be able to run their own instance at no cost.
2. **Self-hostable server(s).** Server base URLs are configurable; multiple servers can be added, each with a friendly name.
3. **Metadata** from MusicBrainz, Last.fm, and YouTube Music (WebView-login session, Meld-style).
4. **Scrobbler compatibility** via correct MediaSession/notification (Pano Scrobbler does the scrobbling).
5. **Background reliability:** battery-exemption prompt, screen-off playback.
6. **Customizable Home:** users can reorder, hide, and choose list/grid layouts for sections.
7. **Dark mode** and a **now-playing widget**.
8. **UI continuity:** Material Design 2 (2017 look) and the original identity preserved (see *UI/UX Guidelines*).

## PHASE 04 — Retrofit inventory and configuration seam

Purpose: produce what later phases need, without touching Phases 00–03 text.

### Work

- **Network surface table:** every hostname/URL/template/API path/auth endpoint/remote flag in source, resources, and APK strings → purpose, using class, protocol, auth scheme, and what breaks if removed. Check in as `docs/network-surface.md`.
- **Playback-path inventory:** classes handling MediaSession, notifications, foreground service, wake/Wi-Fi locks, audio focus, track-metadata publishing, and any existing app widgets.
- **UI baseline:** reference screenshots of every reachable screen (portrait/landscape) from the original APK under `docs/ui-baseline/`; list the theme, colors, typography, and navigation pattern in use (expected: Material Design 2, 2017).
- **`ServerConfig` seam:** one place every network host is read from; defaults preserve original values; unit/CI check that no hostname is hardcoded outside it.
- **Home screen section inventory:** list every section/card row on Listen Now/Home and library tabs (e.g. recent, most played, radio, playlists) and the data source of each.

### Exit criteria

- The three docs exist; `ServerConfig` is the sole host source; the app still passes the Phase 03 gate.

## PHASE 05 — Multi-server support (self-hosted, free)

### Work

- **Server registry:** user can add, edit, remove, enable/disable any number of servers: *base URL*, **friendly name** (e.g. “Servidor do Pato”; display name is the friendly name, never the raw domain unless none is set), optional token. Settings screen entry in the existing Settings style; “Test connection” via `GET /v1/ping`; validation (HTTPS required except localhost/LAN in debug builds).
- **Server contract:** `docs/server-api.md` + OpenAPI covering ping/**capabilities**, library listing, stream URL resolution, radio stations/next tracks, most-played/charts, ratings, search. Server declares capabilities; the app shows only what's declared. Adapters isolate any original proprietary wire format (mark inferred details).
- **Section naming rule across servers:**
  - 0 or 1 server contributing a section → original label (e.g. “Most played”).
  - 2+ servers contributing the same section → one section per server, labelled `<Section> (<friendly name>)`, e.g. “Most played (Servidor do Pato)”.
  - Local/stock sources keep their original labels.
- **Reference server** in `server/` (Node.js, minimal dependencies, free to host): serves the operator's **own or properly licensed/CC audio only**, plus radio and “most played” derived from that server's own play events. The server **must not** host or proxy other people's copyrighted music; document this in the server README and enforce it by design (no ingest of third-party catalogues, no scraping of audio).
- **Radio:** support Icecast/Shoutcast-style internet-radio URLs and server-curated stations; no copyrighted file hosting.
- **Offline-first invariants:** unreachable/misconfigured servers never block startup or local playback; failed servers show the app's existing unavailable pattern per section.

### Exit criteria

- Two reference servers with different friendly names produce duplicated, correctly labelled sections; one server produces the stock label.
- MockWebServer/instrumentation test proves no requests go to non-configured hosts.
- Capability gating and server-down behavior are covered by tests.

## PHASE 06 — Home customization

### Work

- User control over every Home/library section: **drag to reorder, hide/show, per-section layout** (list or grid/cards where the original supports it; add list mode where it doesn't). Reset-to-default always available.
- Persist per-section config keyed by a stable section ID plus server ID (so multi-server sections are independently movable/hideable).
- Entry point in the existing overflow/Settings pattern (e.g. “Customize Home”), with a Material Design 2 edit mode (drag handles, visibility toggles). No change to default layout: out-of-the-box Home equals the original.
- Tests: ordering/visibility persistence, migration when servers are added/removed, accessibility labels on drag handles.

### Exit criteria

- All sections are reorderable/hideable/layout-switchable; defaults unchanged; state survives restart and server changes.

## PHASE 07 — Metadata providers (MusicBrainz, Last.fm, YouTube Music)

### Work

- **Provider abstraction:** `MetadataProvider` (track/album/artist info, biography, tags, listener stats, images) with a merging repository, disk cache with TTL, per-provider rate limiting, and per-provider enable switches. Providers fail silently back to original screen content.
- **MusicBrainz:** identity backbone (MBIDs); descriptive `User-Agent`; ≤1 request/second; caching; terms respected.
- **Last.fm:** bio, tags, similar artists, listeners/playcount. Keyless for maintainers: the **user supplies their own free API key** in Settings (or a self-hoster injects one at build time via a variable); never committed; “not configured” state handled gracefully.
- **YouTube Music, Meld-style (experimental, off by default):**
  - Login through an in-app **WebView** to the user's Google account; capture the resulting session cookies and use them for unofficial YouTube Music requests. No API key, no payment.
  - Treat cookies as credentials: store only in encrypted storage (Android Keystore-backed), never log, never send to any PlayPhoenix server or third party, provide “Sign out / clear session”, exclude from backups.
  - Scope is **metadata** (artist/track info, listener-style stats where available). Streaming playback from YouTube is out of scope unless explicitly decided in a later phase, since it carries additional ToS risk.
  - Document honestly: unofficial, can break at any time, Google may block embedded-WebView sign-in or require UA/flow tweaks, use at the user's own risk. Isolate behind the provider interface so breakage cannot affect the app.
- **Listener-stat views:** Last.fm only / YouTube Music only / both side by side; a combined total exists but is hidden under advanced. Label with the provider's real metric and period; never invent “monthly listeners” where a provider doesn't supply it.
- Tests with recorded fixtures (no live network in CI).

### Exit criteria

- Artist/track screens show bio, tags, and stats from fixtures; view modes work; failures degrade silently; no secrets in the repo; the WebView session flow is verified manually and documented.

## PHASE 08 — System integration: MediaSession, background, widget

### Work

- **Scrobbler compatibility:** foreground service (`mediaPlayback` type where required), proper `MediaSession` and MediaStyle notification with complete metadata (title, artist, album, album artist, duration, art) and accurate `PlaybackState` (position, speed, actions). `POST_NOTIFICATIONS` requested contextually (API 33+). Audio focus and becoming-noisy handled. **No built-in scrobbling**; Pano Scrobbler reads the session. Verify with `dumpsys media_session` and a manual Pano check recorded in `docs/manual-checks.md`.
- **Screen-off playback:** partial wake lock and Wi-Fi lock held only while playing, released on pause/stop; leak tests.
- **Battery optimization:** on first launch (after reaching the main screen) show an in-style rationale dialog, then `ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`. Ask once, remember the answer, never nag, retry available in Settings, skip if already exempt. Note that Google Play restricts this permission (fine for GitHub distribution).
- **Now-playing widget:** if the original already has one, preserve and fix it; otherwise add a home-screen widget (art, title, artist, play/pause/next/previous, tap opens the player) in Material Design 2 style, updating from the MediaSession state, with sensible resize behavior and an empty/idle state.

### Exit criteria

- Correct session metadata/state verified; playback continues with screen off; battery prompt appears once; widget updates with playback and controls work.

## PHASE 09 — Dark mode and final conformance

### Work

- **Dark theme** consistent with Material Design 2 dark guidelines (2017 era), derived from the original palette: follow system / light / dark option in Settings, default = original look (light) or follow-system as decided and documented. Cover all screens, dialogs, notification/widget, and new screens; fix contrast issues.
- Review every new/changed screen against the UI/UX Guidelines and the Phase 04 baseline (before/after screenshots, light and dark).
- Full regression in CI: Phase 03 gate plus Phases 05–08 exit criteria from a clean checkout.
- Update `README.md`: custom/multiple servers, copyright rule for server operators, Last.fm key, YouTube Music experimental login and risks, Pano Scrobbler setup, battery/permission notes, dark mode, widget, and unsupported legacy features.

### Exit criteria

- All gates green; UI checklist signed off; documentation complete.

## UI/UX Guidelines (strict)

Add, don't redesign. PlayPhoenix must still look and feel like Google Play Music 8.22.

1. **Material Design 2 (2017).** Keep the original components, elevation/shadows, typography, iconography, color palette, motion, and navigation (drawer/tabs/now-playing). Do not introduce Material 3/Material You components, dynamic color, or modern redesigns.
2. **Additions where users already look:** new settings in existing Settings; metadata as extra sections below existing content on artist/album screens; no new top-level navigation unless unavoidable and justified.
3. **Defaults equal the original.** Everything new (servers, providers, YouTube Music, custom layouts) is off/hidden or identical to stock by default.
4. **No regressions by omission.** Don't remove or move original entry points; unavailable features use the app's existing empty/unavailable patterns, never raw errors or dead buttons.
5. **Dialogs and prompts** match the original style: concise copy, one primary action, rationale before system permission prompts.
6. **Truthful labels:** metrics show real source and period; server sections use friendly names.
7. **Accessibility** no worse than the original: content descriptions, touch targets, contrast; new strings in `strings.xml`.
8. **Verification:** UI-touching PRs include before/after screenshots against `docs/ui-baseline/`.

## Extension constraints

- Never commit API keys, tokens, cookies, keystores, or credentials.
- Never host, ingest, or proxy third-party copyrighted audio in the reference server.
- Respect Last.fm and MusicBrainz terms; treat YouTube Music access as experimental and at the user's own risk.
- Keep patches minimal and tested; record inferred behavior; do not edit Phases 00–03.
