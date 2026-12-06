---
'@capacitor-firebase/authentication': patch
---

fix(android): return `accessToken` and `serverAuthCode` from `signInWithGoogle` and `linkWithGoogle` if the requested scopes were granted before
