# @capacitor-firebase/storage

## 9.1.0

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

- [`cb5b40a34aab2df8745ae01293c19450326a9719`](https://github.com/capawesome-team/capacitor-firebase/commit/cb5b40a34aab2df8745ae01293c19450326a9719) ([#1099](https://github.com/capawesome-team/capacitor-firebase/pull/1099)): fix(ios)!: `getMetadata` now returns `generation` and `metadataGeneration` as strings (see `BREAKING.md`)

- [`c2e9f479f34e2579b433ec7886f879c617bcee5a`](https://github.com/capawesome-team/capacitor-firebase/commit/c2e9f479f34e2579b433ec7886f879c617bcee5a) ([#1100](https://github.com/capawesome-team/capacitor-firebase/pull/1100)): fix(android)!: `listFiles` now returns the `path` of each file without a leading slash (see `BREAKING.md`)

### Patch Changes

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): docs: describe when to call `useEmulator`

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `useEmulator` if the host is empty

## 8.7.0

### Patch Changes

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(android): `downloadFile` now reports `progress` 1 for an empty file

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(ios): `downloadFile` now completes for an empty file and no longer sends empty events

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(ios): use the tag `FirebaseStorage` in the logs

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(android): `uploadFile` no longer crashes for an empty file

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(web): `uploadFile` now reports `progress` 1 for an empty file

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(android): `uploadFile` now reports `progress` as a fraction between 0 and 1 during the upload

- [`8ecf26f3d992a2ddfa42e8bc1e17faa77698e121`](https://github.com/capawesome-team/capacitor-firebase/commit/8ecf26f3d992a2ddfa42e8bc1e17faa77698e121) ([#1102](https://github.com/capawesome-team/capacitor-firebase/pull/1102)): fix(ios): `uploadFile` now releases the call after a failed upload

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

### Patch Changes

- [`dff85f9a2029843390d191786e4ae212b85fb061`](https://github.com/capawesome-team/capacitor-firebase/commit/dff85f9a2029843390d191786e4ae212b85fb061) ([#989](https://github.com/capawesome-team/capacitor-firebase/pull/989)): fix: generate unique listener/callback IDs on web so listeners created in the same millisecond do not overwrite each other

## 8.2.0

### Minor Changes

- [`efa5b6fc503521431cf4ec6d39d5bfb07b1f6535`](https://github.com/capawesome-team/capacitor-firebase/commit/efa5b6fc503521431cf4ec6d39d5bfb07b1f6535) ([#965](https://github.com/capawesome-team/capacitor-firebase/pull/965)): feat: add `downloadFile` method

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

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

- [`ea162046d226338e6ced56b977d8fea55a9e35f8`](https://github.com/capawesome-team/capacitor-firebase/commit/ea162046d226338e6ced56b977d8fea55a9e35f8) ([#789](https://github.com/capawesome-team/capacitor-firebase/pull/789)): feat: add the error codes

## 6.3.1

## 6.3.0

### Minor Changes

- [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

## 6.2.0

### Patch Changes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

## 6.1.0

### Minor Changes

- [`3aec743`](https://github.com/capawesome-team/capacitor-firebase/commit/3aec743122e21aa85fa0647df9eef8d42224ada9) ([#670](https://github.com/capawesome-team/capacitor-firebase/pull/670)): feat: get settable metadata

* [`552cbb1`](https://github.com/capawesome-team/capacitor-firebase/commit/552cbb1320b0fe7706850999fd18fcff50aea133) ([#667](https://github.com/capawesome-team/capacitor-firebase/pull/667)): feat: get custom metadata

- [`e89fc98`](https://github.com/capawesome-team/capacitor-firebase/commit/e89fc989f0d52f92414c191dbc4edc3ddacde5eb) ([#658](https://github.com/capawesome-team/capacitor-firebase/pull/658)): feat: add emulator support

### Patch Changes

- [`f597638`](https://github.com/capawesome-team/capacitor-firebase/commit/f597638391c41d8990e1e3d5a7fd5a897fe12337) ([#642](https://github.com/capawesome-team/capacitor-firebase/pull/642)): chore(deps): update Firebase iOS SDK to 10.25

* [`f140e0b`](https://github.com/capawesome-team/capacitor-firebase/commit/f140e0be0f56d8bb0ba9d0b7de9e1809a950bbf1) ([#633](https://github.com/capawesome-team/capacitor-firebase/pull/633)): fix(android): `JSONException` when `customMetadata` is not set

## 6.0.0

### Major Changes

- [`4480c16`](https://github.com/capawesome-team/capacitor-firebase/commit/4480c16c6bdbcac6e393bdecafd2d37b669fdda3) ([#586](https://github.com/capawesome-team/capacitor-firebase/pull/586)): chore(deps): update Android SDKs

* [`249ba0a`](https://github.com/capawesome-team/capacitor-firebase/commit/249ba0ab9f28a9cc372c018476a0d49b85b4bb76) ([#612](https://github.com/capawesome-team/capacitor-firebase/pull/612)): chore(deps): update Firebase iOS SDK to `10.24.0`

- [`6703b9d`](https://github.com/capawesome-team/capacitor-firebase/commit/6703b9d8e2e2ee7fb1260f0eac90f02963af0944) ([#594](https://github.com/capawesome-team/capacitor-firebase/pull/594)): chore(deps): update the `firebase` dependency to `10.9.0`

* [`8ad8035`](https://github.com/capawesome-team/capacitor-firebase/commit/8ad8035747761d45254fc75e79de34bfd9fc3421): feat: update to Capacitor 6

### Minor Changes

- [`4d21118`](https://github.com/capawesome-team/capacitor-firebase/commit/4d2111872d1b08e12d7a111d0516912f5f957238) ([#572](https://github.com/capawesome-team/capacitor-firebase/pull/572)): feat(android): support dynamic Firebase config

### Patch Changes

- [`0abbb8d`](https://github.com/capawesome-team/capacitor-firebase/commit/0abbb8d74afc52789cab38b6de3f9436dad9d1ae) ([#579](https://github.com/capawesome-team/capacitor-firebase/pull/579)): fix(android): `uploadFile(...)` causes `NullPointerException`

* [`59fd3d0`](https://github.com/capawesome-team/capacitor-firebase/commit/59fd3d015222c63310e87fbbd792a7a2f7217ea2) ([#580](https://github.com/capawesome-team/capacitor-firebase/pull/580)): fix(android): add `null` check to `updateMetadata(...)`

## 5.4.0

### Minor Changes

- [`419cd1e`](https://github.com/capawesome-team/capacitor-firebase/commit/419cd1e9671c930c191f41965e79b6ad16e177d2) ([#514](https://github.com/capawesome-team/capacitor-firebase/pull/514)): feat: support `metadata` property on upload

## 5.3.0

### Minor Changes

- [`7a8635d`](https://github.com/capawesome-team/capacitor-firebase/commit/7a8635d5aa47925e5b6d84d1ce4f3d47c9040a25) ([#457](https://github.com/capawesome-team/capacitor-firebase/pull/457)): Initial release 🎉
