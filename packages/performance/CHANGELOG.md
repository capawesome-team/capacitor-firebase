# Changelog

## 9.1.0

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`c34abeefdb8470ad75e534ac7bf6f3d6434a9e8a`](https://github.com/capawesome-team/capacitor-firebase/commit/c34abeefdb8470ad75e534ac7bf6f3d6434a9e8a) ([#1101](https://github.com/capawesome-team/capacitor-firebase/pull/1101)): fix!: `getAttributes` no longer returns the old key `result` on Android and iOS (see `BREAKING.md`)

- [`7e7582288321a381f90578aaead1161bb2d91436`](https://github.com/capawesome-team/capacitor-firebase/commit/7e7582288321a381f90578aaead1161bb2d91436) ([#1192](https://github.com/capawesome-team/capacitor-firebase/pull/1192)): fix(android)!: `incrementMetric` no longer ignores a whole number outside the 32-bit range as `incrementBy` (see `BREAKING.md`)

- [`9d9ca5d51e4e737d9fc5a037d724e9de946c5336`](https://github.com/capawesome-team/capacitor-firebase/commit/9d9ca5d51e4e737d9fc5a037d724e9de946c5336) ([#1103](https://github.com/capawesome-team/capacitor-firebase/pull/1103)): fix!: `startTrace` now rejects an invalid trace name on Android and iOS (see `BREAKING.md`)

- [`2eb8ec363a49db0e0e9c8384ed22641f725a0565`](https://github.com/capawesome-team/capacitor-firebase/commit/2eb8ec363a49db0e0e9c8384ed22641f725a0565) ([#1096](https://github.com/capawesome-team/capacitor-firebase/pull/1096)): fix(android)!: `getAttribute` now returns `value: null` for an attribute that is not set (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Patch Changes

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

- [`13e663066bc6fcc582fc4372e95be10011f1efce`](https://github.com/capawesome-team/capacitor-firebase/commit/13e663066bc6fcc582fc4372e95be10011f1efce) ([#1177](https://github.com/capawesome-team/capacitor-firebase/pull/1177)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

## 8.7.0

### Patch Changes

- [`e8336a2b916c7d4a3f824850470bc26d47430869`](https://github.com/capawesome-team/capacitor-firebase/commit/e8336a2b916c7d4a3f824850470bc26d47430869) ([#1097](https://github.com/capawesome-team/capacitor-firebase/pull/1097)): fix: `getAttributes` now returns the map as `attributes` on Android and iOS

- [`e8336a2b916c7d4a3f824850470bc26d47430869`](https://github.com/capawesome-team/capacitor-firebase/commit/e8336a2b916c7d4a3f824850470bc26d47430869) ([#1097](https://github.com/capawesome-team/capacitor-firebase/pull/1097)): fix(ios): `startTrace` no longer crashes for a trace name that the SDK refuses

- [`e8336a2b916c7d4a3f824850470bc26d47430869`](https://github.com/capawesome-team/capacitor-firebase/commit/e8336a2b916c7d4a3f824850470bc26d47430869) ([#1097](https://github.com/capawesome-team/capacitor-firebase/pull/1097)): fix(android): `putMetric` now accepts a whole number above the int range

- [`e8336a2b916c7d4a3f824850470bc26d47430869`](https://github.com/capawesome-team/capacitor-firebase/commit/e8336a2b916c7d4a3f824850470bc26d47430869) ([#1097](https://github.com/capawesome-team/capacitor-firebase/pull/1097)): fix(ios): reject instead of crashing for a `num` beyond the Int64 range in `putMetric`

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

### Patch Changes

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

- [`73f3ca499290c9a4d850d1a5292f5be98c82187d`](https://github.com/capawesome-team/capacitor-firebase/commit/73f3ca499290c9a4d850d1a5292f5be98c82187d) ([#796](https://github.com/capawesome-team/capacitor-firebase/pull/796)): fix: throw error on web when trace is not found

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

## 6.3.1

## 6.3.0

### Minor Changes

- [`1cfcf18`](https://github.com/capawesome-team/capacitor-firebase/commit/1cfcf18b0fd33ce217f6c6ab4b91bc3b9eee7334) ([#770](https://github.com/capawesome-team/capacitor-firebase/pull/770)): feat: add `putAttribute(...)`, `getAttribute(...)`, `getAttributes(...)`, `putMetric(...)`, `getMetric(...)` and `record(...)` methods

* [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

## 6.2.0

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

## 5.4.1

## 5.4.0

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

- [`d969007`](https://github.com/capawesome-team/capacitor-firebase/commit/d969007cdac60ff1c1c03e6ab995312b4d94d3c9): fix(web): delete stopped traces

* [`ea4ad06`](https://github.com/capawesome-team/capacitor-firebase/commit/ea4ad06f8f28efc4763fcf119076b9bb10708c76) ([#344](https://github.com/capawesome-team/capacitor-firebase/pull/344)): fix: improve error logging

## 1.4.0

## 1.3.0

### Minor Changes

- [`5665835`](https://github.com/capawesome-team/capacitor-firebase/commit/566583561a10f803002639b7b477c6d00cf8dedf) ([#265](https://github.com/capawesome-team/capacitor-firebase/pull/265)): feat: update all native SDKs

## 1.2.0

## 1.1.0

## 1.0.0

### Major Changes

- [`83debcf`](https://github.com/capawesome-team/capacitor-firebase/commit/83debcf02500c6a9ecb363eb30b918ace7b416a5) ([#168](https://github.com/capawesome-team/capacitor-firebase/pull/168)): feat!: update to Capacitor 4 (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase#breaking-changes))

* [`5b70df4`](https://github.com/capawesome-team/capacitor-firebase/commit/5b70df4f919585c9ac051e2897527263d0afd846) ([#170](https://github.com/capawesome-team/capacitor-firebase/pull/170)): refactor: rename methods (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/performance/BREAKING.md))

## 0.5.1

### Patch Changes

- [`c8543f6`](https://github.com/capawesome-team/capacitor-firebase/commit/c8543f6985983f9a96dc6d435429af20841c539b) ([#149](https://github.com/capawesome-team/capacitor-firebase/pull/149)): fix(android): catch all native errors and pass to the webview

## 0.5.0

## 0.3.1

### Patch Changes

- [`35d4407`](https://github.com/robingenz/capacitor-firebase/commit/35d44079258e5abdd7c631e2ca801b32544173d3) ([#95](https://github.com/robingenz/capacitor-firebase/pull/95)): chore(deps): update native dependencies

## 0.3.0

## 0.2.2

## 0.2.1

## 0.2.0

## 0.1.1

## 0.1.0

### Minor Changes

- [`90ae98e`](https://github.com/robingenz/capacitor-firebase/commit/90ae98ec219f9b2af4150602f0f2007fa4a9d5c0) ([#11](https://github.com/robingenz/capacitor-firebase/pull/11)): Initial release 🎉
