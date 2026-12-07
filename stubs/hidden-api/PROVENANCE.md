# PHASE 01 — hidden-API compile-only stubs

These three classes declare symbols that the decompiled sources reference but
that are **not part of the public `android-29` API surface** (`android.jar`).
They are compiled into `stubs/hidden-api-stubs.jar`, consumed as
`compileOnly`, and are **never packaged into the APK**: at runtime the real
implementations are provided by the Android platform (ART / libcore /
`jdk.unsupported`), exactly as on the original device build.

Only **signatures** are reproduced here. No implementation code was copied
from any upstream project; every method body throws
`UnsupportedOperationException("PHASE01_STUB: ...")`.

## Inventory

| Class | Member(s) | Declared by | In-tree call sites |
|---|---|---|---|
| `dalvik.system.VMStack` | `static Class<?> getStackClass2()` | AOSP `libcore/dalvik` (hidden API, `@UnsupportedAppUsage`) | `com/google/common/flogger/backend/android/AndroidPlatform.java` (3 sites) |
| `sun.misc.Unsafe` | `getUnsafe`, `objectFieldOffset`, `allocateInstance`, `arrayBaseOffset`, `arrayIndexScale`, `compareAndSwap{Object,Int,Long}`, `copyMemory` (2 overloads), `get/put` for `byte/boolean/int/long/float/double` (`(long)` and `(Object,long)` forms) and `Object` | OpenJDK 8 `sun.misc.Unsafe` API (GPLv2+CE, signature-only) | `com/google/common/util/concurrent/AbstractFuture.java`, `com/google/protobuf/UnsafeUtil.java`, `com/google/protobuf/MessageSchema.java`, `com/google/protobuf/Android.java`, `com/google/ads/interactivemedia/v3/a/b/k.java` (reflection on `theUnsafe`) |
| `libcore.io.Memory` | `static void pokeByte(long, byte)`, `static void pokeByteArray(long, byte[], int, int)` | AOSP `libcore/luni` (hidden API) | `com/google/protobuf/UnsafeUtil.java` (4 sites in `Android64/32MemoryAccessor`) |

Surface derivation: every member was harvested from actual call sites in
`sources/` (grep of `unsafe.` / `UNSAFE.` / `Memory.` / `VMStack.` receivers);
no speculative members were added beyond overloads required to type-check
those call sites.

## Rebuilding

```bash
bash scripts/build_hidden_api_stubs.sh
```

The script compiles `stubs/hidden-api/src/**` with the pinned ECJ against the
pinned `android-29.jar` bootclasspath (same toolchain as the Phase 01 local
compile harness) and repacks `stubs/hidden-api-stubs.jar` deterministically
(sorted entries, fixed timestamps) with Python's `zipfile` (no `jar` tool
required).

## Gradle usage

`app/build.gradle` declares:

```gradle
compileOnly files("${rootProject.projectDir}/stubs/hidden-api-stubs.jar")
```

`compileOnly` keeps the classes off the runtime classpath and out of
`classes.dex`; the platform's real implementations are used on device
(Phase 02 runtime work).
