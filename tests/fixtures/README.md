# Test fixtures

## `tone_440hz_2s.wav`

- **Purpose:** Local-audio fixture for the agreed `OFFLINE_LOCAL_PLAYBACK_V1` acceptance flow (see [`docs/PHASE_00_BASELINE.md`](../../docs/PHASE_00_BASELINE.md)). It will be loaded through the app's real `com.google.android.music.playback2.MusicPlaybackService` / `MediaPlayerController` path on an emulator in Phases 02–03.
- **Origin & license:** Original synthesized sine wave created by [`scripts/generate_fixture.py`](../../scripts/generate_fixture.py) for this project. No sampled, recorded, or commercial audio is used. Dedicated to the public domain under [CC0-1.0](https://creativecommons.org/publicdomain/zero/1.0/).
- **Format:** RIFF/WAVE PCM, 44,100 Hz, 16-bit signed little-endian, mono, 88,200 frames (2.000 s), 440 Hz fundamental at 0.5 full scale (~-6.02 dBFS), 10 ms raised-cosine fade-in/fade-out to avoid clicks.
- **Size:** 176,444 bytes (44-byte canonical PCM header + 176,400 data bytes).
- **SHA-256:** `a7b6b3b123aedd12cf935cad0ae7a05bab3b5117b0702ae6e6b57e029559ef69`
- **Determinism:** The generator verifies that every quantized sample stays at least `1e-6` away from a `.5` rounding boundary, so cross-platform `libm` `sin()` rounding differences of 1 ULP cannot alter any 16-bit sample.

Regenerate or verify without third-party packages:

```sh
python3 scripts/generate_fixture.py
python3 scripts/generate_fixture.py --check
```

`python3 scripts/phase00_audit.py` also validates the WAV header, frame count, and byte-for-byte match against the generator.
