---
'@capacitor-firebase/analytics': patch
'@capacitor-firebase/app': patch
'@capacitor-firebase/app-check': patch
'@capacitor-firebase/authentication': patch
'@capacitor-firebase/firestore': patch
'@capacitor-firebase/functions': patch
'@capacitor-firebase/messaging': patch
'@capacitor-firebase/performance': patch
'@capacitor-firebase/remote-config': patch
'@capacitor-firebase/storage': patch
---

fix: no longer load the `firebase` package when the CommonJS build is imported
