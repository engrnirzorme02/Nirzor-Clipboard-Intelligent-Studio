# Mugally APK: Clean-Room Reference Handoff

This folder preserves the useful technical findings from the Mugally APK archive for later product planning. It is a static-analysis reference, **not an Android source project or a verified specification of runtime behavior**.

## Preserved findings

- [`feature-inventory.md`](feature-inventory.md): feature evidence, wanted UX, scope decisions, and absent/unverified features.
- [`architecture-and-data.md`](architecture-and-data.md): component boundaries, reconstructed local data concepts, and integration seams.
- [`privacy-and-removal.md`](privacy-and-removal.md): third-party integrations and behaviors to exclude or reassess.
- [`evidence-and-limitations.md`](evidence-and-limitations.md): artifact identity, repository provenance, confidence, and decompilation limits.

## Migration boundary

No APK, decompiled source, vendor library, resource, icon, or other third-party implementation asset was copied into this repository. The notes here are a fresh, factual summary for a future clean-room implementation. Buildable application code will come from the NIRZOR-owned source projects after their separate audit and feature-selection pass.

The reference archive reports package `com.anas_mugally.clipboard`, 14,306 JADX Java files (59 in its core namespace), 1,151 decoded resource files, two DEX files, and 47 JADX errors. Those quantities describe the supplied archive, not the scope of code needed in NIRZOR.

## Recommended next use

Review these findings alongside `Clipboard-App-from-PHASE_04`, `Nirzor-Clipboard-Intelligent-Studio--v1`, and `--v2`. Reuse only independently authored NIRZOR code after reviewing its build, privacy, licensing, and behavior. Implement desired Mugally-inspired interactions from this spec, not by restoring the APK's decompiled files.
