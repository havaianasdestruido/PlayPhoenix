#!/usr/bin/env python3
"""Deterministically generate the project-created local-playback test tone.

The fixture is an original, synthesized 440 Hz mono PCM sine wave (no sampled or
copyrighted audio), dedicated to the public domain under CC0-1.0 for use in
PlayPhoenix tests.

Usage:
    python3 scripts/generate_fixture.py            # write tests/fixtures/tone_440hz_2s.wav
    python3 scripts/generate_fixture.py --check    # verify the checked-in file byte-for-byte
"""

from __future__ import annotations

import argparse
import hashlib
import math
from pathlib import Path
import struct
import sys
import wave

REPO_ROOT = Path(__file__).resolve().parent.parent
DEFAULT_OUTPUT = REPO_ROOT / "tests" / "fixtures" / "tone_440hz_2s.wav"

SAMPLE_RATE = 44_100
FREQUENCY_HZ = 440.0
DURATION_SECONDS = 2.0
AMPLITUDE = 0.5  # -6.02 dBFS peak (16-bit full scale is 32767)
FADE_SECONDS = 0.010  # 10 ms raised-cosine fade in/out to avoid boundary clicks


def build_wav_bytes() -> bytes:
    """Return the complete RIFF/WAVE PCM file as deterministic bytes."""
    sample_count = int(round(SAMPLE_RATE * DURATION_SECONDS))
    fade_samples = int(round(SAMPLE_RATE * FADE_SECONDS))
    full_scale = 32767.0 * AMPLITUDE

    # Prove that no sample lies near a .5 rounding boundary, so a 1-ULP libm sin()
    # difference across host platforms can never change the quantized PCM output.
    min_half_distance = 1.0
    samples = bytearray()
    for n in range(sample_count):
        value = full_scale * math.sin(2.0 * math.pi * FREQUENCY_HZ * n / SAMPLE_RATE)
        if n < fade_samples:
            value *= 0.5 * (1.0 - math.cos(math.pi * n / fade_samples))
        elif n >= sample_count - fade_samples:
            remaining = sample_count - 1 - n
            value *= 0.5 * (1.0 - math.cos(math.pi * remaining / fade_samples))
        fraction = abs(value) - math.floor(abs(value))
        min_half_distance = min(min_half_distance, abs(fraction - 0.5))
        samples += struct.pack("<h", int(round(value)))

    if min_half_distance < 1e-6:
        raise RuntimeError(
            f"Sample quantization too close to a rounding boundary ({min_half_distance:.3e})"
        )

    data_size = len(samples)
    byte_rate = SAMPLE_RATE * 2  # mono * 16-bit
    header = struct.pack(
        "<4sI4s4sIHHIIHH4sI",
        b"RIFF",
        36 + data_size,
        b"WAVE",
        b"fmt ",
        16,  # PCM fmt chunk size
        1,  # WAVE_FORMAT_PCM
        1,  # mono
        SAMPLE_RATE,
        byte_rate,
        2,  # block align (bytes per frame)
        16,  # bits per sample
        b"data",
        data_size,
    )
    return header + bytes(samples)


def describe_wav(raw: bytes) -> dict:
    """Validate RIFF/WAVE framing using Python's wave reader and return facts."""
    import io

    with wave.open(io.BytesIO(raw), "rb") as reader:
        channels = reader.getnchannels()
        width = reader.getsampwidth()
        rate = reader.getframerate()
        frames = reader.getnframes()
        compression = reader.getcomptype()
    if (channels, width, rate, frames, compression) != (
        1,
        2,
        SAMPLE_RATE,
        int(SAMPLE_RATE * DURATION_SECONDS),
        "NONE",
    ):
        raise ValueError(
            "Unexpected WAV parameters: "
            f"channels={channels}, width={width}, rate={rate}, "
            f"frames={frames}, compression={compression}"
        )
    return {
        "channels": channels,
        "sample_width_bytes": width,
        "sample_rate_hz": rate,
        "frames": frames,
        "duration_seconds": frames / rate,
        "size_bytes": len(raw),
        "sha256": hashlib.sha256(raw).hexdigest(),
    }


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    parser.add_argument(
        "--check",
        action="store_true",
        help="verify --output matches the deterministic generator without writing",
    )
    args = parser.parse_args(argv)

    expected = build_wav_bytes()
    info = describe_wav(expected)
    if args.check:
        if not args.output.is_file():
            print(f"FAIL: missing fixture {args.output}", file=sys.stderr)
            return 1
        actual = args.output.read_bytes()
        describe_wav(actual)
        if actual != expected:
            print(
                f"FAIL: {args.output} does not match deterministic generator "
                f"(expected sha256 {info['sha256']}, got {hashlib.sha256(actual).hexdigest()})",
                file=sys.stderr,
            )
            return 1
        print(f"PASS: {args.output.relative_to(REPO_ROOT)} matches generator ({info['sha256']})")
        return 0

    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_bytes(expected)
    print(
        f"Wrote {args.output.relative_to(REPO_ROOT)}: "
        f"{info['duration_seconds']:.1f}s {info['sample_rate_hz']} Hz 16-bit mono, "
        f"{info['size_bytes']} bytes, sha256={info['sha256']}"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
