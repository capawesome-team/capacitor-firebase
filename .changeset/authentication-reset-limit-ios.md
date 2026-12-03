---
'@capacitor-firebase/authentication': major
---

fix(ios)!: `sendPasswordResetEmail` now rejects with `auth/too-many-requests` when the limit for password reset emails is reached (see `BREAKING.md`)
