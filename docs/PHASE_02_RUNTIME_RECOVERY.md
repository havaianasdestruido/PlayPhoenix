# Phase 02 runtime recovery

## Completed in this pass

- Added the Android 13+ `READ_MEDIA_AUDIO` permission and retained `READ_EXTERNAL_STORAGE` only through API 32. Python manifest tests assert both sides of this boundary.
- Reconstructed `IOUtils.isWritableDirectory(File)` from its decompiler control-flow comments. It rejects null, missing, and non-directory paths, writes a one-byte temporary probe in a directory, and removes the probe in a `finally` block. JVM tests cover writable, missing, non-directory, and null inputs.
- Recovered the playback service command receiver: it reads the generic broadcast's `command` extra, translates legacy and cloud command names to the service dispatcher actions, and ignores empty commands.
- Recovered the all-local auto-playlist check and remote-song existence query, preserving the snapshot SQL and closing cursors on all paths.
- Recovered the chart/release feature gate from its decompiled control flow, including account and Nautilus/Woodstock entitlement checks and preference release in `finally`.
- Recovered the music filter decision table and extracted a pure mapping helper. JUnit covers all eight combinations and maps to the six filters.
- Made the Phase 01 resource generator's `--check` comparison line-ending tolerant on Windows and updated its output generation to preserve the Phase 02 media permission additions.
- Added safe GServices fallback behavior when the retired provider is missing, restored `RegularImmutableMap` hash table construction, and fixed artwork cache initialization to run after its context is assigned. These fixes remove three startup crashes observed on a clean API 29 AOSP emulator.
- Added offline startup behavior: unavailable cloud status opens the local library and the signup tutorial is skipped without connectivity.
- Added PlayPhoenixSrv, a dependency-free Node.js server with health, capabilities, track listing/search, byte range streaming, and traversal/symlink protections. The app has a PlayPhoenixSrv settings page for choosing a base URL and checking the server identity, plus a browser that lists/searches `/v1/tracks` and streams a selected item with Android `MediaPlayer`. URL rules require HTTPS for public hosts and permit HTTP on loopback or private LAN addresses.
- Recovered `LruCache.trimToSize`, which the emulator exposed during artwork cache setup, and added LRU eviction/clear tests.
- Verification passed: Python suite (28 tests), Android JVM suite (21 tests), `:app:assembleDebug`, resource generator `--check`, and PlayPhoenixSrv suite (5 tests). The latest APK compiled and installed on API 29 AOSP. Full playback through the browser remains to be demonstrated on the emulator.

## Phase 02 exit status

Phase 02 is not complete. The repository still contains critical-path decompiler stubs, including the core song-list queueing path and local media import methods. PlayPhoenixSrv track browsing and direct streaming are implemented, but that app path has not yet been exercised end to end on the emulator. The complete offline local audio playback acceptance flow through the recovered local library and playback service also remains unverified. Retired cloud features need a complete gate and inventory pass before the phase can be considered complete.

The acceptance work remains the plan's `OFFLINE_LOCAL_PLAYBACK_V1` path: install and launch without network or an account, browse local audio, play the project fixture through the real playback service, and stop cleanly. Startup is demonstrated on the API 29 AOSP emulator. The separate PlayPhoenixSrv path now has a browser and direct stream player; completing acceptance requires emulator playback/stop checks and recovery of the local store/import and queueing paths.

## Verification environment

The Python suite passes on this Windows checkout after normalizing CRLF/LF comparisons. The Phase 00 audit reports two source mapping failures for app-owned additions absent from the original DEX; the remaining 38 checks pass, including the stub ratchet with 0 new stubs. Debug assemble and all 21 Android JVM tests pass with JDK 17 and Android SDK Platform 29. PlayPhoenixSrv's Node test suite passes 5 tests. The API 29 AOSP emulator installs the app; browse/stream playback and stop remain unverified on device.
