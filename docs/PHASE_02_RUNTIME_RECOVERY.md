# Phase 02 runtime recovery

## Completed in this pass

- Added the Android 13+ `READ_MEDIA_AUDIO` permission and retained `READ_EXTERNAL_STORAGE` only through API 32. Python manifest tests assert both sides of this boundary.
- Reconstructed `IOUtils.isWritableDirectory(File)` from its decompiler control-flow comments. It rejects null, missing, and non-directory paths, writes a one-byte temporary probe in a directory, and removes the probe in a `finally` block. JVM tests cover writable, missing, non-directory, and null inputs.
- Recovered the playback service command receiver: it reads the generic broadcast's `command` extra, translates legacy and cloud command names to the service dispatcher actions, and ignores empty commands.
- Recovered the all-local auto-playlist check and remote-song existence query, preserving the snapshot SQL and closing cursors on all paths.
- Recovered the chart/release feature gate from its decompiled control flow, including account and Nautilus/Woodstock entitlement checks and preference release in `finally`.
- Recovered the music filter decision table and extracted a pure mapping helper. JUnit covers all eight combinations and maps to the six filters.
- Made the Phase 01 resource generator's `--check` comparison line-ending tolerant on Windows and updated its output generation to preserve the Phase 02 media permission additions. The current Python suite passes 28 tests; the Android JVM suite has six tests.
- A clean `:app:assembleDebug :app:testDebugUnitTest` run passes under JDK 17 and the installed Android SDK. The APK is 19,316,603 bytes, package `com.google.android.music`, version `8.22.8261-1.P` / code 82611, target SDK 28, signed with the local Android Debug certificate.

## Phase 02 exit status

Phase 02 is not complete. The repository still contains 41 critical-path decompiler stubs, including the core song-list queueing path and local media import methods. The emulator launch and offline local playback acceptance flow have not been demonstrated. Retired cloud features also need to be gated and inventoried before the phase can be considered complete.

The acceptance work remains the plan's `OFFLINE_LOCAL_PLAYBACK_V1` path: install and launch without network or an account, browse local audio, play the project fixture through the real playback service, and stop cleanly. Completing that flow requires recovery of the relevant local store/import and playback call paths, automated coverage, and an emulator run.

## Verification environment

The Python suite passes on this Windows checkout after normalizing CRLF/LF comparisons. The Phase 00 audit reports 40 passed, 0 failed, with the expected 323/330 stub ratchet and 0 new stubs. Debug assemble and JVM unit test runs passed with JDK 17 and Android SDK Platform 29. The emulator binary is installed, but the API 29 system image is missing and no device is connected, so launch and playback were not verified.
