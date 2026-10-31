# Clipboard Consolidation — Source & Risk Audit (2026-11-01)

## Scope and state
- Canonical target: `engrnirzorme02/Nirzor-Clipboard-Intelligent-Studio` (documentation initialized; no Android code imported).
- Candidate source HEADS:
  - `Clipboard-App-from-PHASE_04/main`: `26e2ff8fe235cdf7c13919f411b5b1b816d06e67`
  - `Nirzor-Clipboard-Intelligent-Studio--v1/main`: `a298d440a301f7821fab35ac337a9103d61347d9`
  - `Nirzor-Clipboard-Intelligent-Studio--v2/main`: `df16f17b2205fccc8924f1d9e06a8dd2161675cf`
- Prior branch/PR audit: `Clipboard-App-from-PHASE_04` PR #1 merged 2026-09-16. No remaining ahead-only work in Jules branch at the time of previous check.
- Prior checkpoint reports a successful, recoverable source backup; this run did not re-run the restore.

## Functional source mapping (static code inspection)

| Area | Source and code evidence | Decision |
| --- | --- | --- |
| Capture, Vault, Notes, Search, Settings | `Clipboard-App-from-PHASE_04/app/src/main/java/com/example/MainActivity.kt` routes Compose screens | Primary candidate |
| Clipboard local monitor, Quick Settings tile | `service/ClipboardMonitorService.kt`, `ClipboardToggleTileService.kt` | Android version/device test required |
| Offline entities and database | `data/local/AppDatabase.kt`, DAOs, models | Preserve migration/data safety |
| JSON backup import/export | `data/repository/BackupRepository.kt` | Integrity fix drafted in source PR #2 |
| Encrypted backup | `service/DatabaseEncryptionWorker.kt` | **High risk** hardcoded passphrase; migration necessary |
| Firebase sync | `data/firebase/FirebaseAutoSaveManager.kt` | Confirm explicit opt-in, auth and data classification |
| ClipboardScreen Compose implementation | `ui/screens/ClipboardScreen.kt` | Present in source but not routed by MainActivity; decide integration vs dead-code cleanup |
| AI/Vault/Auth prototype | `--v1/app/src/main/java/com/example/{api,data,ui}` | Selectively compare and adopt |
| Floating voice typing | `--v2/app/src/main/java/com/example/service/FloatingBubbleService.kt` and speech/Room files | Separate optional app/module; do not merge wholesale |

## Confirmed source-level risks

1. **Backup checksum not validated** before JSON import preview. Source [PR #2](https://github.com/engrnirzorme02/Clipboard-App-from-PHASE_04/pull/2) adds a check; not merged or runtime-tested.
2. **Fixed encryption key material in version-controlled source** (`DatabaseEncryptionWorker.kt`). Replacing key immediately would strand existing backups. Design keystore-based new-format encryption with explicit backward-compatible recovery and test vectors.
3. **Unused Clipboard screen route**: `ClipboardScreen.kt` exists but `MainActivity` routes CAPTURE, VAULT, NOTES, SEARCH, SETTINGS, AI_CHAT only. Review before considering UI complete.
4. **Android clipboard background-read restrictions**: `ClipboardMonitorService` accesses ClipboardManager from foreground service. Validate supported behavior on Android 10+ / 12+ / 15; cannot assume universal continuous capture.
5. **Source pollution in voice app**: `--v2` commits node compile cache, temp state and native SQLite artifact; exclude these from the canonical tree.
6. **Build not validated in this run**: Android SDK/Gradle toolchain unavailable here; no verified successful `assembleDebug` or device regression. Candidate source does contain Gradle wrapper and Kotlin/Compose sources.

## Implementation order and acceptance

1. Keep PR #2 draft until actual import positive/negative tests and `testDebugUnitTest` pass.
2. Add versioned encrypted backup format with user/device-bound key storage and backward-compatible *read-only* migration for existing encrypted backups.
3. Create clean integration branch in canonical repo based on source #5, excluding generated binaries, secrets and unrelated code.
4. Verify Gradle tooling and dependencies; build app on CI or compatible Android workstation.
5. Verify real devices: Android clipboard permissions/behavior, data isolation, capture/share, search, notes, JSON import/export and restore.
6. Only after acceptance, merge integration PR into canonical main; archive the older repos in a separate explicit decision.

## Status labels
- **Verified:** GitHub repository metadata, branch/PR collections, source file paths, code-level implementation findings and newly created draft PR.
- **Not yet verified:** successful build, instrumented tests, APK installation, device clipboard behavior, cloud sync security, encrypted-backup restoration.
