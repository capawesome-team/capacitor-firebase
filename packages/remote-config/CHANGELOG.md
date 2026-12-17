# Changelog

## 9.1.0

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`a3a143cbaf2aaacf0db3fcf9eeb870ed77ea685d`](https://github.com/capawesome-team/capacitor-firebase/commit/a3a143cbaf2aaacf0db3fcf9eeb870ed77ea685d) ([#1161](https://github.com/capawesome-team/capacitor-firebase/pull/1161)): fix!: `fetchConfig` on Android and iOS now uses the minimum fetch interval of `setSettings` if the call does not set one (see `BREAKING.md`)

- [`9aad7f4b2aa466882410103719da575ac3053f27`](https://github.com/capawesome-team/capacitor-firebase/commit/9aad7f4b2aa466882410103719da575ac3053f27) ([#1160](https://github.com/capawesome-team/capacitor-firebase/pull/1160)): feat!: remove the deprecated `setMinimumFetchInterval` method (see `BREAKING.md`)

- [`9aad7f4b2aa466882410103719da575ac3053f27`](https://github.com/capawesome-team/capacitor-firebase/commit/9aad7f4b2aa466882410103719da575ac3053f27) ([#1160](https://github.com/capawesome-team/capacitor-firebase/pull/1160)): fix(web)!: `setSettings` now sets a setting that the call leaves out to its default value (see `BREAKING.md`)

- [`fac22863a435de1cd82c8f1f3af907c41667b6f6`](https://github.com/capawesome-team/capacitor-firebase/commit/fac22863a435de1cd82c8f1f3af907c41667b6f6) ([#1149](https://github.com/capawesome-team/capacitor-firebase/pull/1149)): feat!: make the `source` property in the results of `getBoolean`, `getNumber`, `getString` and `getAll` required (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Patch Changes

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

## 8.7.0

### Patch Changes

- [`0cca68e24f437af9601b8ccef496795cc0586f7c`](https://github.com/capawesome-team/capacitor-firebase/commit/0cca68e24f437af9601b8ccef496795cc0586f7c) ([#1108](https://github.com/capawesome-team/capacitor-firebase/pull/1108)): fix(android): `removeConfigUpdateListener` no longer rejects for an id that is not registered

- [`0cca68e24f437af9601b8ccef496795cc0586f7c`](https://github.com/capawesome-team/capacitor-firebase/commit/0cca68e24f437af9601b8ccef496795cc0586f7c) ([#1108](https://github.com/capawesome-team/capacitor-firebase/pull/1108)): fix: `removeConfigUpdateListener` now accepts the documented option `id`

## 8.6.0

## 8.5.2

### Patch Changes

- [`6f90cd36cd27d793d4e74f17416e0cc82200a9d8`](https://github.com/capawesome-team/capacitor-firebase/commit/6f90cd36cd27d793d4e74f17416e0cc82200a9d8) ([#1031](https://github.com/capawesome-team/capacitor-firebase/pull/1031)): fix(ios): no longer crash at launch when `GoogleService-Info.plist` is missing

## 8.5.1

### Patch Changes

- [`bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1`](https://github.com/capawesome-team/capacitor-firebase/commit/bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1) ([#1023](https://github.com/capawesome-team/capacitor-firebase/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.5.0

## 8.4.0

### Minor Changes

- [`4e8378890c73c8b1e60f24c3f6ead55741983565`](https://github.com/capawesome-team/capacitor-firebase/commit/4e8378890c73c8b1e60f24c3f6ead55741983565) ([#1010](https://github.com/capawesome-team/capacitor-firebase/pull/1010)): feat: add `setCustomSignals(...)` method

### Patch Changes

- [`3e70b6569ffa36c00b3b75cb1490e3efbab35f23`](https://github.com/capawesome-team/capacitor-firebase/commit/3e70b6569ffa36c00b3b75cb1490e3efbab35f23) ([#1006](https://github.com/capawesome-team/capacitor-firebase/pull/1006)): fix: update CocoaPods dependency constraints in the podspec files to allow minor updates

## 8.3.0

### Minor Changes

- [`a031d713effcd5abcb46a4c603996a2ff6a54940`](https://github.com/capawesome-team/capacitor-firebase/commit/a031d713effcd5abcb46a4c603996a2ff6a54940) ([#970](https://github.com/capawesome-team/capacitor-firebase/pull/970)): feat: add `setDefaults(...)` method

- [`1289c74d8d0e749fa5bd68987b3c1e042c1d7bf6`](https://github.com/capawesome-team/capacitor-firebase/commit/1289c74d8d0e749fa5bd68987b3c1e042c1d7bf6) ([#977](https://github.com/capawesome-team/capacitor-firebase/pull/977)): feat: add `getAll()` method

- [`aadecd630e8d90c15ef35e7beaf8126ca899ac23`](https://github.com/capawesome-team/capacitor-firebase/commit/aadecd630e8d90c15ef35e7beaf8126ca899ac23) ([#979](https://github.com/capawesome-team/capacitor-firebase/pull/979)): feat: expose value `source` on Web for `getBoolean(...)`, `getNumber(...)`, `getString(...)`, and `getAll()`

## 8.2.0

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

### Minor Changes

- [`1d0cc72260e80c79d8a772fa6ce98c14362de6ec`](https://github.com/capawesome-team/capacitor-firebase/commit/1d0cc72260e80c79d8a772fa6ce98c14362de6ec) ([#923](https://github.com/capawesome-team/capacitor-firebase/pull/923)): feat(remote-config): add `getInfo()` method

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

## 6.3.1

## 6.3.0

### Minor Changes

- [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

## 6.2.0

### Minor Changes

- [`42d77fe`](https://github.com/capawesome-team/capacitor-firebase/commit/42d77fecca3871b910ac809bf1d14ff0c60dd762) ([#694](https://github.com/capawesome-team/capacitor-firebase/pull/694)): feat: add `setSettings(...)` method

### Patch Changes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

## 6.1.0

### Patch Changes

- [`f597638`](https://github.com/capawesome-team/capacitor-firebase/commit/f597638391c41d8990e1e3d5a7fd5a897fe12337) ([#642](https://github.com/capawesome-team/capacitor-firebase/pull/642)): chore(deps): update Firebase iOS SDK to 10.25

## 6.0.0

### Major Changes

- [`4480c16`](https://github.com/capawesome-team/capacitor-firebase/commit/4480c16c6bdbcac6e393bdecafd2d37b669fdda3) ([#586](https://github.com/capawesome-team/capacitor-firebase/pull/586)): chore(deps): update Android SDKs

* [`249ba0a`](https://github.com/capawesome-team/capacitor-firebase/commit/249ba0ab9f28a9cc372c018476a0d49b85b4bb76) ([#612](https://github.com/capawesome-team/capacitor-firebase/pull/612)): chore(deps): update Firebase iOS SDK to `10.24.0`

- [`6703b9d`](https://github.com/capawesome-team/capacitor-firebase/commit/6703b9d8e2e2ee7fb1260f0eac90f02963af0944) ([#594](https://github.com/capawesome-team/capacitor-firebase/pull/594)): chore(deps): update the `firebase` dependency to `10.9.0`

* [`8ad8035`](https://github.com/capawesome-team/capacitor-firebase/commit/8ad8035747761d45254fc75e79de34bfd9fc3421): feat: update to Capacitor 6

### Minor Changes

- [`4d21118`](https://github.com/capawesome-team/capacitor-firebase/commit/4d2111872d1b08e12d7a111d0516912f5f957238) ([#572](https://github.com/capawesome-team/capacitor-firebase/pull/572)): feat(android): support dynamic Firebase config

## 5.4.1

## 5.4.0

### Minor Changes

- [`6ea9328`](https://github.com/capawesome-team/capacitor-firebase/commit/6ea9328fd8e953b555cea9b5190fddcdfa9301ca) ([#502](https://github.com/capawesome-team/capacitor-firebase/pull/502)): feat: support realtime config updates

## 5.3.0

## 5.2.0

## 5.1.0

### Minor Changes

- [`98627e6`](https://github.com/capawesome-team/capacitor-firebase/commit/98627e60aeb669ce04641cf9bec3490e52ae27c0) ([#403](https://github.com/capawesome-team/capacitor-firebase/pull/403)): feat: support Firebase JS SDK 10

## 5.0.1

## 5.0.0

### Major Changes

- [`fe89573`](https://github.com/capawesome-team/capacitor-firebase/commit/fe89573f7c02c12d9f82c8531b3a513e32a21602) ([#357](https://github.com/capawesome-team/capacitor-firebase/pull/357)): refactor(android)!: use `getMessage` instead of `getLocalizedMessage`

* [`9711b58`](https://github.com/capawesome-team/capacitor-firebase/commit/9711b58f077fec08c33c951e685ecf7346258cba) ([#355](https://github.com/capawesome-team/capacitor-firebase/pull/355)): feat!: update to Capacitor 5

- [`b98f476`](https://github.com/capawesome-team/capacitor-firebase/commit/b98f4764623f9edabf3ba9e7e03ae63880103241) ([#366](https://github.com/capawesome-team/capacitor-firebase/pull/366)): feat!: update native SDKs

### Patch Changes

- [`357623b`](https://github.com/capawesome-team/capacitor-firebase/commit/357623b0342283aa00216f02a25cb7ab92d51534) ([#365](https://github.com/capawesome-team/capacitor-firebase/pull/365)): fix(ios): call resolved too early

* [`ea4ad06`](https://github.com/capawesome-team/capacitor-firebase/commit/ea4ad06f8f28efc4763fcf119076b9bb10708c76) ([#344](https://github.com/capawesome-team/capacitor-firebase/pull/344)): fix: improve error logging

## 1.4.0

## 1.3.0

### Minor Changes

- [`20e4a20`](https://github.com/capawesome-team/capacitor-firebase/commit/20e4a20801da7cc11eaeb7bf235692dbe1029f05) ([#240](https://github.com/capawesome-team/capacitor-firebase/pull/240)): Initial release 🎉
