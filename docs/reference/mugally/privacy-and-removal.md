# Privacy, Tracking, and Removal Decisions

The inspected manifest and reports show multiple third-party integrations. The intent is to keep useful user-facing product concepts while excluding ad/monetization/tracking behavior from the initial NIRZOR app.

## Exclude from the initial application

- Google Mobile Ads activities/services and ad-watch flow.
- Advertising ID, AdServices attribution/topics permissions, and install-referrer integration.
- Analytics/measurement components that are not required for a user-requested core feature.
- Billing, pro-feature gates, and any feature whose access depends on watching an ad or purchasing.
- License-check/anti-tamper components from the APK; do not import or bypass them.
- Unneeded Firebase messaging or other background integrations.

## Reassess rather than silently inherit

- Firebase, Google sign-in, and cloud endpoints: decide independently whether the feature is needed, which data leaves the device, and how consent, account deletion, and retention work.
- AI processing: provider and endpoint are not verified by the static feature inventory. Do not assume AI payloads stay on-device or that a URL/model string proves where text goes.
- Accessibility capture: determine event types, package scope, retention, and user-facing controls before implementation.
- Overlay/bubble behavior: require explicit enablement and persistent disclosure while active.
- Cleartext traffic: the APK manifest enables `usesCleartextTraffic`; identify actual callers before designing any network path. New NIRZOR network requests should use TLS.
- Category protection: the recovered schema includes a password-like field, but static extraction does not establish secure password handling.

## Privacy acceptance gates for any future implementation

1. No clipboard or screen text is collected in the background without an explicit supported user action.
2. AI/share/network flows disclose what text is sent and require user intent.
3. Temporary text has a documented expiry/clear policy.
4. Analytics, ad identifiers, ad SDKs, install referrer, and monetization SDKs are absent unless separately approved.
5. Accessibility and overlay capabilities are independently optional, revocable, and tested on supported Android versions.
6. Build/dependency inventory and manifest are checked for transitive tracking components before release.
