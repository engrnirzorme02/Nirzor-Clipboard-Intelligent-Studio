# Feature Inventory and Product Candidates

Evidence comes from a static review of the APK manifest, core namespace, resources, and the archive's analysis reports. “Observed” means declared or represented in extracted files; it does not guarantee that the feature works at runtime.

| Capability | Static evidence | Planning disposition |
| --- | --- | --- |
| Notes and saved text | Launcher is a notes browser; add/edit, category, search, full-text, and temporary-note activities are present | Keep as candidates; implement against the audited NIRZOR local data layer |
| Temporary text | Dedicated temporary-note screen and Quick Settings tile | Preserve as an optional ephemeral-text workflow; decide retention and clear-on-exit behavior explicitly |
| AI text processing | AI activity and AI Quick Settings tile are declared; request/response models and utilities exist | Preserve as a desired capability, but use an owned/provider-neutral client, explicit user action, payload preview/consent, and documented retention |
| Floating bubble | `PrimaryBubbleService`, show/hide receiver, customization screen, and overlay permission are present | Preserve the floating quick-action concept; make it user-enabled, revocable, visible, and easy to stop |
| Screen text extraction | Accessibility service, scanner receiver, text-extraction activity, and scroll scanner are present | Optional, high-sensitivity feature; narrow capture scope, require clear user initiation, and do not retain/send text implicitly |
| Quick Settings shortcuts | Six app tiles are declared: add note, browse saved text, temporary text, AI processing, screen scan, and scroll scan | Strong candidate for fast access; each tile should expose a single, predictable action and work without an ad gate |
| Text sharing / selection | Manifest has text `SEND` and `PROCESS_TEXT` handling | Candidate integration; accept only the selected/shared text and show the destination action |
| Category lock / biometric | Reconstructed category schema includes lock and biometric-related fields | Do not copy the schema or password design as-is; audit authentication/storage and use Android-supported secure primitives |
| Firebase, sign-in, pro, billing, ads | Firebase service/auth components, Google sign-in, pro/ad activities, billing, and advertising SDK declarations are present | Exclude monetization and tracking from the initial product; authentication/cloud sync require a separate purpose and privacy review |
| Home-screen App Widget | No `AppWidgetProvider`, `APPWIDGET` receiver, or widget provider metadata was found in the manifest/resource inventory | **Not evidenced in this APK.** If desired, design a new NIRZOR-owned widget separately |
| Picture-in-Picture | Extraction activity explicitly sets `supportsPictureInPicture=false`; no enabled PiP activity was found | **Not a demonstrated feature.** Treat PiP as a new product requirement and assess Android UX/policy/permission needs |

## Desired fast-access experience

The attractive UX to retain is a combination of:

1. A compact floating launcher with configurable placement and a clear off switch.
2. Direct Quick Settings tiles for frequently used actions.
3. AI and screen-extraction actions that start only after an intentional tap.
4. Optional future home-screen widget and PiP mode, clearly labelled as new work rather than imported behavior.

Avoid turning the bubble into a hidden clipboard observer. A visible tap should initiate a single action, show the scope of data used, and provide a result that the user chooses to save or copy.
