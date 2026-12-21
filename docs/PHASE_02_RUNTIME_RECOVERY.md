# Phase 02 runtime recovery

## Completed in this pass

- Added the Android 13+ `READ_MEDIA_AUDIO` permission and retained `READ_EXTERNAL_STORAGE` only through API 32. Python manifest tests assert both sides of this boundary.
- Reconstructed `IOUtils.isWritableDirectory(File)` from its decompiler control-flow comments. It rejects null, missing, and non-directory paths, writes a one-byte temporary probe in a directory, and removes the probe in a `finally` block. JVM tests cover writable, missing, non-directory, and null inputs.

## Phase 02 exit status

Phase 02 is not complete. The repository still contains critical-path decompiler stubs in playback, local media import, and UI/framework code. The emulator launch and offline local playback acceptance flow have not been demonstrated. Retired cloud features also need to be gated and inventoried before the phase can be considered complete.

The acceptance work remains the plan's `OFFLINE_LOCAL_PLAYBACK_V1` path: install and launch without network or an account, browse local audio, play the project fixture through the real playback service, and stop cleanly. Completing that flow requires recovery of the relevant local store/import and playback call paths, automated coverage, and an emulator run.

## Verification environment

The Python suite can check snapshot and manifest invariants without an Android SDK. Android unit tests require JDK 17 and the Android SDK. The machine used for this pass initially selected a Java 11 JRE; a JDK 17 installation is present and Gradle verification is being retried with that toolchain. Emulator availability is checked separately because an APK build alone does not prove runtime behavior.
