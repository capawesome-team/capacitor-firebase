---
'@capacitor-firebase/authentication': major
---

fix!: `confirmVerificationCode` on Android and iOS now follows the `skipNativeAuth` configuration option for a verification that was started before an app restart (see `BREAKING.md`)
