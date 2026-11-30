---
'@capacitor-firebase/authentication': patch
---

fix(web): `confirmVerificationCode` now signs in with a `verificationId` from before a page reload, as on Android and iOS
