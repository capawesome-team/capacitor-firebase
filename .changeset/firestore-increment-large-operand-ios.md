---
'@capacitor-firebase/firestore': patch
---

fix(ios): `FieldValue.increment` now sends an operand outside the 64 bit integer range as a double instead of a wrong integer
