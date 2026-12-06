# PHASE 00 — Baseline notes, findings and the planned build path

This directory holds PHASE 00 of [`PLAN.md`](../../PLAN.md): the reproducible
baseline for the decompiled Google Play Music 8.22.8261-1.P snapshot that lives
in this repository.

The artefacts live here:

| file | what it is |
| --- | --- |
| `PHASE_00_INVENTORY.md` | **generated** inventory — every number is recomputed from the working tree by `tools/phase00/phase00_report.py` |
| `PLAYBACK_ACCEPTANCE_FLOW.md` | the named local-playback acceptance flow, the app screens/services it touches, the fixture, and the test approach agreed before build fixes start |
| `phase00-report.json` | the raw machine-readable report the Markdown is rendered from |

Regenerate at any time (nothing is hand-edited):

```bash
python3 -m pip install -r tools/phase00/requirements.txt   # one-off
python3 tools/phase00/phase00_report.py --write
```

The script never writes inside `sources/`, `resources/` or `bin/`; it only reads
them. `--write` touches `docs/phase-00/` and nothing else. The analysis tool
itself is documented in [`tools/phase00/README.md`](../../tools/phase00/README.md).

---

## 1. What the snapshot is

* **App**: Google Play Music `8.22.8261-1.P` (versionCode `82611`), package
  `com.google.android.music`, `minSdkVersion 16`, `targetSdkVersion 28`,
  `compileSdkVersion 29`.
* **Origin**: APKMirror "nodpi, minAPI16" bundle, checked in unmodified as
  `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk`
  (15,921,930 bytes, SHA-256 recorded in the generated inventory).
  It is still signed with the original Google certificate (`CN=Android, O=Google
  Inc., L=Mountain View, ST=California, C=US`), APK signature v1 + v2 + v3.
* **Build stream** (from `resources/build-data.properties`): Google Blaze
  `release blaze-2016.10.31-3`, label `gmscore_v9.1_SDK_RC07`, built
  2017-03-13. That file is the only build-provenance record in the repository.
* **Decompiler**: JADX, identifiable from `/* loaded from: classes.dex */` /
  `/* loaded from: classes2.dex */` headers, `/* JADX INFO: ... */` comments,
  `JADX WARN` / `JADX ERROR` blocks, and JADX's local-variable naming
  (`i`, `i2`, `z`, `sb`, `valueOf`) plus `AnonymousClass3`-style inner-class
  files. Every Java file carries at least one column-0 `/* loaded from:
  classes.dex */` or `classes2.dex */` header marking the primary class
  (5,336 files have exactly one; the rest add one per inner class or
  `$$Lambda$` file in the same class file). Both DEX names occur, which proves
  the two-DEX layout below.
  The exact JADX release is not recoverable from the tree (JADX did not stamp
  its version in this era); the `JADX WARN`/`JADX ERROR` pass names
  (`InitCodeVariables`, `BlockProcessor`) place it in the JADX 0.9.x–1.0 era.
* **Original snapshot kept intact**: `bin/og/*.apk` is the authoritative
  reference and is never overwritten by a build. All decompiled material stays
  under `sources/` and `resources/`; PHASE 01 *adds* a Gradle project beside
  them instead of rewriting them.

### Source/resource vs DEX/APK comparison (what the generated report proves)

* **DEX coverage is complete.** A class-by-class comparison of the 16,684 DEX
  classes (7,529 top-level, 9,155 inner) against the 7,587 Java files shows the
  decompilation dropped **no** class: every top-level DEX class has a matching
  source file. The reverse direction is the interesting one: 76 Java files have
  no class in the DEX — they are javac / AutoValue / lambda artefacts
  (`Foo$$Lambda$0`, `AutoValue_Bar`) that the decompiler materialised as source
  files. They will collide with the compiler if left in a Java source set
  (duplicate classes) and are candidates for removal once the corresponding
  original source path is understood.
* **No other toolchain remnants.** No Kotlin metadata, no `resources.arsc`
  equivalent in the tree, no Gradle files, no wrapper, no CI configuration, no
  `.gitignore`. The repository is exactly `PLAN.md` + `sources/` + `resources/`
  + `bin/og/`.
* **`resources/` is a rewritten tree, not an extraction.** `META-INF/MANIFEST.MF`
  is the JAR signature of the *original APK*, and re-hashing it against the
  working tree fails for every file. Hashing the entries inside `bin/og/*.apk`
  succeeds (see the generated report). Two consequences:
  1. The JAR metadata is provenance evidence and must **not** be "fixed" or
     regenerated; it stays next to `bin/og/` as reference material.
  2. Everything in `resources/res/` was re-serialised by the decompiler:
     XML is now plain text (good, and all 3,498 files parse), and resource file
     names were rewritten — the 177 nine-patch PNGs of the APK are ordinary
     `*.png` in the working tree that still carry the `npTc` chunk. Content is
     usable (AAPT2 honours `npTc`), but the `.9.png` naming convention and the
     `res/` flat naming are gone, and the mapping between `public.xml` names and
     files relies on the resource-name table, not on file names.

---

## 2. Repository layout and what is generated vs. input

```
PLAN.md                      plan (hand-written)
bin/og/*.apk                 original signed APK — reference input, never overwritten
resources/AndroidManifest.xml        decompiled text manifest (592 lines)
resources/res/**             decompiled resources, 3,498 files, 404 configuration folders
resources/assets/**          assets (MusicClients.xml, config.xml, DIAL CA certs)
resources/META-INF/**        original APK JAR signature metadata — provenance only
resources/classes.dex|classes2.dex   copies of the APK DEX — reference only
resources/build-data.properties      Google build provenance
resources/com/.../google.jks         a 70-entry BKS keystore shipped in the APK
sources/**/*.java            7,587 decompiled Java files (JADX)
tools/phase00/phase00_report.py      this analysis (read-only over the snapshot)
docs/phase-00/**             generated report + acceptance flow (PHASE 00 output)
```

Everything except `PLAN.md` and `tools/` is a decompilation artefact. PHASE 01
must keep that distinction visible: `resources/`, `sources/` and `bin/` stay as
the recoverable baseline, while the Gradle module gets its **own** source sets
that are populated from them (copy or symlink-free mapping), so a later
regeneration of the baseline cannot silently change the build.

---

## 3. Dependency inventory (what has to be satisfied)

The snapshot vendors the entire runtime, including third-party libraries, so
PHASE 01 has to declare dependencies that *match the vendored copies* or keep
the vendored copies. Import census (full table in the generated report):

| area | present in `sources/` | notes |
| --- | --- | --- |
| `android.support.*` v4/v7, `android.arch.*` | ~440 files | pre-AndroidX support library 28.x and Architecture Components/Room. Cannot be mixed with AndroidX without Jetifier or a migration. |
| `androidx.*` (work, mediarouter, viewpager2, browser, palette, …) | ~253 files | the app really is half-migrated: both namespaces coexist in one DEX. |
| `com.google.android.material` | 140 files | Material Components 1.x. |
| `com.google.android.gms.*` | 2,210 files | a shrunk in-app copy of Play services client stubs (ads, auth, cast, gcm, iid, wearable, awareness, plus, maps…). It expects the real Play services APK on device. |
| `com.google.android.libraries.*` (bind, primes, phenotype, flowlayoutmanager) | 238 files | internal Google libraries. |
| `com.google.protobuf` | 103 files | protobuf-javalite + generated proto classes for `com.google.wireless.android.skyjam.*`, `com.google.internal.play.music.*`, `logs.proto.*`. |
| `com.squareup.okhttp`, `com.android.volley` | 74 + 36 files | OkHttp 2.x style and Volley. |
| `com.fasterxml.jackson` + `org.codehaus.jackson` | 52 + 65 files | two Jackson generations vendored side by side. |
| `com.google.common` | 168 files | a trimmed Guava. |
| `com.google.ads.*`, `com.google.ads.interactivemedia` | 154 + 134 files | IMA + AdMob SDK. |
| `junit` / `org.junit` | 15 + 32 files | a **test** library inside the production DEX; must not leak into `app/src/main`. |
| `org.apache.http` | **absent** (43 files import it) | the APK relies on the platform `org.apache.http.legacy` library (`<uses-library>`); that library exists only up to API 28 and is missing on modern devices. |

Framework-level things the build must provide itself:

* `R` and `R.styleable` — `sources/com/google/android/music/R.java` is the
  *decompiled* R with fixed ids. AGP must generate its own; the checked-in copy
  and the 20 vendored `android.support.*/R.java`, `com.google.android.gms/R.java`
  files must be kept out of the compile path or conflict.
* `BuildConfig` — not present at all (no `BuildConfig.java` anywhere); the app
  reads `Build.VERSION.*` and its own constants, so AGP generation is enough.
* `resources.arsc` data — only `resources/res/**` text plus `values/public.xml`
  (7,203 explicit ids) exist. AAPT2 will regenerate the table; `public.xml` is
  what keeps the ids stable and is the anchor for the checked-in R.
* Assets, native code: **no `lib/` directory, no JNI**, so there is nothing to
  rebuild for ABIs. Assets are `MusicClients.xml`, `config.xml` and DIAL CA
  certificates.

---

## 4. Compile-risk list (summary)

The generated report emits `R-01 … R-19` with severity and evidence; the
narrative classification is:

1. **330 `Method not decompiled` stubs** (`UnsupportedOperationException` at
   runtime), 89 of them in application code, and a subset on the startup,
   library, store and playback paths (e.g. `BrowserUtil.addAutoPlaylistItems`,
   `BasePlayQueue.playNext`, `AutoPlaylistCursorFactory.createRow`,
   `MediaSessionCallback.playSongListOrMixDescriptor`,
   `MusicPlaybackService.AnonymousClass11.onReceive`). 68 files carry the 89
   app-code stubs; `store/` alone owns 30 of them. These decide whether the
   app can start and play local audio at all, so they are triaged in
   `PLAYBACK_ACCEPTANCE_FLOW.md`.
   *Note:* 890 further `throw new UnsupportedOperationException()` bodies are
   generic (no "Method not decompiled" message); most are legitimate
   `Iterator.remove`/collection stubs in vendored libraries and are counted
   separately as `R-18`.
2. **JADX `??` unknown types** (19 occurrences in 11 files) and one
   **interface with a static initialiser** (`AutoSizeableTextView`) — constructs
   javac rejects. The parse pass classifies "parses after neutralising JADX
   constructs" separately from "parses as-is" so the report is never optimistic
   about compilability. 15 files need a real repair (6 still fail after
   neutralisation; 9 only fail because of `??`/`throw null`).
3. **`JADX ERROR` blocks in 4 files** (Jackson ×2, `ConfigSyncHelper`,
   `DownloadQueueContentProviderHelper`) where whole methods are missing.
4. **Missing `org.apache.http`** (271 import statements, 43 files) and the
   API-28-and-below `uses-library org.apache.http.legacy`.
5. **Play services stubs**: 2,210 vendored `com.google.android.gms.*` files
   (4,074 import statements) that only work if the real Play services APK is
   installed. A self-contained build cannot assume that, so sign-in/GCM/cast/ads
   paths must be isolated from startup.
6. **Resource integrity** (all verified, not assumed): every `@type/name` and
   `?attr` reference resolves (0 unresolved); 0 duplicate definitions inside
   `values/`; 0 dangling `@id/` references; and `public.xml` matches the
   original APK resource table id-for-id (7,203 entries, 0 id mismatches) — the
   only difference is 6 aapt-generated AVD sub-drawables the decompiler renamed
   from `$avd_…__n` to `res_0x…_avd_…__n`, with their files renamed to match. Two real defects remain:
   `layout/nowplaying_art_page` is declared in `public.xml` with no file, and
   646 names exist only in a qualified configuration (597 drawables, 22 styles,
   20 dimens, 4 mipmaps, 1 animator, 1 colour, 1 layout). `public.xml` gives them
   an entry but no default value, so a device matching none of the qualifiers
   resolves them to nothing — PHASE 01 must confirm the link and add defaults
   where the UI needs them.
7. **Manifest text vs. original binary manifest**: 244 `android:name` values in
   both, but 11 differ — the decompiled text uses `Outer.Inner`, the original
   APK uses `Outer$Inner`. 2 declared components
   (`com.google.android.music.playback.MusicPlaybackService`,
   `...gcm.DeviceGroupNotificationIntentService`) exist in neither the sources
   **nor the original DEX**, i.e. the shipped manifest over-declares them; they
   must be deliberately kept/disabled/dropped, not silently deleted.
8. **`exported` defaults**: 15 activities rely on the implicit default and need
   an explicit `android:exported` the moment `targetSdk` is raised to 31+.

## 5. Planned build path (PHASE 01+), decided here

1. **Toolchain**: JDK 11 (AGP 7.4/8.x require it; JDK 8 cannot run modern AGP),
   AGP 8.1.x, Gradle 8.2.x, `compileSdk 29` initially as the manifest declares,
   `minSdk 16` and `targetSdk 28` initially. Every later bump must be justified
   by an evidenced constraint and recorded in the README.
2. **Module layout**: single `app` module. `sources/` and `resources/` are
   *inputs*: `app/src/main/java` gets the recovered application code, split so
   that vendored libraries can be replaced incrementally (support-lib tree,
   GMS tree, GMS-adjacent Google libraries, pure third-party), and
   `app/src/main/res` gets the resource tree with its qualifiers preserved.
   The 20 checked-in `R.java` files and the two `BuildConfig` gaps are
   excluded from compilation.
3. **Dependency policy**: prefer real Maven artefacts where the vendored copy
   has an exact, licensed counterpart (protobuf-javalite, OkHttp 2.x, Jackson,
   Guava slice, AndroidX/Support, Material, arch/Room); keep vendored source
   only where no published artefact exists (the `com.google.internal.play.*`
   protos and the GMS stub slice), with provenance recorded. Never depend on
   machine-local SDK paths or Google credentials.
4. **First build target**: `:app:assembleDebug` from a clean checkout via a
   checked-in wrapper, with a GitHub Actions workflow that uses the same
   command. This is the PHASE 01 exit criterion; no runtime repair before it.
5. **Then** PHASE 02 triages the risk list above in dependency order:
   manifest/resource link errors first, then Java compile errors by root cause,
   then the startup path (`PhoneMusicApplication` → `HomeActivity`), then the
   local-playback path from the acceptance-flow document.

---

## 6. Security / hygiene observations

* `resources/com/google/api/client/googleapis/google.jks` is a 71,764-byte
  BKS keystore with 70 entries that shipped inside the APK. It is **not**
  referenced anywhere in `sources/` (0 hits for `google.jks`). It must never be
  treated as a credential or committed as signing material for this project;
  it is recorded here as embedded vendor material and will be excluded from the
  app's final assets unless a recovered code path genuinely reads it.
* `resources/META-INF/CERT.*` (the original APK signature) and the
  `resources/classes*.dex` copies are APK forensics, not build inputs. They stay
  out of the `app` module (`src/main`), together with the DIAL CA certificates
  decision for PHASE 02.
* `build-data.properties` leaks Google-internal build paths and a
  `com.google.android.backup.api_key` sits in the manifest meta-data. Neither is
  used by the local-playback scope; the backup key must not be presented as
  credentials to reuse.
* No keystore, credential or generated build output is added to the repo by
  PHASE 00; only analysis tooling and generated Markdown/JSON.
