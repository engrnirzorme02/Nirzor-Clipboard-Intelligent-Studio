# NIRZOR Clipboard Intelligent Studio

**Canonical integration repository** for the NIRZOR Android clipboard/vault application.

> **Repository status (2026-11-01):** This repository has been initialized for source consolidation. The Android application source has **not** yet been imported. Do not treat this repository as buildable or production-ready until an integration PR and its checks pass.

## Source inventory and planned disposition

| Source repository | Plan |
| --- | --- |
| [Clipboard-App-from-PHASE_04](https://github.com/engrnirzorme02/Clipboard-App-from-PHASE_04) | Primary Clipboard/Vault source candidate. Validate build and resolve security issues before import. |
| [Nirzor-Clipboard-Intelligent-Studio--v1](https://github.com/engrnirzorme02/Nirzor-Clipboard-Intelligent-Studio--v1) | Selectively evaluate AI, Vault and authentication implementations; avoid wholesale replacement. |
| [Nirzor-Clipboard-Intelligent-Studio--v2](https://github.com/engrnirzorme02/Nirzor-Clipboard-Intelligent-Studio--v2) | Distinct Voice Bubble app; evaluate as optional, isolated integration. Exclude committed caches and build artifacts. |
| [Clipboard-from-com.anas_mugally.clipboard-APK-](https://github.com/engrnirzorme02/Clipboard-from-com.anas_mugally.clipboard-APK-) | Research/reference only; no blind import of decompiled APK or third-party assets. |

## Execution gates

- [x] Branch/PR audit across repositories
- [x] Recoverable backup and restore verification (previous checkpoint)
- [x] Source inventory and initial static security audit
- [ ] Patch/verify JSON backup checksum on source project: [draft PR #2](https://github.com/engrnirzorme02/Clipboard-App-from-PHASE_04/pull/2)
- [ ] Migrate encrypted backup key scheme **with backward-compatible restore**; do not simply replace the hardcoded key
- [ ] Reconcile feature routes (notably Clipboard screen), dependencies and Android APIs
- [ ] Create integration branch and import selected source into this repository
- [ ] Build `assembleDebug` and run unit tests
- [ ] Verify capture, search, notes, export/import, backup recovery and privacy behavior on Android
- [ ] Review, merge integration PR; only later consider archiving old source repos

## Security constraints

- Keep cloud sync opt-in and document where clipboard content is sent.
- Verify backup checksums before importing any data.
- Maintain backward-compatible restoration of previously encrypted backups during key rotation.
- Do not commit signing keys, API secrets, local caches, generated APKs or temporary files to the canonical source.
- On recent Android versions, background clipboard access is OS-restricted; test foreground-service and user-initiated capture behavior on device.

## Build status

**Not yet buildable here;** initial repository contains documentation only. The candidate source project's Gradle/Android toolchain has not been successfully tested in this consolidation run.
