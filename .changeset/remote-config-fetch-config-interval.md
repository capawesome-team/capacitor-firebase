---
'@capacitor-firebase/remote-config': major
---

fix!: `fetchConfig` on Android and iOS now uses the minimum fetch interval of `setSettings` if the call does not set one (see `BREAKING.md`)
