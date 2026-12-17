# @capacitor-firebase/functions

## 9.1.0

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`5c47a5e82db0e567882a42a7e114b5901d00ec0f`](https://github.com/capawesome-team/capacitor-firebase/commit/5c47a5e82db0e567882a42a7e114b5901d00ec0f) ([#1092](https://github.com/capawesome-team/capacitor-firebase/pull/1092)): fix(android)!: a `null` in the result of a function is no longer missing (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Patch Changes

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

## 8.7.0

### Patch Changes

- [`a436b9fe189b50cbc11582f20ad4a9e78e9b8c5d`](https://github.com/capawesome-team/capacitor-firebase/commit/a436b9fe189b50cbc11582f20ad4a9e78e9b8c5d) ([#1091](https://github.com/capawesome-team/capacitor-firebase/pull/1091)): fix: errors of a function call now have the Firebase error code such as `functions/not-found` on Android and iOS

- [`a436b9fe189b50cbc11582f20ad4a9e78e9b8c5d`](https://github.com/capawesome-team/capacitor-firebase/commit/a436b9fe189b50cbc11582f20ad4a9e78e9b8c5d) ([#1091](https://github.com/capawesome-team/capacitor-firebase/pull/1091)): fix(ios): reject instead of crashing for an invalid `url` in `callByUrl`

## 8.6.0

## 8.5.2

### Patch Changes

- [`6f90cd36cd27d793d4e74f17416e0cc82200a9d8`](https://github.com/capawesome-team/capacitor-firebase/commit/6f90cd36cd27d793d4e74f17416e0cc82200a9d8) ([#1031](https://github.com/capawesome-team/capacitor-firebase/pull/1031)): fix(ios): no longer crash at launch when `GoogleService-Info.plist` is missing

## 8.5.1

### Patch Changes

- [`bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1`](https://github.com/capawesome-team/capacitor-firebase/commit/bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1) ([#1023](https://github.com/capawesome-team/capacitor-firebase/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.5.0

## 8.4.0

### Patch Changes

- [`3e70b6569ffa36c00b3b75cb1490e3efbab35f23`](https://github.com/capawesome-team/capacitor-firebase/commit/3e70b6569ffa36c00b3b75cb1490e3efbab35f23) ([#1006](https://github.com/capawesome-team/capacitor-firebase/pull/1006)): fix: update CocoaPods dependency constraints in the podspec files to allow minor updates

## 8.3.0

## 8.2.0

## 8.1.0

### Minor Changes

- [`aa7da7ebc95fd3e5fedda0c0f2979e5c894980e6`](https://github.com/capawesome-team/capacitor-firebase/commit/aa7da7ebc95fd3e5fedda0c0f2979e5c894980e6): feat: add `timeout` option

### Patch Changes

- [`66db16820abf1c377680c5c30b8db9339bd0b38c`](https://github.com/capawesome-team/capacitor-firebase/commit/66db16820abf1c377680c5c30b8db9339bd0b38c) ([#946](https://github.com/capawesome-team/capacitor-firebase/pull/946)): fix(android): support `regionOrCustomDomain` option

- [`4da8bb58d5144995ad451487f79a1e887b3b8a7f`](https://github.com/capawesome-team/capacitor-firebase/commit/4da8bb58d5144995ad451487f79a1e887b3b8a7f) ([#952](https://github.com/capawesome-team/capacitor-firebase/pull/952)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.1

## 8.0.0

### Major Changes

- [`db830f625b9df40f59e901976335cc518a2e2c0c`](https://github.com/capawesome-team/capacitor-firebase/commit/db830f625b9df40f59e901976335cc518a2e2c0c) ([#934](https://github.com/capawesome-team/capacitor-firebase/pull/934)): feat!: update `firebase` dependency to `^12.6.0`

- [`f735dc9855918df69c005e1aac34f6e98f153699`](https://github.com/capawesome-team/capacitor-firebase/commit/f735dc9855918df69c005e1aac34f6e98f153699) ([#933](https://github.com/capawesome-team/capacitor-firebase/pull/933)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`2f71a20012b6f8f8caf07136301580bae8b5e660`](https://github.com/capawesome-team/capacitor-firebase/commit/2f71a20012b6f8f8caf07136301580bae8b5e660) ([#931](https://github.com/capawesome-team/capacitor-firebase/pull/931)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.5.0

## 7.4.0

## 7.3.1

### Patch Changes

- [`82ca9d7dc4767eab95378b766dba628302879048`](https://github.com/capawesome-team/capacitor-firebase/commit/82ca9d7dc4767eab95378b766dba628302879048) ([#910](https://github.com/capawesome-team/capacitor-firebase/pull/910)): fix: update CocoaPods dependency constraints to allow minor updates

## 7.3.0

## 7.2.0

## 7.1.0

## 7.0.0

### Major Changes

- [`604c69719fd84261115dd6fca9271f62bf1c1df9`](https://github.com/capawesome-team/capacitor-firebase/commit/604c69719fd84261115dd6fca9271f62bf1c1df9) ([#807](https://github.com/capawesome-team/capacitor-firebase/pull/807)): feat: update to Capacitor 7

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

### Patch Changes

- [`9bdd458004d069f856cc9f007c9bb46a45f59afa`](https://github.com/capawesome-team/capacitor-firebase/commit/9bdd458004d069f856cc9f007c9bb46a45f59afa) ([#781](https://github.com/capawesome-team/capacitor-firebase/pull/781)): fix(android): serialize arrays in arrays correctly

## 6.3.1

## 6.3.0

### Minor Changes

- [`258ea28`](https://github.com/capawesome-team/capacitor-firebase/commit/258ea28d64525777850e952f8437f6526d29c480) ([#766](https://github.com/capawesome-team/capacitor-firebase/pull/766)): feat(functions): add `regionOrCustomDomain` option to `UseEmulatorOptions`

* [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

## 6.2.0

### Patch Changes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

## 6.1.0

### Minor Changes

- [`8529291`](https://github.com/capawesome-team/capacitor-firebase/commit/8529291ef07de2f39afd4a4215162c0b7a72e9b1) ([#648](https://github.com/capawesome-team/capacitor-firebase/pull/648)): Initial release 🎉

* [`e89fc98`](https://github.com/capawesome-team/capacitor-firebase/commit/e89fc989f0d52f92414c191dbc4edc3ddacde5eb) ([#658](https://github.com/capawesome-team/capacitor-firebase/pull/658)): feat: add emulator support
