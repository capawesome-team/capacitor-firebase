# Changelog

## 9.1.0

## 9.0.0

### Major Changes

- [`fda0664d8fd698a3fcb1f572e8805a16e55648a4`](https://github.com/capawesome-team/capacitor-firebase/commit/fda0664d8fd698a3fcb1f572e8805a16e55648a4) ([#1163](https://github.com/capawesome-team/capacitor-firebase/pull/1163)): feat!: `setConsent` now takes one option for each consent type (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Patch Changes

- [`58abf7e11ba94d27e00e9960be35a8c87f25668d`](https://github.com/capawesome-team/capacitor-firebase/commit/58abf7e11ba94d27e00e9960be35a8c87f25668d) ([#1198](https://github.com/capawesome-team/capacitor-firebase/pull/1198)): fix(ios): send the class of the view controller that shows the web view as the screen class in `setCurrentScreen(...)` if `screenClassOverride` is not set

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

- [`13e663066bc6fcc582fc4372e95be10011f1efce`](https://github.com/capawesome-team/capacitor-firebase/commit/13e663066bc6fcc582fc4372e95be10011f1efce) ([#1177](https://github.com/capawesome-team/capacitor-firebase/pull/1177)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

## 8.7.0

### Patch Changes

- [`8414304db74237d57f27734bfc3ab1da9c45ab3e`](https://github.com/capawesome-team/capacitor-firebase/commit/8414304db74237d57f27734bfc3ab1da9c45ab3e) ([#1094](https://github.com/capawesome-team/capacitor-firebase/pull/1094)): fix(android): `setConsent` now rejects with `consentType must be provided.` or `consentStatus must be provided.` when `type` or `status` is missing

- [`8414304db74237d57f27734bfc3ab1da9c45ab3e`](https://github.com/capawesome-team/capacitor-firebase/commit/8414304db74237d57f27734bfc3ab1da9c45ab3e) ([#1094](https://github.com/capawesome-team/capacitor-firebase/pull/1094)): fix(android): `logEvent` no longer drops the parameters after a value that cannot be converted

- [`8414304db74237d57f27734bfc3ab1da9c45ab3e`](https://github.com/capawesome-team/capacitor-firebase/commit/8414304db74237d57f27734bfc3ab1da9c45ab3e) ([#1094](https://github.com/capawesome-team/capacitor-firebase/pull/1094)): fix(android): `setSessionTimeoutDuration` no longer ignores the `duration` option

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

### Minor Changes

- [`745e066cc1aeae0e177c057b762e203f99b22e66`](https://github.com/capawesome-team/capacitor-firebase/commit/745e066cc1aeae0e177c057b762e203f99b22e66) ([#967](https://github.com/capawesome-team/capacitor-firebase/pull/967)): feat(ios): add `logTransaction` method

- [`5467d1314553ce27a929a893c71bf80221cb6569`](https://github.com/capawesome-team/capacitor-firebase/commit/5467d1314553ce27a929a893c71bf80221cb6569): feat(ios): add SPM trait to disable IDFA collection

## 8.1.0

### Patch Changes

- [`4da8bb58d5144995ad451487f79a1e887b3b8a7f`](https://github.com/capawesome-team/capacitor-firebase/commit/4da8bb58d5144995ad451487f79a1e887b3b8a7f) ([#952](https://github.com/capawesome-team/capacitor-firebase/pull/952)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.1

## 8.0.0

### Major Changes

- [`db830f625b9df40f59e901976335cc518a2e2c0c`](https://github.com/capawesome-team/capacitor-firebase/commit/db830f625b9df40f59e901976335cc518a2e2c0c) ([#934](https://github.com/capawesome-team/capacitor-firebase/pull/934)): feat!: update `firebase` dependency to `^12.6.0`

- [`f735dc9855918df69c005e1aac34f6e98f153699`](https://github.com/capawesome-team/capacitor-firebase/commit/f735dc9855918df69c005e1aac34f6e98f153699) ([#933](https://github.com/capawesome-team/capacitor-firebase/pull/933)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`2f71a20012b6f8f8caf07136301580bae8b5e660`](https://github.com/capawesome-team/capacitor-firebase/commit/2f71a20012b6f8f8caf07136301580bae8b5e660) ([#931](https://github.com/capawesome-team/capacitor-firebase/pull/931)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.5.0

### Patch Changes

- [`e7ab015854b977715c04ff2c512be461654563fe`](https://github.com/capawesome-team/capacitor-firebase/commit/e7ab015854b977715c04ff2c512be461654563fe) ([#928](https://github.com/capawesome-team/capacitor-firebase/pull/928)): fix(ios): update spm dependency

## 7.4.0

## 7.3.1

### Patch Changes

- [`82ca9d7dc4767eab95378b766dba628302879048`](https://github.com/capawesome-team/capacitor-firebase/commit/82ca9d7dc4767eab95378b766dba628302879048) ([#910](https://github.com/capawesome-team/capacitor-firebase/pull/910)): fix: update CocoaPods dependency constraints to allow minor updates

## 7.3.0

## 7.2.0

### Minor Changes

- [`33743e2ab5c06ce81226a8bba90c64f84ff26d46`](https://github.com/capawesome-team/capacitor-firebase/commit/33743e2ab5c06ce81226a8bba90c64f84ff26d46) ([#852](https://github.com/capawesome-team/capacitor-firebase/pull/852)): feat(analytics): support `initiateOnDeviceConversionMeasurement` on iOS

## 7.1.0

## 7.0.0

### Major Changes

- [`604c69719fd84261115dd6fca9271f62bf1c1df9`](https://github.com/capawesome-team/capacitor-firebase/commit/604c69719fd84261115dd6fca9271f62bf1c1df9) ([#807](https://github.com/capawesome-team/capacitor-firebase/pull/807)): feat: update to Capacitor 7

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

## 6.3.1

## 6.3.0

### Minor Changes

- [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

### Patch Changes

- [`610a4a1`](https://github.com/capawesome-team/capacitor-firebase/commit/610a4a16fa884ca504e5f7fc53d1f91965b798be) ([#757](https://github.com/capawesome-team/capacitor-firebase/pull/757)): fix(web): `setUserId(...)` has set an empty string instead of `null`

## 6.2.0

### Patch Changes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

* [`3781386`](https://github.com/capawesome-team/capacitor-firebase/commit/3781386eee4d9bc1ef2cac475105946debea2799) ([#704](https://github.com/capawesome-team/capacitor-firebase/pull/704)): fix(web): set correct consent settings property name

## 6.1.0

### Patch Changes

- [`7a47b32`](https://github.com/capawesome-team/capacitor-firebase/commit/7a47b321b41ff467c143bb81c42eff4b636dadff) ([#635](https://github.com/capawesome-team/capacitor-firebase/pull/635)): fix: `setConsent(...)` method did not work

* [`f597638`](https://github.com/capawesome-team/capacitor-firebase/commit/f597638391c41d8990e1e3d5a7fd5a897fe12337) ([#642](https://github.com/capawesome-team/capacitor-firebase/pull/642)): chore(deps): update Firebase iOS SDK to 10.25

- [`79894af`](https://github.com/capawesome-team/capacitor-firebase/commit/79894afaf564b49a9c9a60adf7c70866502f0e90) ([#651](https://github.com/capawesome-team/capacitor-firebase/pull/651)): fix(ios): `setConsent(...)` method did not work

## 6.0.0

### Major Changes

- [`4480c16`](https://github.com/capawesome-team/capacitor-firebase/commit/4480c16c6bdbcac6e393bdecafd2d37b669fdda3) ([#586](https://github.com/capawesome-team/capacitor-firebase/pull/586)): chore(deps): update Android SDKs

* [`249ba0a`](https://github.com/capawesome-team/capacitor-firebase/commit/249ba0ab9f28a9cc372c018476a0d49b85b4bb76) ([#612](https://github.com/capawesome-team/capacitor-firebase/pull/612)): chore(deps): update Firebase iOS SDK to `10.24.0`

- [`6703b9d`](https://github.com/capawesome-team/capacitor-firebase/commit/6703b9d8e2e2ee7fb1260f0eac90f02963af0944) ([#594](https://github.com/capawesome-team/capacitor-firebase/pull/594)): chore(deps): update the `firebase` dependency to `10.9.0`

* [`8ad8035`](https://github.com/capawesome-team/capacitor-firebase/commit/8ad8035747761d45254fc75e79de34bfd9fc3421): feat: update to Capacitor 6

### Minor Changes

- [`df40a07`](https://github.com/capawesome-team/capacitor-firebase/commit/df40a077e994f9fc5f3b299a6d8b3707a72fdfe8) ([#596](https://github.com/capawesome-team/capacitor-firebase/pull/596)): feat: add `setConsent(...)` method

* [`4d21118`](https://github.com/capawesome-team/capacitor-firebase/commit/4d2111872d1b08e12d7a111d0516912f5f957238) ([#572](https://github.com/capawesome-team/capacitor-firebase/pull/572)): feat(android): support dynamic Firebase config

## 5.4.1

## 5.4.0

## 5.3.0

## 5.2.0

## 5.1.0

### Minor Changes

- [`98627e6`](https://github.com/capawesome-team/capacitor-firebase/commit/98627e60aeb669ce04641cf9bec3490e52ae27c0) ([#403](https://github.com/capawesome-team/capacitor-firebase/pull/403)): feat: support Firebase JS SDK 10

## 5.0.1

### Patch Changes

- [`88ff4de`](https://github.com/capawesome-team/capacitor-firebase/commit/88ff4de76350bc3cbe33d73005ddcec2144f80f6) ([#377](https://github.com/capawesome-team/capacitor-firebase/pull/377)): fix(ios): pod `FirebaseAnalyticsWithoutAdIdSupport` does not exist

## 5.0.0

### Major Changes

- [`fe89573`](https://github.com/capawesome-team/capacitor-firebase/commit/fe89573f7c02c12d9f82c8531b3a513e32a21602) ([#357](https://github.com/capawesome-team/capacitor-firebase/pull/357)): refactor(android)!: use `getMessage` instead of `getLocalizedMessage`

* [`9711b58`](https://github.com/capawesome-team/capacitor-firebase/commit/9711b58f077fec08c33c951e685ecf7346258cba) ([#355](https://github.com/capawesome-team/capacitor-firebase/pull/355)): feat!: update to Capacitor 5

- [`b98f476`](https://github.com/capawesome-team/capacitor-firebase/commit/b98f4764623f9edabf3ba9e7e03ae63880103241) ([#366](https://github.com/capawesome-team/capacitor-firebase/pull/366)): feat!: update native SDKs

### Patch Changes

- [`da09a78`](https://github.com/capawesome-team/capacitor-firebase/commit/da09a78115d0c1a868291b89df32c321cd3c82a5): fix(android): `logEvent(...)` throws an exception if no params are given

* [`ea4ad06`](https://github.com/capawesome-team/capacitor-firebase/commit/ea4ad06f8f28efc4763fcf119076b9bb10708c76) ([#344](https://github.com/capawesome-team/capacitor-firebase/pull/344)): fix: improve error logging

## 1.4.0

### Minor Changes

- [`823d116`](https://github.com/capawesome-team/capacitor-firebase/commit/823d1164904bf046a7318b6fd0c7b857127d637d) ([#322](https://github.com/capawesome-team/capacitor-firebase/pull/322)): feat: add method `getAppInstanceId`

### Patch Changes

- [`1b9de05`](https://github.com/capawesome-team/capacitor-firebase/commit/1b9de05acd70f88362a6979507676effc5fb5a0f) ([#335](https://github.com/capawesome-team/capacitor-firebase/pull/335)): fix(ios): allow screen name to be set without screen class and vice-versa

## 1.3.0

### Minor Changes

- [`5665835`](https://github.com/capawesome-team/capacitor-firebase/commit/566583561a10f803002639b7b477c6d00cf8dedf) ([#265](https://github.com/capawesome-team/capacitor-firebase/pull/265)): feat: update all native SDKs

## 1.2.0

## 1.1.0

## 1.0.0

### Major Changes

- [`83debcf`](https://github.com/capawesome-team/capacitor-firebase/commit/83debcf02500c6a9ecb363eb30b918ace7b416a5) ([#168](https://github.com/capawesome-team/capacitor-firebase/pull/168)): feat!: update to Capacitor 4 (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase#breaking-changes))

## 0.5.1

### Patch Changes

- [`c8543f6`](https://github.com/capawesome-team/capacitor-firebase/commit/c8543f6985983f9a96dc6d435429af20841c539b) ([#149](https://github.com/capawesome-team/capacitor-firebase/pull/149)): fix(android): catch all native errors and pass to the webview

## 0.5.0

## 0.3.1

### Patch Changes

- [`35d4407`](https://github.com/robingenz/capacitor-firebase/commit/35d44079258e5abdd7c631e2ca801b32544173d3) ([#95](https://github.com/robingenz/capacitor-firebase/pull/95)): chore(deps): update native dependencies

## 0.3.0

## 0.2.2

### Patch Changes

- [`2201fbd`](https://github.com/robingenz/capacitor-firebase/commit/2201fbd49dc7af7d2ff3507a19667b9b769954f8) ([#76](https://github.com/robingenz/capacitor-firebase/pull/76)): fix(android): string parameters in `logEvent` are sent as `String` instead of the parameter value

## 0.2.1

### Patch Changes

- [`c64d02a`](https://github.com/robingenz/capacitor-firebase/commit/c64d02a60465461f0d85400adc679154b9462372) ([#52](https://github.com/robingenz/capacitor-firebase/pull/52)): fix(android): `screenClassOverride` has been ignored

## 0.2.0

### Patch Changes

- [`2cd5d82`](https://github.com/robingenz/capacitor-firebase/commit/2cd5d82c1cc8f4706582c18ea5df9339c94955fb) ([#21](https://github.com/robingenz/capacitor-firebase/pull/21)): fix: run `setCurrentScreen` in the main thread

## 0.1.1

## 0.1.0

### Minor Changes

- [`4d1b03c`](https://github.com/robingenz/capacitor-firebase/commit/4d1b03c03ccc908f97150952f339563c18c36454) ([#14](https://github.com/robingenz/capacitor-firebase/pull/14)): Initial release 🎉
