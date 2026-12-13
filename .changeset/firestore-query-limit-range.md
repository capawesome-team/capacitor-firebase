---
'@capacitor-firebase/firestore': major
---

fix!: a query `limit` above `2147483647` is now treated as `2147483647` on Android and Web (see `BREAKING.md`)
