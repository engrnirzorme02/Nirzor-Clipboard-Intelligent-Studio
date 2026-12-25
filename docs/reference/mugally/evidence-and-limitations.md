# Evidence and Limitations

## Artifact reference

- Repository: `engrnirzorme02/Clipboard-from-com.anas_mugally.clipboard-APK-`
- Package: `com.anas_mugally.clipboard`
- APK filename reported by the archive: `Clipboard-com.anas_mugally.clipboard-200.5.0-250.apk`
- SHA-256 reported by `APK/SHA256SUMS.txt`: `1fc59b0d40f49f0f1abad1d6700a8e68b5ad42b2a7d5ea457458bd9bcaa55a18`
- The APK and extracted implementation are intentionally not copied here.

## What static evidence supports

- The launcher is a notes browser.
- The manifest declares notes/search/settings-related activities, an accessibility service, bubble service, text-processing activity, and six Quick Settings tiles.
- Three Room tables are reconstructed in the reference analysis: saved text, categories, and temporary text.
- The manifest includes ad, billing, Firebase/Google, and advertising-related components/permissions.
- No home-screen App Widget provider was found in the inspected manifest/resource inventory.
- The extraction activity explicitly disables PiP.

## What remains unknown

- Whether each declared feature runs correctly on any specific Android release.
- Exact database semantics where the reconstruction labels are inferred.
- Whether the AI feature transmits clipboard text, what endpoint receives it, and its retention policy.
- The full accessibility event/package scope and the actual clipboard capture lifecycle.
- Which Firebase/Google components are essential versus generated/transitive.
- Release/build readiness; the repository is a decompilation/analysis package, not a Gradle project.

## Decompilation limitations

The source inventory reports 14,306 JADX Java files, with 59 in the core app namespace, and 47 JADX errors. Many names are synthetic or obfuscated. Decompiled Java should not be treated as original Kotlin/Java source, complete control flow, or a buildable implementation. Claims above are limited to corroborated manifest, inventory, and analysis-report evidence.

## Reference cleanup warning

The archive's `TOOLS/verify-project.sh` appears stale for its current tree: it expects `ORIGINAL/original.apk`, `ORIGINAL/SHA256SUMS.txt`, top-level `resources/`, and `sources/sources`, while the observed repository stores the APK under `APK/` and extracted data under `DECOMPILED/`. Do not rely on that script as proof of integrity without correcting its paths and validating it against the recorded APK hash.
