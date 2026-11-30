---
'@capacitor-firebase/authentication': patch
---

fix(android): two overlapping `signInWithApple` or `linkWithApple` calls no longer return the `nonce` of the second call
