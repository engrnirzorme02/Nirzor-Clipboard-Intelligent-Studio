# Architecture and Data Concepts

## Observed component map

```text
Notes / search / settings UI
  ├── saved notes and categories
  ├── temporary text
  ├── AI text action
  └── bubble and accessibility settings

Quick Settings tiles / explicit text intents
  ├── add or browse notes
  ├── browse temporary text
  ├── launch AI processing
  └── request screen or scrolling extraction

User-enabled accessibility service
  └── scanner receiver -> extracted-text presentation

Floating bubble service
  └── show/hide receiver -> quick actions or app entry
```

This map is a conceptual summary, not a proposed copy of the original class layout. The future NIRZOR app should route these actions through its own domain/repository layer and explicit state, rather than reproducing opaque broadcasts or obfuscated class boundaries.

## Persistence concepts reconstructed from Room

The reference analysis reports an `app_database` with three tables:

- Saved text: numeric identity, timestamp, optional title, required content, optional category, ordering/pin value, and an upload/sync marker.
- Category: identifier/display name, ordering, lock state, biometric-related flag, and a password-like field.
- Temporary text: numeric identity, timestamp, and text.

The saved-text table points to category by category name; temporary text is separate. This is a reconstructed schema inferred from generated Room code and is not a migration contract.

### NIRZOR design constraints

- Define a new schema from selected product requirements; do not adopt the original schema fingerprint blindly.
- Do not store plaintext category passwords or infer that `isUploaded` is appropriate. Cloud sync must be a separate, opt-in, reviewed feature.
- Include retention and deletion behavior for temporary items and sensitive clipboard content.
- Add migrations and backup/restore tests before importing existing NIRZOR data.

## Service and action boundaries

The reference has an accessibility service, floating-bubble service, broadcast receivers, and six Quick Settings tiles. Use these only as behavioral concepts. For a new implementation:

- Keep tile entry points narrow, user-triggered, and independently testable.
- Treat accessibility as a sensitive opt-in capability, not a general clipboard permission.
- Require overlay permission only when a user enables the floating action; handle revocation and service teardown.
- Avoid boot-time auto-start by default.
- Make AI network requests explicit, scoped to the selected text, and observable to the user.

No third-party implementation code, exact runtime source, or reconstructed build project is included here.
