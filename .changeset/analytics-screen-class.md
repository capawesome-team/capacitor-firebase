---
'@capacitor-firebase/analytics': patch
---

fix(ios): send the class of the view controller that shows the web view as the screen class in `setCurrentScreen(...)` if `screenClassOverride` is not set
