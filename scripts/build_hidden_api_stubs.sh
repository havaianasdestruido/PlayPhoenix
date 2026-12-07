#!/usr/bin/env bash
# PHASE 01: rebuild stubs/hidden-api-stubs.jar from stubs/hidden-api/src.
#
# Uses the same pinned ECJ + android-29.jar toolchain as the local Phase 01
# compile harness, then packs the .class files with Python zipfile (the
# sandbox JRE has no `jar` tool). Output is deterministic: entries sorted,
# fixed timestamps.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
JRE="${PHASE01_JRE:-/home/user/toolchain/jre/jdk4py/java-runtime/bin/java}"
ECJ_JAR="${PHASE01_ECJ:-/home/user/toolchain/bapk/libs/ecj-4.6.1.jar}"
ANDROID_JAR="${PHASE01_ANDROID_JAR:-/home/user/toolchain/ajm/android-29.jar}"
OUT_JAR="$ROOT/stubs/hidden-api-stubs.jar"
OUT_CLASSES="$ROOT/build/hidden-api-classes"

rm -rf "$OUT_CLASSES"
mkdir -p "$OUT_CLASSES"

mapfile -t SOURCES < <(find "$ROOT/stubs/hidden-api/src" -name '*.java' | sort)
echo "Compiling ${#SOURCES[@]} stub sources with ECJ..."
"$JRE" -jar "$ECJ_JAR" \
    -source 1.8 -target 1.8 \
    -bootclasspath "$ANDROID_JAR" \
    -d "$OUT_CLASSES" \
    "${SOURCES[@]}"

python3 - "$OUT_CLASSES" "$OUT_JAR" <<'PY'
import sys, zipfile, pathlib
classes_dir, out_jar = pathlib.Path(sys.argv[1]), pathlib.Path(sys.argv[2])
entries = sorted(p for p in classes_dir.rglob("*.class"))
assert entries, "no class files produced"
with zipfile.ZipFile(out_jar, "w", zipfile.ZIP_DEFLATED) as zf:
    for p in entries:
        info = zipfile.ZipInfo(p.relative_to(classes_dir).as_posix(),
                               date_time=(1980, 1, 1, 0, 0, 0))
        info.compress_type = zipfile.ZIP_DEFLATED
        info.external_attr = 0o644 << 16
        zf.writestr(info, p.read_bytes())
print(f"wrote {out_jar} ({len(entries)} entries)")
PY
