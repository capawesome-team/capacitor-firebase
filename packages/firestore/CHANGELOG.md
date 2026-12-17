# @capacitor-firebase/firestore

## 9.1.0

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`384265f59db9ac232782bfa7e6939025e878d52d`](https://github.com/capawesome-team/capacitor-firebase/commit/384265f59db9ac232782bfa7e6939025e878d52d) ([#1162](https://github.com/capawesome-team/capacitor-firebase/pull/1162)): fix!: `enablePersistence` now applies a `cacheSizeBytes` value under 2 GiB on Android and rejects a value under 1 MB (see `BREAKING.md`)

- [`2ee3cd21c3120f0b2c53c2d03657e581bd5f7199`](https://github.com/capawesome-team/capacitor-firebase/commit/2ee3cd21c3120f0b2c53c2d03657e581bd5f7199) ([#1165](https://github.com/capawesome-team/capacitor-firebase/pull/1165)): fix(android)!: `FieldValue.increment` with a whole number no longer turns an integer field into a double (see `BREAKING.md`)

- [`bee59193d3955efade41ea261ea83cfdb0b25950`](https://github.com/capawesome-team/capacitor-firebase/commit/bee59193d3955efade41ea261ea83cfdb0b25950) ([#1085](https://github.com/capawesome-team/capacitor-firebase/pull/1085)): fix(android)!: a field with the value `null` is no longer missing when a document is read (see `BREAKING.md`)

- [`111a3bcb3a092c4d6ddd524fa0864bee7e8314b1`](https://github.com/capawesome-team/capacitor-firebase/commit/111a3bcb3a092c4d6ddd524fa0864bee7e8314b1) ([#1195](https://github.com/capawesome-team/capacitor-firebase/pull/1195)): fix!: a query `limit` with a fraction is now rejected on all platforms (see `BREAKING.md`)

- [`8e3ca848597444a4eef32076ea3c650954fb4ac7`](https://github.com/capawesome-team/capacitor-firebase/commit/8e3ca848597444a4eef32076ea3c650954fb4ac7) ([#1193](https://github.com/capawesome-team/capacitor-firebase/pull/1193)): fix!: a query `limit` above `2147483647` is now treated as `2147483647` on Android and Web (see `BREAKING.md`)

- [`73a6fda5c01d83ae9ece083ee3d114e6237ca09d`](https://github.com/capawesome-team/capacitor-firebase/commit/73a6fda5c01d83ae9ece083ee3d114e6237ca09d) ([#1083](https://github.com/capawesome-team/capacitor-firebase/pull/1083)): fix(ios)!: whole numbers are now stored as integers instead of doubles, as on Android and Web (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Patch Changes

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

- [`2ee3cd21c3120f0b2c53c2d03657e581bd5f7199`](https://github.com/capawesome-team/capacitor-firebase/commit/2ee3cd21c3120f0b2c53c2d03657e581bd5f7199) ([#1165](https://github.com/capawesome-team/capacitor-firebase/pull/1165)): fix(ios): `FieldValue.increment` now sends an operand outside the 64 bit integer range as a double instead of a wrong integer

## 8.7.0

### Minor Changes

- [`44cce102f7983b9e55b99af89359d7f7a89a7b42`](https://github.com/capawesome-team/capacitor-firebase/commit/44cce102f7983b9e55b99af89359d7f7a89a7b42) ([#1080](https://github.com/capawesome-team/capacitor-firebase/pull/1080)): feat: add `appName` option to use a named Firebase app

- [`e28d2de277634474ee9c542d13ecce87d1c3c94f`](https://github.com/capawesome-team/capacitor-firebase/commit/e28d2de277634474ee9c542d13ecce87d1c3c94f) ([#1071](https://github.com/capawesome-team/capacitor-firebase/pull/1071)): feat(firestore): add `terminate` method

### Patch Changes

- [`599906dded8327acd5995a909edb35c444b5bc0e`](https://github.com/capawesome-team/capacitor-firebase/commit/599906dded8327acd5995a909edb35c444b5bc0e) ([#1068](https://github.com/capawesome-team/capacitor-firebase/pull/1068)): fix(ios): `clearPersistence` no longer rejects with `UNIMPLEMENTED`

- [`ac4ee6c70dd5f9006422f772813d5a804e4a49e3`](https://github.com/capawesome-team/capacitor-firebase/commit/ac4ee6c70dd5f9006422f772813d5a804e4a49e3) ([#1076](https://github.com/capawesome-team/capacitor-firebase/pull/1076)): fix(ios): `getCollectionGroup` now rejects with `reference must be provided.` when `reference` is missing

- [`a7bf80811cba4c35de897473553deb82634acec4`](https://github.com/capawesome-team/capacitor-firebase/commit/a7bf80811cba4c35de897473553deb82634acec4) ([#1084](https://github.com/capawesome-team/capacitor-firebase/pull/1084)): fix(ios): reject instead of crashing for an invalid `reference`, `fieldPath`, `limit`, array filter value or cursor document

- [`7ca7110e1118eb6e1b42be5cf4a08fde0afabe7d`](https://github.com/capawesome-team/capacitor-firebase/commit/7ca7110e1118eb6e1b42be5cf4a08fde0afabe7d) ([#1090](https://github.com/capawesome-team/capacitor-firebase/pull/1090)): fix(ios): reject instead of crashing for an invalid document reference value, an invalid key in update data, an empty field name or a cursor document without the `orderBy` field

- [`ac4ee6c70dd5f9006422f772813d5a804e4a49e3`](https://github.com/capawesome-team/capacitor-firebase/commit/ac4ee6c70dd5f9006422f772813d5a804e4a49e3) ([#1076](https://github.com/capawesome-team/capacitor-firebase/pull/1076)): fix(android): `enableNetwork` and `disableNetwork` now reject when the operation fails

- [`bd147b19b6dd74afbbcccf2eecbb66c32e30c078`](https://github.com/capawesome-team/capacitor-firebase/commit/bd147b19b6dd74afbbcccf2eecbb66c32e30c078) ([#1081](https://github.com/capawesome-team/capacitor-firebase/pull/1081)): fix(android): a write no longer rejects when an array holds a `null` item

- [`bd147b19b6dd74afbbcccf2eecbb66c32e30c078`](https://github.com/capawesome-team/capacitor-firebase/commit/bd147b19b6dd74afbbcccf2eecbb66c32e30c078) ([#1081](https://github.com/capawesome-team/capacitor-firebase/pull/1081)): fix(android): the string `'null'` is now stored as a string instead of `null`

- [`ac4ee6c70dd5f9006422f772813d5a804e4a49e3`](https://github.com/capawesome-team/capacitor-firebase/commit/ac4ee6c70dd5f9006422f772813d5a804e4a49e3) ([#1076](https://github.com/capawesome-team/capacitor-firebase/pull/1076)): fix(android): `removeSnapshotListener` no longer rejects when no listener exists for the `callbackId`

## 8.6.0

### Patch Changes

- [`d1238f61c5595708e58f7f626130c896e70f0d82`](https://github.com/capawesome-team/capacitor-firebase/commit/d1238f61c5595708e58f7f626130c896e70f0d82) ([#1048](https://github.com/capawesome-team/capacitor-firebase/pull/1048)): fix(android): handle missing data in write batch delete operation

- [`b6f7a48d18ba358f57b1cba52131ba7b60bc7ce0`](https://github.com/capawesome-team/capacitor-firebase/commit/b6f7a48d18ba358f57b1cba52131ba7b60bc7ce0) ([#1056](https://github.com/capawesome-team/capacitor-firebase/pull/1056)): fix(ios): remove unreachable `catch` blocks in `addCollectionSnapshotListener` and `addCollectionGroupSnapshotListener`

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

### Minor Changes

- [`a5fe048d2efb57dc195b0b99b375d85e6402c224`](https://github.com/capawesome-team/capacitor-firebase/commit/a5fe048d2efb57dc195b0b99b375d85e6402c224) ([#988](https://github.com/capawesome-team/capacitor-firebase/pull/988)): feat: support queries in `getCountFromServer`

- [`7a1b9b7b17823b37d8fe090771c82bb646993028`](https://github.com/capawesome-team/capacitor-firebase/commit/7a1b9b7b17823b37d8fe090771c82bb646993028) ([#991](https://github.com/capawesome-team/capacitor-firebase/pull/991)): feat(firestore): add support for `DocumentReference`, `Bytes`, `NaN`, and `Infinity` data types across all platforms

- [`34dbed61bb86c64e0a68b35382cd03cceabb0821`](https://github.com/capawesome-team/capacitor-firebase/commit/34dbed61bb86c64e0a68b35382cd03cceabb0821) ([#993](https://github.com/capawesome-team/capacitor-firebase/pull/993)): feat(firestore): support `serverTimestamps` behavior option for `addDocumentSnapshotListener(...)`, `addCollectionSnapshotListener(...)`, and `addCollectionGroupSnapshotListener(...)`

### Patch Changes

- [`52ce77d30eb39315beac86282a09df2f24fb14e9`](https://github.com/capawesome-team/capacitor-firebase/commit/52ce77d30eb39315beac86282a09df2f24fb14e9) ([#992](https://github.com/capawesome-team/capacitor-firebase/pull/992)): fix(firestore): handle `limitToLast` query constraint on Android

- [`dff85f9a2029843390d191786e4ae212b85fb061`](https://github.com/capawesome-team/capacitor-firebase/commit/dff85f9a2029843390d191786e4ae212b85fb061) ([#989](https://github.com/capawesome-team/capacitor-firebase/pull/989)): fix: generate unique listener/callback IDs on web so listeners created in the same millisecond do not overwrite each other

- [`79c95bc5fc821f8f420d7b04bcab3fffbff8215a`](https://github.com/capawesome-team/capacitor-firebase/commit/79c95bc5fc821f8f420d7b04bcab3fffbff8215a) ([#981](https://github.com/capawesome-team/capacitor-firebase/pull/981)): fix(firestore): handle `DocumentReference` fields in the web deserializer to prevent `Maximum call stack size exceeded`

## 8.2.0

### Minor Changes

- [`78c174d9fece08831dedc48ef8cbec26516cfc16`](https://github.com/capawesome-team/capacitor-firebase/commit/78c174d9fece08831dedc48ef8cbec26516cfc16) ([#966](https://github.com/capawesome-team/capacitor-firebase/pull/966)): feat: add `databaseId` configuration option

- [`199e56c0565e526ead9c75d18a7ec95cc4f9d870`](https://github.com/capawesome-team/capacitor-firebase/commit/199e56c0565e526ead9c75d18a7ec95cc4f9d870) ([#961](https://github.com/capawesome-team/capacitor-firebase/pull/961)): feat: add `enablePersistence` and `disablePersistence` methods

- [`5467d1314553ce27a929a893c71bf80221cb6569`](https://github.com/capawesome-team/capacitor-firebase/commit/5467d1314553ce27a929a893c71bf80221cb6569): feat: add support for Timestamp, GeoPoint, and FieldValue data types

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

### Minor Changes

- [`bd4165e755f3abd8d39d5c85aa2735844fd5fc00`](https://github.com/capawesome-team/capacitor-firebase/commit/bd4165e755f3abd8d39d5c85aa2735844fd5fc00) ([#879](https://github.com/capawesome-team/capacitor-firebase/pull/879)): feat: support merge option for batch operations

## 7.2.0

## 7.1.0

## 7.0.0

### Major Changes

- [`5c70cf954a48fa579bee9bd95e566201dc563a41`](https://github.com/capawesome-team/capacitor-firebase/commit/5c70cf954a48fa579bee9bd95e566201dc563a41) ([#805](https://github.com/capawesome-team/capacitor-firebase/pull/805)): refactor: add prefix to error codes on Android and iOS to be consistent with the Firebase Web SDK

- [`604c69719fd84261115dd6fca9271f62bf1c1df9`](https://github.com/capawesome-team/capacitor-firebase/commit/604c69719fd84261115dd6fca9271f62bf1c1df9) ([#807](https://github.com/capawesome-team/capacitor-firebase/pull/807)): feat: update to Capacitor 7

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

- [`5344006ecece0ecc0699241d641b296ec7004813`](https://github.com/capawesome-team/capacitor-firebase/commit/5344006ecece0ecc0699241d641b296ec7004813) ([#792](https://github.com/capawesome-team/capacitor-firebase/pull/792)): feat: add `getCountFromServer` method

- [`ea162046d226338e6ced56b977d8fea55a9e35f8`](https://github.com/capawesome-team/capacitor-firebase/commit/ea162046d226338e6ced56b977d8fea55a9e35f8) ([#789](https://github.com/capawesome-team/capacitor-firebase/pull/789)): feat: add the error codes

### Patch Changes

- [`f1f07aa6b7d069ee08d4b323e069195a414ceff7`](https://github.com/capawesome-team/capacitor-firebase/commit/f1f07aa6b7d069ee08d4b323e069195a414ceff7) ([#772](https://github.com/capawesome-team/capacitor-firebase/pull/772)): fix(ios): prevent crash caused by concurrency issue

## 6.3.1

## 6.3.0

### Minor Changes

- [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

## 6.2.0

### Minor Changes

- [`fd2ee14`](https://github.com/capawesome-team/capacitor-firebase/commit/fd2ee1436353cf0f9b22a6673167a4cf0fa0bc4c) ([#705](https://github.com/capawesome-team/capacitor-firebase/pull/705)): feat: include `metadata` property on snapshot

### Patch Changes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

## 6.1.0

### Minor Changes

- [`7c33d62`](https://github.com/capawesome-team/capacitor-firebase/commit/7c33d625e16f525122114e524e829b45bce23189) ([#643](https://github.com/capawesome-team/capacitor-firebase/pull/643)): feat: support batched writes

* [`5ff6573`](https://github.com/capawesome-team/capacitor-firebase/commit/5ff6573d80f5f76630ecfa2b007dfb205f44f40f) ([#646](https://github.com/capawesome-team/capacitor-firebase/pull/646)): feat: add `addCollectionGroupSnapshotListener(...)` method

- [`e89fc98`](https://github.com/capawesome-team/capacitor-firebase/commit/e89fc989f0d52f92414c191dbc4edc3ddacde5eb) ([#658](https://github.com/capawesome-team/capacitor-firebase/pull/658)): feat: add emulator support

### Patch Changes

- [`841d9d3`](https://github.com/capawesome-team/capacitor-firebase/commit/841d9d3eba94737f9c75b404a2c617416c366131) ([#655](https://github.com/capawesome-team/capacitor-firebase/pull/655)): fix(web): handle snapshot errors

* [`f597638`](https://github.com/capawesome-team/capacitor-firebase/commit/f597638391c41d8990e1e3d5a7fd5a897fe12337) ([#642](https://github.com/capawesome-team/capacitor-firebase/pull/642)): chore(deps): update Firebase iOS SDK to 10.25

## 6.0.0

### Major Changes

- [`4480c16`](https://github.com/capawesome-team/capacitor-firebase/commit/4480c16c6bdbcac6e393bdecafd2d37b669fdda3) ([#586](https://github.com/capawesome-team/capacitor-firebase/pull/586)): chore(deps): update Android SDKs

* [`249ba0a`](https://github.com/capawesome-team/capacitor-firebase/commit/249ba0ab9f28a9cc372c018476a0d49b85b4bb76) ([#612](https://github.com/capawesome-team/capacitor-firebase/pull/612)): chore(deps): update Firebase iOS SDK to `10.24.0`

- [`6703b9d`](https://github.com/capawesome-team/capacitor-firebase/commit/6703b9d8e2e2ee7fb1260f0eac90f02963af0944) ([#594](https://github.com/capawesome-team/capacitor-firebase/pull/594)): chore(deps): update the `firebase` dependency to `10.9.0`

* [`8ad8035`](https://github.com/capawesome-team/capacitor-firebase/commit/8ad8035747761d45254fc75e79de34bfd9fc3421): feat: update to Capacitor 6

- [`eb15c5e`](https://github.com/capawesome-team/capacitor-firebase/commit/eb15c5e9f163ba1a5e6eeecc8b38e8c8fa2b3dce) ([#570](https://github.com/capawesome-team/capacitor-firebase/pull/570)): refactor: remove the `QueryDocumentSnapshot` interface

### Minor Changes

- [`4d21118`](https://github.com/capawesome-team/capacitor-firebase/commit/4d2111872d1b08e12d7a111d0516912f5f957238) ([#572](https://github.com/capawesome-team/capacitor-firebase/pull/572)): feat(android): support dynamic Firebase config

## 5.4.1

### Patch Changes

- [`0e07179`](https://github.com/capawesome-team/capacitor-firebase/commit/0e071793d8025fd0337102403bf333707b91b47a): fix(ios): add missing `path` property

* [`1105fcd`](https://github.com/capawesome-team/capacitor-firebase/commit/1105fcd3a1d816a0a19376dc9b0b2a52c3f5c7c5): fix(android): add `null` check

- [`2005662`](https://github.com/capawesome-team/capacitor-firebase/commit/200566258b51d9e16339e5d4b5028d90dd944d31) ([#562](https://github.com/capawesome-team/capacitor-firebase/pull/562)): fix(android): only last `QueryFilterConstraint` was applied

## 5.4.0

### Patch Changes

- [`2b1d4d7`](https://github.com/capawesome-team/capacitor-firebase/commit/2b1d4d7138c2603f2c38d6eec458b37c17d52006) ([#535](https://github.com/capawesome-team/capacitor-firebase/pull/535)): fix(web): `getCollectionGroup(...)` returns no data

* [`02b5e3b`](https://github.com/capawesome-team/capacitor-firebase/commit/02b5e3bff13f565bafda0d5aabc8be8a6ef075fd) ([#511](https://github.com/capawesome-team/capacitor-firebase/pull/511)): fix: return `null` if no data exists

## 5.3.0

### Patch Changes

- [`e6e75ad`](https://github.com/capawesome-team/capacitor-firebase/commit/e6e75adefba14c951e2d49e7b03ae79ce4eebf9f): fix: remove all listeners correctly

* [`5c720b5`](https://github.com/capawesome-team/capacitor-firebase/commit/5c720b5be18f8d8a9e8668da9706a1c718b0a8df) ([#471](https://github.com/capawesome-team/capacitor-firebase/pull/471)): fix(android): `NullPointerException` in `getDocument(...)`

## 5.2.0

### Minor Changes

- [`855cee2`](https://github.com/capawesome-team/capacitor-firebase/commit/855cee27b8c083752a19fb7e9545d2994ff64b6e) ([#434](https://github.com/capawesome-team/capacitor-firebase/pull/434)): Initial release 🎉
