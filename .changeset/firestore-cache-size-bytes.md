---
'@capacitor-firebase/firestore': major
---

fix!: `enablePersistence` now applies a `cacheSizeBytes` value under 2 GiB on Android and rejects a value under 1 MB (see `BREAKING.md`)
