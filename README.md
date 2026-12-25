# NIRZOR Clipboard Intelligent Studio

**Canonical integration repository** for the NIRZOR Android clipboard/vault application.

> **Repository status:** The Android application integration is in progress. Do not treat this repository as production-ready until its integration PR and checks pass.

## Source inventory and planned disposition

| Source repository | Plan |
| --- | --- |
| [Clipboard-App-from-PHASE_04](https://github.com/engrnirzorme02/Clipboard-App-from-PHASE_04) | Primary Clipboard/Vault source candidate. Local-first source is being integrated and secured. |
| [Nirzor-Clipboard-Intelligent-Studio--v1](https://github.com/engrnirzorme02/Nirzor-Clipboard-Intelligent-Studio--v1) | Selectively evaluate AI, vault, and authentication implementations. |
| [Nirzor-Clipboard-Intelligent-Studio--v2](https://github.com/engrnirzorme02/Nirzor-Clipboard-Intelligent-Studio--v2) | Distinct floating voice-bubble implementation; evaluate as an isolated integration. |
| [Clipboard-from-com.anas_mugally.clipboard-APK-](https://github.com/engrnirzorme02/Clipboard-from-com.anas_mugally.clipboard-APK-) | Research/reference only. Its clean-room handoff is in [`docs/reference/mugally/`](docs/reference/mugally/). |

## Execution gates

- [ ] Patch and verify backup/import integrity
- [ ] Replace legacy encryption key material with Android Keystore-backed keys and backward-compatible recovery
- [ ] Reconcile and test feature routes
- [ ] Integrate the local-first source and remove cloud/tracker dependencies
- [ ] Integrate an opt-in floating bubble and voice action
- [ ] Build `assembleDebug` and run unit tests
- [ ] Verify capture, search, notes, export/import, and restore behavior on Android
- [ ] Review and merge the integration PR

## Security constraints

- Cloud sync is opt-in and disabled by default.
- Clipboard text must not leave the device without an explicit user action.
- The initial build excludes ads, analytics, advertising identifiers, billing, install-referrer, and unneeded Firebase components.
- No signing keys, API secrets, local caches, generated APKs, or temporary files belong in source.
- Android clipboard restrictions must be tested on current devices.

## Mugally reference handoff

The Mugally clean-room feature reference is under [`docs/reference/mugally/`](docs/reference/mugally/). It preserves notes, AI, bubble, Quick Settings, and privacy findings without copying the APK or decompiled implementation.
