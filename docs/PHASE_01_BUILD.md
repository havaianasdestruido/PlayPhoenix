# Phase 01 — Gradle project and resource port

## Project/toolchain

- Single Android application module: `:app`; `settings.gradle` and root `build.gradle` pin AGP 7.4.2.
- Checked-in Gradle 7.5.1 wrapper; CI and local builds use JDK 17. AGP was moved from 8.2.2 to 8.6.1 and then to 7.4.2 while isolating an AAPT2 XML-parser crash during resource merging; 7.4.2 is the API-29-era compatible fallback called out in the Phase 00 build-path analysis.
- `compileSdk 29`, `minSdk 16`, `targetSdk 28`, package/application ID `com.google.android.music`, Java 8 source/target, core-library desugaring, multidex, vector drawable support, and optional `org.apache.http.legacy` are configured in `app/build.gradle`.
- Android build-tools 34.0.0 are used with the API-29 compile platform. These tool versions are intentionally independent (AAPT2/build tools are not the app's compile API).
- Build products, local SDK paths, and credentials remain ignored. No APK or signing key is generated into the source tree.

## Source/resource mapping and migration notes

The decoded source tree remains in place: Gradle maps `sources/`, `resources/AndroidManifest.xml`, `resources/res/`, and `resources/assets/` directly. No 11 MB resource copy or second 7,500-file Java tree is checked in. AGP generates the app `com.google.android.music.R`; the app's decompiled `R.java` is excluded. The 40 legacy vendor `R.java` files are temporarily retained because their vendor implementations are still compiled from `sources/`. Removing those safely requires the ABI-checked Maven/vendor migration planned with Phase 02; excluding them without replacements makes those source packages uncompilable. Signing metadata, embedded keystores, DEX payloads, and original build metadata are excluded from packaging.

The following Phase 00 risks have been addressed in the actual build inputs:

- `scripts/materialize_phase01_resources.py` produced declarations for all 296 public-only IDs and all three `nowplaying_art_page` layout configurations; the unmaterialized `values/public.xml` was removed.
- The app-owned `R.styleable` sets used by app Java are restored in `phase01_app_styleables.xml` using the attribute order from the app `R.java` arrays.
- The duplicate `<original-package>` declaration was removed from the decoded manifest.
- AAPT2 exposed an equivalent-qualifier collision between `values-ldrtl` and `values-ldrtl-v17`. The latter qualifier is redundant because layout-direction resources are API 17+, so its 14 duplicate style definitions were selected over their older copies, its one unique style was retained, and the duplicate file was removed. An empty resource marker keeps the source qualifier directory represented for the APK/ARSC coverage audit.
- `tests/test_phase01_resources.py` and the audit ratchet guard the symbol count, alias targets, styleable sets, manifest cleanup, and ldrtl qualifier consolidation.

The helper supports `--check` to verify that committed generated XML matches its evidence inputs. It intentionally does not rewrite any original APK, DEX, source, or resource payload.

## CI and commands

The `Android debug build` workflow sets up Temurin 17, Python 3.12, and Android SDK packages (API 29, build-tools 34.0.0, platform-tools), runs the non-strict Phase 00 audit, fixture and resource-materialization checks, unit tests, and `:app:assembleDebug`, then uploads `app-debug.apk`.

```sh
python3 scripts/phase00_audit.py
python3 scripts/materialize_phase01_resources.py --check
python3 -m unittest discover -s tests -v
./gradlew --version
./gradlew --no-daemon :app:assembleDebug
```

## Phase boundary and verification limits

The repository's 7,587 Java files are a JADX recovery, not a clean upstream source release. The existing baseline documents syntax errors, type-inference issues, hundreds of decompiler stubs, mixed support/AndroidX source families, and missing dependency ABI evidence. Those compilation/runtime repairs are explicitly Phase 02 work; this port does not hide them by excluding app code, disabling compilation, or generating a placeholder APK. As a result, the first real Java compile and APK assembly remain an acceptance gate and are not claimed as successful here.

The Arena build workspace for this change has no JDK, `javac`, Android SDK, `aapt2`, or installed Gradle. The checked-in wrapper uses the upstream Gradle 7.5.1 wrapper. CI successfully sets up its toolchain and passes the repository audit/resource tests, but AAPT2 resource merging fails under AGP 8.2.2, 8.6.1, and 7.4.2 with a Java XML parser `NullPointerException` across merged values resources. Excluding either the newly materialized IDs or styleable declarations in diagnostic runs did not change the failure, so the cause is not yet isolated to those generated files. The workflow uploads a build log and surfaces the failure summary. A successful resource link, Java compile, and APK assembly are still acceptance gates; this Phase 01 PR remains incomplete until the malformed/resource-compiler input is identified and fixed without broad source exclusions.
