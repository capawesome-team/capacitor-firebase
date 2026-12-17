# Changelog

## 9.1.0

### Minor Changes

- [`7bb9fbf930490cd176e2390d7e6dde5a80b46d83`](https://github.com/capawesome-team/capacitor-firebase/commit/7bb9fbf930490cd176e2390d7e6dde5a80b46d83) ([#1202](https://github.com/capawesome-team/capacitor-firebase/pull/1202)): feat: deprecate `updateEmail(...)`

## 9.0.0

### Major Changes

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`7955583c0b98a18881e506f661a08431aa46f113`](https://github.com/capawesome-team/capacitor-firebase/commit/7955583c0b98a18881e506f661a08431aa46f113) ([#1086](https://github.com/capawesome-team/capacitor-firebase/pull/1086)): fix!: the `authDomain` configuration option is now applied on Android and iOS (see `BREAKING.md`)

- [`c20c60ac25251010be4a0daef21082a48fe4f1e4`](https://github.com/capawesome-team/capacitor-firebase/commit/c20c60ac25251010be4a0daef21082a48fe4f1e4) ([#1127](https://github.com/capawesome-team/capacitor-firebase/pull/1127)): fix!: `confirmVerificationCode` on Android and iOS now follows the `skipNativeAuth` configuration option for a verification that was started before an app restart (see `BREAKING.md`)

- [`c20c60ac25251010be4a0daef21082a48fe4f1e4`](https://github.com/capawesome-team/capacitor-firebase/commit/c20c60ac25251010be4a0daef21082a48fe4f1e4) ([#1127](https://github.com/capawesome-team/capacitor-firebase/pull/1127)): fix!: `confirmVerificationCode` on Android and iOS now signs in or links as the call that started the verification asked for (see `BREAKING.md`)

- [`5ceec0c907290a35de08e9ec9229fd095ed78448`](https://github.com/capawesome-team/capacitor-firebase/commit/5ceec0c907290a35de08e9ec9229fd095ed78448) ([#1169](https://github.com/capawesome-team/capacitor-firebase/pull/1169)): feat!: update the Facebook SDK to `18.3.0` on Android and limit it to `18.0.x` on iOS (see `BREAKING.md`)

- [`c20c60ac25251010be4a0daef21082a48fe4f1e4`](https://github.com/capawesome-team/capacitor-firebase/commit/c20c60ac25251010be4a0daef21082a48fe4f1e4) ([#1127](https://github.com/capawesome-team/capacitor-firebase/pull/1127)): fix!: `linkWithPhoneNumber` on Android and iOS now rejects without sending a code if no user is signed in (see `BREAKING.md`)

- [`6360954a1952783f428b8550adffefea9d5174a6`](https://github.com/capawesome-team/capacitor-firebase/commit/6360954a1952783f428b8550adffefea9d5174a6) ([#1154](https://github.com/capawesome-team/capacitor-firebase/pull/1154)): fix!: the provider link methods on Android and iOS now reject before the provider flow opens if no user is signed in (see `BREAKING.md`)

- [`9e68d7efef130606f5c205bbd39fb2a01e7cf7b6`](https://github.com/capawesome-team/capacitor-firebase/commit/9e68d7efef130606f5c205bbd39fb2a01e7cf7b6) ([#1144](https://github.com/capawesome-team/capacitor-firebase/pull/1144)): feat!: a password that does not meet the password policy now rejects with `auth/password-does-not-meet-requirements` on Android and iOS (see `BREAKING.md`)

- [`cd2b09737c97d1805e57e3d2e80af49b040e1d32`](https://github.com/capawesome-team/capacitor-firebase/commit/cd2b09737c97d1805e57e3d2e80af49b040e1d32) ([#1168](https://github.com/capawesome-team/capacitor-firebase/pull/1168)): feat(android)!: use the Play Games Services v2 SDK for `signInWithPlayGames` and `linkWithPlayGames` and update `play-services-auth` to `22.0.0` (see `BREAKING.md`)

- [`94367f602f47f2fb3e6bab22975d8ed4a3173a0b`](https://github.com/capawesome-team/capacitor-firebase/commit/94367f602f47f2fb3e6bab22975d8ed4a3173a0b) ([#1167](https://github.com/capawesome-team/capacitor-firebase/pull/1167)): feat(android)!: remove the `useCredentialManager` option of `signInWithGoogle` and `linkWithGoogle` (see `BREAKING.md`)

- [`f772f0bdb12a4559e57107b7304437dd01ba6d4e`](https://github.com/capawesome-team/capacitor-firebase/commit/f772f0bdb12a4559e57107b7304437dd01ba6d4e) ([#1124](https://github.com/capawesome-team/capacitor-firebase/pull/1124)): fix(ios)!: `sendPasswordResetEmail` now rejects with `auth/too-many-requests` when the limit for password reset emails is reached (see `BREAKING.md`)

- [`c1736e23408d47d30489093ad59662af1742669c`](https://github.com/capawesome-team/capacitor-firebase/commit/c1736e23408d47d30489093ad59662af1742669c) ([#1061](https://github.com/capawesome-team/capacitor-firebase/pull/1061)): feat!: a canceled sign-in or link flow now rejects with the error code `SIGN_IN_CANCELED` on every platform (see `BREAKING.md`)

- [`924a86afaaee99d0844287dbcde4513cc13f08be`](https://github.com/capawesome-team/capacitor-firebase/commit/924a86afaaee99d0844287dbcde4513cc13f08be) ([#1158](https://github.com/capawesome-team/capacitor-firebase/pull/1158)): fix(ios)!: `signInAnonymously`, `signInWithEmailAndPassword` and `signInWithEmailLink` now follow the `skipNativeAuth` option of the call (see `BREAKING.md`)

- [`aac500b32edd9c72e68e137d8860c7c3fc0a81a2`](https://github.com/capawesome-team/capacitor-firebase/commit/aac500b32edd9c72e68e137d8860c7c3fc0a81a2) ([#1153](https://github.com/capawesome-team/capacitor-firebase/pull/1153)): fix(ios)!: `signInWithGithub`, `signInWithMicrosoft`, `signInWithOpenIdConnect`, `signInWithTwitter`, `signInWithYahoo` and `signInWithGameCenter` no longer follow the `skipNativeAuth` option (see `BREAKING.md`)

- [`2539e731632e374644023f64b15658b7a90a0dbb`](https://github.com/capawesome-team/capacitor-firebase/commit/2539e731632e374644023f64b15658b7a90a0dbb) ([#1141](https://github.com/capawesome-team/capacitor-firebase/pull/1141)): feat(ios)!: the GoogleSignIn and Facebook SDKs are no longer included by default with Swift Package Manager (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat!: update the Firebase SDKs to `firebase` 13.4.0, Firebase iOS SDK 13.3.0 and the versions of the Firebase Android BoM 35.3.0 (see `BREAKING.md`)

- [`ce416c625bd31a88894ca4361e3b47139d6915fe`](https://github.com/capawesome-team/capacitor-firebase/commit/ce416c625bd31a88894ca4361e3b47139d6915fe) ([#1142](https://github.com/capawesome-team/capacitor-firebase/pull/1142)): feat(ios)!: remove CocoaPods support (see `BREAKING.md`)

### Minor Changes

- [`20deffae98a69510aaa18e3e0f449728a63ef14b`](https://github.com/capawesome-team/capacitor-firebase/commit/20deffae98a69510aaa18e3e0f449728a63ef14b) ([#1155](https://github.com/capawesome-team/capacitor-firebase/pull/1155)): feat(android): reject `signInWithGoogle` and `linkWithGoogle` with the error code `CREDENTIAL_NOT_AVAILABLE` if Credential Manager reports that no credential is available

### Patch Changes

- [`bfe52210be65aec9cb3b48d1b7f9c12572165086`](https://github.com/capawesome-team/capacitor-firebase/commit/bfe52210be65aec9cb3b48d1b7f9c12572165086) ([#1156](https://github.com/capawesome-team/capacitor-firebase/pull/1156)): fix(android): ignore a `customParameters` entry that is not an object

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `signInWithEmailLink` and `linkWithEmailLink` if the link is not a sign-in link

- [`bfe52210be65aec9cb3b48d1b7f9c12572165086`](https://github.com/capawesome-team/capacitor-firebase/commit/bfe52210be65aec9cb3b48d1b7f9c12572165086) ([#1156](https://github.com/capawesome-team/capacitor-firebase/pull/1156)): fix(android): return `accessToken` and `serverAuthCode` from `signInWithGoogle` and `linkWithGoogle` if the requested scopes were granted before

- [`62fc1b0621b33a7a44c1c112b27b68da8f696f31`](https://github.com/capawesome-team/capacitor-firebase/commit/62fc1b0621b33a7a44c1c112b27b68da8f696f31) ([#1146](https://github.com/capawesome-team/capacitor-firebase/pull/1146)): fix(ios): `signInWithGithub` and other sign-in methods that open a web page no longer hang in Capacitor 9 apps

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(android): `linkWithGameCenter` now rejects with the same message as `signInWithGameCenter`

- [`bfe52210be65aec9cb3b48d1b7f9c12572165086`](https://github.com/capawesome-team/capacitor-firebase/commit/bfe52210be65aec9cb3b48d1b7f9c12572165086) ([#1156](https://github.com/capawesome-team/capacitor-firebase/pull/1156)): fix: provider sign-in and link calls on Android and iOS that never settled now reject

- [`311d69a65cf61920da0c024b97d4fbadce1569ad`](https://github.com/capawesome-team/capacitor-firebase/commit/311d69a65cf61920da0c024b97d4fbadce1569ad) ([#1145](https://github.com/capawesome-team/capacitor-firebase/pull/1145)): fix(android): no longer fail the release build with R8 when the Facebook SDK is not included

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `revokeAccessToken` if no user is signed in

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `sendSignInLinkToEmail` if `handleCodeInApp` is not `true`

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `requestAppTrackingTransparencyPermission()` if the usage description is missing

- [`a86c5a35fda956dbecca22d291fb4175c93c42e0`](https://github.com/capawesome-team/capacitor-firebase/commit/a86c5a35fda956dbecca22d291fb4175c93c42e0) ([#1185](https://github.com/capawesome-team/capacitor-firebase/pull/1185)): fix(ios): reject `useEmulator` if the host is empty

- [`a4d2289fb0c17832da638a2b8913c3bcd00b4b51`](https://github.com/capawesome-team/capacitor-firebase/commit/a4d2289fb0c17832da638a2b8913c3bcd00b4b51) ([#1139](https://github.com/capawesome-team/capacitor-firebase/pull/1139)): fix: no longer load the `firebase` package when the CommonJS build is imported

## 8.7.0

### Minor Changes

- [`44cce102f7983b9e55b99af89359d7f7a89a7b42`](https://github.com/capawesome-team/capacitor-firebase/commit/44cce102f7983b9e55b99af89359d7f7a89a7b42) ([#1080](https://github.com/capawesome-team/capacitor-firebase/pull/1080)): feat: add `appName` option to use a named Firebase app

- [`72084812bec17277e73f237b0590766748ba73b4`](https://github.com/capawesome-team/capacitor-firebase/commit/72084812bec17277e73f237b0590766748ba73b4) ([#1059](https://github.com/capawesome-team/capacitor-firebase/pull/1059)): feat(ios): add `useAppCheckForGoogleSignIn` configuration option to send an App Check token with Google Sign-In requests

### Patch Changes

- [`b1a2d8d0ff90bd8203bc1a4407e880966cef04f0`](https://github.com/capawesome-team/capacitor-firebase/commit/b1a2d8d0ff90bd8203bc1a4407e880966cef04f0) ([#1129](https://github.com/capawesome-team/capacitor-firebase/pull/1129)): fix(android): two overlapping `signInWithApple` or `linkWithApple` calls no longer return the `nonce` of the second call

- [`e5c4f981c508550464b6b0e98bc0814f54178486`](https://github.com/capawesome-team/capacitor-firebase/commit/e5c4f981c508550464b6b0e98bc0814f54178486) ([#1123](https://github.com/capawesome-team/capacitor-firebase/pull/1123)): fix(android): link, unlink and refused connection errors now have the `auth/provider-already-linked`, `auth/no-such-provider` and `auth/network-request-failed` error codes

- [`15c2107d5058edb7d5d53dfeb6b7b994566705c9`](https://github.com/capawesome-team/capacitor-firebase/commit/15c2107d5058edb7d5d53dfeb6b7b994566705c9) ([#1082](https://github.com/capawesome-team/capacitor-firebase/pull/1082)): fix(ios): errors such as `No user is signed in.` now reject with their message instead of a generic one

- [`5ef1513fb22bd6019d812deaec2682e7fc11a0d5`](https://github.com/capawesome-team/capacitor-firebase/commit/5ef1513fb22bd6019d812deaec2682e7fc11a0d5) ([#1135](https://github.com/capawesome-team/capacitor-firebase/pull/1135)): fix: `getIdTokenResult` now returns all claims with their types on Android and iOS, as on the Web

- [`15c2107d5058edb7d5d53dfeb6b7b994566705c9`](https://github.com/capawesome-team/capacitor-firebase/commit/15c2107d5058edb7d5d53dfeb6b7b994566705c9) ([#1082](https://github.com/capawesome-team/capacitor-firebase/pull/1082)): fix(android): `actionCodeSettings.android` no longer rejects when `installApp` is missing

- [`8b8a56947b8b139d2424ed50a1c1de823594a88f`](https://github.com/capawesome-team/capacitor-firebase/commit/8b8a56947b8b139d2424ed50a1c1de823594a88f) ([#1131](https://github.com/capawesome-team/capacitor-firebase/pull/1131)): fix: `linkWithFacebook` now accepts `useLimitedLogin` and `linkWithGoogle` now accepts `useCredentialManager` in their options types

- [`15c2107d5058edb7d5d53dfeb6b7b994566705c9`](https://github.com/capawesome-team/capacitor-firebase/commit/15c2107d5058edb7d5d53dfeb6b7b994566705c9) ([#1082](https://github.com/capawesome-team/capacitor-firebase/pull/1082)): fix(android): `linkWithPhoneNumber` no longer ignores the `timeout` option

- [`6f5fb6f1dc0225cd7f62b40b308f6842d263c3db`](https://github.com/capawesome-team/capacitor-firebase/commit/6f5fb6f1dc0225cd7f62b40b308f6842d263c3db) ([#1133](https://github.com/capawesome-team/capacitor-firebase/pull/1133)): fix: `linkWithEmailAndPassword` and `linkWithEmailLink` now ignore `skipNativeAuth` on Android and iOS

- [`15c2107d5058edb7d5d53dfeb6b7b994566705c9`](https://github.com/capawesome-team/capacitor-firebase/commit/15c2107d5058edb7d5d53dfeb6b7b994566705c9) ([#1082](https://github.com/capawesome-team/capacitor-firebase/pull/1082)): fix(android): linking with Apple or an OAuth provider while no user is signed in now rejects with `No user is signed in.`

- [`15c2107d5058edb7d5d53dfeb6b7b994566705c9`](https://github.com/capawesome-team/capacitor-firebase/commit/15c2107d5058edb7d5d53dfeb6b7b994566705c9) ([#1082](https://github.com/capawesome-team/capacitor-firebase/pull/1082)): fix(ios): two overlapping email, anonymous or custom token calls no longer leave the first one pending

- [`e0486cbedded34560f41a761dc2d6e9fcfe1fa03`](https://github.com/capawesome-team/capacitor-firebase/commit/e0486cbedded34560f41a761dc2d6e9fcfe1fa03) ([#1134](https://github.com/capawesome-team/capacitor-firebase/pull/1134)): fix(ios): two overlapping sign-in or link calls of different providers no longer leave the first one pending

- [`db9c549a43b60a497840dc0976f3792f2f89ae54`](https://github.com/capawesome-team/capacitor-firebase/commit/db9c549a43b60a497840dc0976f3792f2f89ae54) ([#1121](https://github.com/capawesome-team/capacitor-firebase/pull/1121)): fix(android): network, rate limit and quota errors now have the `auth/network-request-failed`, `auth/too-many-requests` and `auth/quota-exceeded` error codes

- [`fdfd811dc811768998ed70bf7ee9145b6a95a2e9`](https://github.com/capawesome-team/capacitor-firebase/commit/fdfd811dc811768998ed70bf7ee9145b6a95a2e9) ([#1125](https://github.com/capawesome-team/capacitor-firebase/pull/1125)): fix(web): `confirmVerificationCode` now signs in with a `verificationId` from before a page reload, as on Android and iOS

- [`b5b61f4932881abfbd8d286d3181889a0fe7b777`](https://github.com/capawesome-team/capacitor-firebase/commit/b5b61f4932881abfbd8d286d3181889a0fe7b777) ([#1041](https://github.com/capawesome-team/capacitor-firebase/pull/1041)): fix(ios): reject sign-in and link calls instead of hanging on unexpected Google and Apple sign-in states

## 8.6.0

### Minor Changes

- [`25f9dbe2d69b51cd936b9b131dfb2b865ca1e769`](https://github.com/capawesome-team/capacitor-firebase/commit/25f9dbe2d69b51cd936b9b131dfb2b865ca1e769) ([#1037](https://github.com/capawesome-team/capacitor-firebase/pull/1037)): feat: add `code` property to `PhoneVerificationFailedEvent`

### Patch Changes

- [`5d7e753fd7fe66d47da1ec38f8f9031c1cbfab46`](https://github.com/capawesome-team/capacitor-firebase/commit/5d7e753fd7fe66d47da1ec38f8f9031c1cbfab46) ([#1062](https://github.com/capawesome-team/capacitor-firebase/pull/1062)): feat(web): add `disableWarnings` option to `useEmulator` method

- [`b8f32c5d52ee8cb467aecfd68428fafd930a23a7`](https://github.com/capawesome-team/capacitor-firebase/commit/b8f32c5d52ee8cb467aecfd68428fafd930a23a7) ([#1055](https://github.com/capawesome-team/capacitor-firebase/pull/1055)): fix(ios): reject with `Sign in canceled.` or `Link canceled.` when the Facebook Limited Login flow is cancelled

- [`86883ffef26b034f27c9970c048ace10540f1c5c`](https://github.com/capawesome-team/capacitor-firebase/commit/86883ffef26b034f27c9970c048ace10540f1c5c) ([#1049](https://github.com/capawesome-team/capacitor-firebase/pull/1049)): fix(android): reject failed `applyActionCode`, `confirmPasswordReset`, `deleteUser`, `reload`, `sendSignInLinkToEmail`, `updateEmail`, `updatePassword` and `updateProfile` calls

- [`b6f7a48d18ba358f57b1cba52131ba7b60bc7ce0`](https://github.com/capawesome-team/capacitor-firebase/commit/b6f7a48d18ba358f57b1cba52131ba7b60bc7ce0) ([#1056](https://github.com/capawesome-team/capacitor-firebase/pull/1056)): fix(ios): resolve Swift compiler warnings for the unused `addStateDidChangeListener` result and the `unowned self` capture in the Google sign-in flow

- [`4ff42fd85508cf06701a5516afb622a0718dabc7`](https://github.com/capawesome-team/capacitor-firebase/commit/4ff42fd85508cf06701a5516afb622a0718dabc7) ([#1051](https://github.com/capawesome-team/capacitor-firebase/pull/1051)): fix(android): remove Firebase listeners when the bridge is destroyed so recreated activities no longer leak the previous Activity and WebView

## 8.5.2

### Patch Changes

- [`96e907b0e49a078fdfe5b5947dd9caf2b66117ba`](https://github.com/capawesome-team/capacitor-firebase/commit/96e907b0e49a078fdfe5b5947dd9caf2b66117ba) ([#1027](https://github.com/capawesome-team/capacitor-firebase/pull/1027)): fix(android): start Facebook sign-in via `LoginManager` so it no longer hangs once an access token is cached and no longer blocks the main thread at plugin load

- [`d31af687af86b2a4324c8635529e7ddbb0c6d372`](https://github.com/capawesome-team/capacitor-firebase/commit/d31af687af86b2a4324c8635529e7ddbb0c6d372) ([#1033](https://github.com/capawesome-team/capacitor-firebase/pull/1033)): fix(android): no longer crash when signing in or linking with Apple or another OAuth provider on a device without a browser

- [`6f90cd36cd27d793d4e74f17416e0cc82200a9d8`](https://github.com/capawesome-team/capacitor-firebase/commit/6f90cd36cd27d793d4e74f17416e0cc82200a9d8) ([#1031](https://github.com/capawesome-team/capacitor-firebase/pull/1031)): fix(ios): no longer crash at launch when `GoogleService-Info.plist` is missing

## 8.5.1

### Patch Changes

- [`a613e7b41c3c7a8cecf82c3cffc7573f290fae15`](https://github.com/capawesome-team/capacitor-firebase/commit/a613e7b41c3c7a8cecf82c3cffc7573f290fae15) ([#1021](https://github.com/capawesome-team/capacitor-firebase/pull/1021)): fix(android): use the Google button flow with Credential Manager

- [`bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1`](https://github.com/capawesome-team/capacitor-firebase/commit/bbfd3b8b3d96963fc30f5bb9dc288c63279a04b1) ([#1023](https://github.com/capawesome-team/capacitor-firebase/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.5.0

### Minor Changes

- [`cf087eea2eff30e8f7ded8ed22b4fdaee0ea6e72`](https://github.com/capawesome-team/capacitor-firebase/commit/cf087eea2eff30e8f7ded8ed22b4fdaee0ea6e72) ([#1013](https://github.com/capawesome-team/capacitor-firebase/pull/1013)): feat(ios): add `Google`, `Facebook` and `Lite` Swift Package Manager traits to make the GoogleSignIn and Facebook SDKs optional

### Patch Changes

- [`cf087eea2eff30e8f7ded8ed22b4fdaee0ea6e72`](https://github.com/capawesome-team/capacitor-firebase/commit/cf087eea2eff30e8f7ded8ed22b4fdaee0ea6e72) ([#1013](https://github.com/capawesome-team/capacitor-firebase/pull/1013)): fix(ios): reject instead of never resolving when signing in with or linking a provider whose SDK is not included in the build

## 8.4.0

### Patch Changes

- [`3e70b6569ffa36c00b3b75cb1490e3efbab35f23`](https://github.com/capawesome-team/capacitor-firebase/commit/3e70b6569ffa36c00b3b75cb1490e3efbab35f23) ([#1006](https://github.com/capawesome-team/capacitor-firebase/pull/1006)): fix: update CocoaPods dependency constraints in the podspec files to allow minor updates

## 8.3.0

## 8.2.0

### Patch Changes

- [`cbdc8030397534d3fca25647ea03c47fdfd91303`](https://github.com/capawesome-team/capacitor-firebase/commit/cbdc8030397534d3fca25647ea03c47fdfd91303) ([#954](https://github.com/capawesome-team/capacitor-firebase/pull/954)): fix: reject calls when provider is not configured

## 8.1.0

### Patch Changes

- [`4da8bb58d5144995ad451487f79a1e887b3b8a7f`](https://github.com/capawesome-team/capacitor-firebase/commit/4da8bb58d5144995ad451487f79a1e887b3b8a7f) ([#952](https://github.com/capawesome-team/capacitor-firebase/pull/952)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.1

### Patch Changes

- [`43d0b1d502157e5e8ab8182d48305fba3e6fcbf8`](https://github.com/capawesome-team/capacitor-firebase/commit/43d0b1d502157e5e8ab8182d48305fba3e6fcbf8) ([#936](https://github.com/capawesome-team/capacitor-firebase/pull/936)): fix(ios): add missing Google and Facebook SDK dependencies for SPM

## 8.0.0

### Major Changes

- [`db830f625b9df40f59e901976335cc518a2e2c0c`](https://github.com/capawesome-team/capacitor-firebase/commit/db830f625b9df40f59e901976335cc518a2e2c0c) ([#934](https://github.com/capawesome-team/capacitor-firebase/pull/934)): feat!: update `firebase` dependency to `^12.6.0`

- [`bc31737b45345518641924d46980feafb76ef7bf`](https://github.com/capawesome-team/capacitor-firebase/commit/bc31737b45345518641924d46980feafb76ef7bf): feat: replace `dynamicLinkDomain` with `linkDomain`

- [`343f3e581a5f081c005f7a1dd300834eaa442ded`](https://github.com/capawesome-team/capacitor-firebase/commit/343f3e581a5f081c005f7a1dd300834eaa442ded): fix!: throw correct error code (see `BREAKING.md`)

- [`f735dc9855918df69c005e1aac34f6e98f153699`](https://github.com/capawesome-team/capacitor-firebase/commit/f735dc9855918df69c005e1aac34f6e98f153699) ([#933](https://github.com/capawesome-team/capacitor-firebase/pull/933)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`2f71a20012b6f8f8caf07136301580bae8b5e660`](https://github.com/capawesome-team/capacitor-firebase/commit/2f71a20012b6f8f8caf07136301580bae8b5e660) ([#931](https://github.com/capawesome-team/capacitor-firebase/pull/931)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.5.0

## 7.4.0

### Minor Changes

- [`2c72a4104d4285aafc2dc815545387a8a21c41d7`](https://github.com/capawesome-team/capacitor-firebase/commit/2c72a4104d4285aafc2dc815545387a8a21c41d7) ([#913](https://github.com/capawesome-team/capacitor-firebase/pull/913)): feat: add `getIdTokenResult()` method

## 7.3.1

### Patch Changes

- [`82ca9d7dc4767eab95378b766dba628302879048`](https://github.com/capawesome-team/capacitor-firebase/commit/82ca9d7dc4767eab95378b766dba628302879048) ([#910](https://github.com/capawesome-team/capacitor-firebase/pull/910)): fix: update CocoaPods dependency constraints to allow minor updates

- [`6b072ee0eccd653311e10c5f6001f506a53df755`](https://github.com/capawesome-team/capacitor-firebase/commit/6b072ee0eccd653311e10c5f6001f506a53df755) ([#907](https://github.com/capawesome-team/capacitor-firebase/pull/907)): fix(android): timeout option was ignored in signInWithPhoneNumber method

## 7.3.0

### Minor Changes

- [`6b4a71a27a0cb6a680a94691ca0afde39b4fe4a0`](https://github.com/capawesome-team/capacitor-firebase/commit/6b4a71a27a0cb6a680a94691ca0afde39b4fe4a0) ([#894](https://github.com/capawesome-team/capacitor-firebase/pull/894)): feat: add `authDomain` configuration option

## 7.2.0

### Minor Changes

- [`22c4c133a4adbfb836a45e8bfd2217c16cbf25da`](https://github.com/capawesome-team/capacitor-firebase/commit/22c4c133a4adbfb836a45e8bfd2217c16cbf25da) ([#843](https://github.com/capawesome-team/capacitor-firebase/pull/843)): feat(ios): support Facebook Limited Login

- [`0c213b98a64152a666264720d4e6ec665e182ae9`](https://github.com/capawesome-team/capacitor-firebase/commit/0c213b98a64152a666264720d4e6ec665e182ae9) ([#859](https://github.com/capawesome-team/capacitor-firebase/pull/859)): feat(android): add option to disable the new Android Credential Manager

## 7.1.0

### Patch Changes

- [`cef1b02dbaaa78fa05b72cb00e71d645c7eb8124`](https://github.com/capawesome-team/capacitor-firebase/commit/cef1b02dbaaa78fa05b72cb00e71d645c7eb8124) ([#832](https://github.com/capawesome-team/capacitor-firebase/pull/832)): fix(authentication): mark `actionCodeSettings` option as optional

## 7.0.0

### Major Changes

- [`5c70cf954a48fa579bee9bd95e566201dc563a41`](https://github.com/capawesome-team/capacitor-firebase/commit/5c70cf954a48fa579bee9bd95e566201dc563a41) ([#805](https://github.com/capawesome-team/capacitor-firebase/pull/805)): refactor: add prefix to error codes on Android and iOS to be consistent with the Firebase Web SDK

- [`604c69719fd84261115dd6fca9271f62bf1c1df9`](https://github.com/capawesome-team/capacitor-firebase/commit/604c69719fd84261115dd6fca9271f62bf1c1df9) ([#807](https://github.com/capawesome-team/capacitor-firebase/pull/807)): feat: update to Capacitor 7

- [`e1d28962d4cb3a772940a61703f7c5ad21f1f994`](https://github.com/capawesome-team/capacitor-firebase/commit/e1d28962d4cb3a772940a61703f7c5ad21f1f994) ([#806](https://github.com/capawesome-team/capacitor-firebase/pull/806)): chore(deps): update the Firebase SDK to the latest version

- [`008fbaeb3e50ebf9a3323a7c4bc9f7202c4f3501`](https://github.com/capawesome-team/capacitor-firebase/commit/008fbaeb3e50ebf9a3323a7c4bc9f7202c4f3501) ([#804](https://github.com/capawesome-team/capacitor-firebase/pull/804)): feat: update Facebook Login SDK on iOS and Android to version `18.0.0`

### Minor Changes

- [`0bffff08b661c704a2e22cd024761f1b1599b791`](https://github.com/capawesome-team/capacitor-firebase/commit/0bffff08b661c704a2e22cd024761f1b1599b791) ([#795](https://github.com/capawesome-team/capacitor-firebase/pull/795)): feat: add SPM support

## 6.3.1

### Patch Changes

- [`a1aceb1`](https://github.com/capawesome-team/capacitor-firebase/commit/a1aceb13beb892627e16be3c093b56591ef05832) ([#775](https://github.com/capawesome-team/capacitor-firebase/pull/775)): fix(ios): downgrade the Facebook iOS SDK to 17.1.0

## 6.3.0

### Minor Changes

- [`b57f1ee`](https://github.com/capawesome-team/capacitor-firebase/commit/b57f1ee264f0a614e7284307402cf2293b665913) ([#751](https://github.com/capawesome-team/capacitor-firebase/pull/751)): feat: add `idTokenChange` event listener

* [`72080dd`](https://github.com/capawesome-team/capacitor-firebase/commit/72080dd8d9cb6e730fc83897b49a33f7376b9799) ([#760](https://github.com/capawesome-team/capacitor-firebase/pull/760)): feat(deps): add support for Firebase JS SDK 11

- [`069edf3`](https://github.com/capawesome-team/capacitor-firebase/commit/069edf3340780fa42758ff58ce8291fe80fa231d) ([#768](https://github.com/capawesome-team/capacitor-firebase/pull/768)): feat(ios): update Facebook iOS SDK to `17.4.0`

* [`7af2032`](https://github.com/capawesome-team/capacitor-firebase/commit/7af20327a4096215210e197f91dd6ab018b34b10) ([#741](https://github.com/capawesome-team/capacitor-firebase/pull/741)): feat: add `verifyBeforeUpdateEmail` method

## 6.2.0

### Patch Changes

- [`38fd57c`](https://github.com/capawesome-team/capacitor-firebase/commit/38fd57cd2f8b423d86f44c0df06b771e23bc3f4f) ([#723](https://github.com/capawesome-team/capacitor-firebase/pull/723)): chore(ios): update `GoogleSignIn` pod to version `7.1.0`

* [`5729328`](https://github.com/capawesome-team/capacitor-firebase/commit/5729328f31e4f604e13a4db64ab009e2e469d824) ([#726](https://github.com/capawesome-team/capacitor-firebase/pull/726)): fix(android): explicitly request Google auth token with provided scopes

- [`a780009`](https://github.com/capawesome-team/capacitor-firebase/commit/a78000908c82e4b7520ae92eb6aeb6850429c12e) ([#737](https://github.com/capawesome-team/capacitor-firebase/pull/737)): chore(ios): update Firebase pods to version `11.0`

## 6.1.0

### Minor Changes

- [`638adac`](https://github.com/capawesome-team/capacitor-firebase/commit/638adace9e89105b198efd3bf7c2d0736b005fa7) ([#657](https://github.com/capawesome-team/capacitor-firebase/pull/657)): feat: support `actionCodeSettings` in `sendEmailVerification(...)` and `sendPasswordResetEmail(...)`

* [`e2d6914`](https://github.com/capawesome-team/capacitor-firebase/commit/e2d691406fbe43af0390fb95eeaf48cf28f8f3bc) ([#625](https://github.com/capawesome-team/capacitor-firebase/pull/625)): feat: support OpenID Connect

- [`9cca701`](https://github.com/capawesome-team/capacitor-firebase/commit/9cca7016e0e46452299febff64ba5ef632c23d5e) ([#644](https://github.com/capawesome-team/capacitor-firebase/pull/644)): feat: add `revokeAccessToken(...)` method

### Patch Changes

- [`aa08e71`](https://github.com/capawesome-team/capacitor-firebase/commit/aa08e7110126a7d9ac91976ccd0037d29e83587e) ([#632](https://github.com/capawesome-team/capacitor-firebase/pull/632)): fix(android): `NullPointerException` when `getPendingAuthResult()` is called

* [`f8430f2`](https://github.com/capawesome-team/capacitor-firebase/commit/f8430f2dc4fc915e8cd39689ebc9249015c0fc64) ([#650](https://github.com/capawesome-team/capacitor-firebase/pull/650)): fix(web): `updateProfile(...)` ignored the `photoUrl`

- [`f597638`](https://github.com/capawesome-team/capacitor-firebase/commit/f597638391c41d8990e1e3d5a7fd5a897fe12337) ([#642](https://github.com/capawesome-team/capacitor-firebase/pull/642)): chore(deps): update Firebase iOS SDK to 10.25

## 6.0.0

### Major Changes

- [`4480c16`](https://github.com/capawesome-team/capacitor-firebase/commit/4480c16c6bdbcac6e393bdecafd2d37b669fdda3) ([#586](https://github.com/capawesome-team/capacitor-firebase/pull/586)): chore(deps): update Android SDKs

* [`249ba0a`](https://github.com/capawesome-team/capacitor-firebase/commit/249ba0ab9f28a9cc372c018476a0d49b85b4bb76) ([#612](https://github.com/capawesome-team/capacitor-firebase/pull/612)): chore(deps): update Firebase iOS SDK to `10.24.0`

- [`6703b9d`](https://github.com/capawesome-team/capacitor-firebase/commit/6703b9d8e2e2ee7fb1260f0eac90f02963af0944) ([#594](https://github.com/capawesome-team/capacitor-firebase/pull/594)): chore(deps): update the `firebase` dependency to `10.9.0`

* [`8ad8035`](https://github.com/capawesome-team/capacitor-firebase/commit/8ad8035747761d45254fc75e79de34bfd9fc3421): feat: update to Capacitor 6

### Minor Changes

- [`4d21118`](https://github.com/capawesome-team/capacitor-firebase/commit/4d2111872d1b08e12d7a111d0516912f5f957238) ([#572](https://github.com/capawesome-team/capacitor-firebase/pull/572)): feat(android): support dynamic Firebase config

* [`69e5768`](https://github.com/capawesome-team/capacitor-firebase/commit/69e57682ed71cb3e07aa2d982def960b10b9b320) ([#593](https://github.com/capawesome-team/capacitor-firebase/pull/593)): feat: add `fetchSignInMethodsForEmail(...)` method

### Patch Changes

- [`b91b3a4`](https://github.com/capawesome-team/capacitor-firebase/commit/b91b3a421a3ed1909d015ebcba650c2426d7ce38) ([#613](https://github.com/capawesome-team/capacitor-firebase/pull/613)): fix(web): `authStateChange` listener fires too early

## 5.4.1

### Patch Changes

- [`f0cd1f9`](https://github.com/capawesome-team/capacitor-firebase/commit/f0cd1f970ea967170153667a64acc6e350f0ee46) ([#561](https://github.com/capawesome-team/capacitor-firebase/pull/561)): fix: `authStateChange` event is not fired right after the listener is registered

## 5.4.0

### Minor Changes

- [`ed9e258`](https://github.com/capawesome-team/capacitor-firebase/commit/ed9e2589404b89546e308570e0a0bbdf859848fc) ([#546](https://github.com/capawesome-team/capacitor-firebase/pull/546)): feat(android): update `com.google.firebase:firebase-auth` to version `22.3.1`

* [`07d038a`](https://github.com/capawesome-team/capacitor-firebase/commit/07d038a12660637ca0884e5271fe434ecdd0971e) ([#522](https://github.com/capawesome-team/capacitor-firebase/pull/522)): feat(android): add `timeout` option to `signInWithPhoneNumber(…)`

### Patch Changes

- [`f18c6f0`](https://github.com/capawesome-team/capacitor-firebase/commit/f18c6f0cfd5d3d4eee458c18e49968a1f8804f80) ([#538](https://github.com/capawesome-team/capacitor-firebase/pull/538)): fix(ios): sign-in with oauth provider failed

* [`0e0bc8a`](https://github.com/capawesome-team/capacitor-firebase/commit/0e0bc8af428de0d65c69ce37d13b31eb323f3468) ([#520](https://github.com/capawesome-team/capacitor-firebase/pull/520)): fix(ios): empty verification ID on phone auth

- [`d548176`](https://github.com/capawesome-team/capacitor-firebase/commit/d54817690550394a5a094a40b89e008243aafda8) ([#512](https://github.com/capawesome-team/capacitor-firebase/pull/512)): fix: `null` values were not returned

## 5.3.0

### Patch Changes

- [`1b135c5`](https://github.com/capawesome-team/capacitor-firebase/commit/1b135c5153278ecf3110e7270f0952f41fc60fb2) ([#482](https://github.com/capawesome-team/capacitor-firebase/pull/482)): fix(ios): `displayName` was not returned on Apple sign-in

* [`65a9d0c`](https://github.com/capawesome-team/capacitor-firebase/commit/65a9d0c0eca055ef56024b76fdf0058568e7c38b): fix(ios): set correct return type for `removeAllListeners()`

## 5.2.0

### Minor Changes

- [`16a802c`](https://github.com/capawesome-team/capacitor-firebase/commit/16a802c15be9de41aef8e9947a0ad151a73a6290) ([#288](https://github.com/capawesome-team/capacitor-firebase/pull/288)): feat(web): support `signInWithPhoneNumber` and `linkWithPhoneNumber`

* [`2ea241b`](https://github.com/capawesome-team/capacitor-firebase/commit/2ea241b767960b2d29d3e5bdaa7e2a1c46d42a5b) ([#440](https://github.com/capawesome-team/capacitor-firebase/pull/440)): feat(ios): support `scopes` option for Google Sign-In

- [`f50db1c`](https://github.com/capawesome-team/capacitor-firebase/commit/f50db1c7b06ad543a1a42b43221c03656c06fe19) ([#432](https://github.com/capawesome-team/capacitor-firebase/pull/432)): feat: expose `providerData` and `metadata` property

* [`642f508`](https://github.com/capawesome-team/capacitor-firebase/commit/642f508d79a0577946757b6fb099148321e25dcb) ([#430](https://github.com/capawesome-team/capacitor-firebase/pull/430)): feat(web): add method `setPersistence`

- [`12e0052`](https://github.com/capawesome-team/capacitor-firebase/commit/12e00524a728f2544388d2eb72719bb5d01fae73) ([#442](https://github.com/capawesome-team/capacitor-firebase/pull/442)): feat: support `forceCodeForRefreshToken` for Google Sign-in

* [`f845e3c`](https://github.com/capawesome-team/capacitor-firebase/commit/f845e3c590640119f00cadb804ebac971c8f102a) ([#447](https://github.com/capawesome-team/capacitor-firebase/pull/447)): feat(android): update `com.google.firebase:firebase-auth` to version `22.1.2`

- [`36bd3f7`](https://github.com/capawesome-team/capacitor-firebase/commit/36bd3f7c4a5df19ba9e3a8f7b3347dbcc7765c70) ([#461](https://github.com/capawesome-team/capacitor-firebase/pull/461)): feat(web): add option `scheme` to `useEmulator` method

## 5.1.0

### Minor Changes

- [`98627e6`](https://github.com/capawesome-team/capacitor-firebase/commit/98627e60aeb669ce04641cf9bec3490e52ae27c0) ([#403](https://github.com/capawesome-team/capacitor-firebase/pull/403)): feat: support Firebase JS SDK 10

## 5.0.1

## 5.0.0

### Major Changes

- [`fe89573`](https://github.com/capawesome-team/capacitor-firebase/commit/fe89573f7c02c12d9f82c8531b3a513e32a21602) ([#357](https://github.com/capawesome-team/capacitor-firebase/pull/357)): refactor(android)!: use `getMessage` instead of `getLocalizedMessage`

* [`9711b58`](https://github.com/capawesome-team/capacitor-firebase/commit/9711b58f077fec08c33c951e685ecf7346258cba) ([#355](https://github.com/capawesome-team/capacitor-firebase/pull/355)): feat!: update to Capacitor 5

- [`b98f476`](https://github.com/capawesome-team/capacitor-firebase/commit/b98f4764623f9edabf3ba9e7e03ae63880103241) ([#366](https://github.com/capawesome-team/capacitor-firebase/pull/366)): feat!: update native SDKs

* [`41cf39f`](https://github.com/capawesome-team/capacitor-firebase/commit/41cf39f8a75638e056590f0ac5476cb840a0a219) ([#358](https://github.com/capawesome-team/capacitor-firebase/pull/358)): refactor!: remove deprecated params

### Minor Changes

- [`75e6fd1`](https://github.com/capawesome-team/capacitor-firebase/commit/75e6fd15eff8356106966f5040db9628877688b5) ([#374](https://github.com/capawesome-team/capacitor-firebase/pull/374)): feat(android): support Android 13+ notification permission

* [`3c8b54f`](https://github.com/capawesome-team/capacitor-firebase/commit/3c8b54fca109229490402bc2a4a1a980d53cb927) ([#372](https://github.com/capawesome-team/capacitor-firebase/pull/372)): feat: provide error code

- [`6951f3b`](https://github.com/capawesome-team/capacitor-firebase/commit/6951f3b4468df433655b69b3ab6b9c275f9a27f4) ([#368](https://github.com/capawesome-team/capacitor-firebase/pull/368)): feat(ios): pass `fullName` (Apple) to Firebase iOS SDK

### Patch Changes

- [`ea4ad06`](https://github.com/capawesome-team/capacitor-firebase/commit/ea4ad06f8f28efc4763fcf119076b9bb10708c76) ([#344](https://github.com/capawesome-team/capacitor-firebase/pull/344)): fix: improve error logging

## 1.4.0

### Patch Changes

- [`2d51ffc`](https://github.com/capawesome-team/capacitor-firebase/commit/2d51ffc13bc2a93c9170172ebd7c5cc4e28ba1cf) ([#305](https://github.com/capawesome-team/capacitor-firebase/pull/305)): fix(android): `NullPointerException` on Google Sign-In

## 1.3.0

### Minor Changes

- [`8b27765`](https://github.com/capawesome-team/capacitor-firebase/commit/8b277658ae511fcfd03de9ba35ff291434641ae9) ([#285](https://github.com/capawesome-team/capacitor-firebase/pull/285)): feat: add `reload` method (by @trancee)

* [`9024eef`](https://github.com/capawesome-team/capacitor-firebase/commit/9024eef856dbd25b2b6459e4b6bcee104ca89755) ([#238](https://github.com/capawesome-team/capacitor-firebase/pull/238)): feat(web): support sign-in with redirect

- [`fcb0f25`](https://github.com/capawesome-team/capacitor-firebase/commit/fcb0f2586ec89c6902488a5f4f183114fc15556b) ([#235](https://github.com/capawesome-team/capacitor-firebase/pull/235)): feat(ios): support Game Center Sign-In

* [`57a7497`](https://github.com/capawesome-team/capacitor-firebase/commit/57a74971cd8daf2175f09b780dc40d11872cc8f5) ([#273](https://github.com/capawesome-team/capacitor-firebase/pull/273)): feat(android): resend sms verification code

- [`5665835`](https://github.com/capawesome-team/capacitor-firebase/commit/566583561a10f803002639b7b477c6d00cf8dedf) ([#265](https://github.com/capawesome-team/capacitor-firebase/pull/265)): feat: update all native SDKs

* [`4c00b61`](https://github.com/capawesome-team/capacitor-firebase/commit/4c00b6158282d3061337b2f007b344a89cadfed0) ([#272](https://github.com/capawesome-team/capacitor-firebase/pull/272)): feat(android): provide the auto-retrieved SMS verification code

- [`46864df`](https://github.com/capawesome-team/capacitor-firebase/commit/46864dfc7d5de654321dcdaf3a2f3f36949d86db) ([#282](https://github.com/capawesome-team/capacitor-firebase/pull/282)): feat: add `deleteUser` method (by @trancee)

* [`d31f96f`](https://github.com/capawesome-team/capacitor-firebase/commit/d31f96f7f6f4637287a43cf006523b63af9bdb20) ([#277](https://github.com/capawesome-team/capacitor-firebase/pull/277)): feat: add `updateProfile` method (by @trancee)

### Patch Changes

- [`5c1b40b`](https://github.com/capawesome-team/capacitor-firebase/commit/5c1b40b1c840df4fa43b60d38fde8d88cc21d993) ([#246](https://github.com/capawesome-team/capacitor-firebase/pull/246)): fix(android): update Facebook Login SDK

## 1.2.0

### Minor Changes

- [`29ac6cc`](https://github.com/capawesome-team/capacitor-firebase/commit/29ac6cc792ee4b014510cc631a754e4a2f46aa1a) ([#213](https://github.com/capawesome-team/capacitor-firebase/pull/213)): feat(ios): return `authorizationCode` on Apple Sign-In

### Patch Changes

- [`57ae209`](https://github.com/capawesome-team/capacitor-firebase/commit/57ae20929918bab6915536843109424a80495b42) ([#214](https://github.com/capawesome-team/capacitor-firebase/pull/214)): fix(ios): `getConfigValue` is deprecated

## 1.1.0

### Minor Changes

- [`ad7c25b`](https://github.com/capawesome-team/capacitor-firebase/commit/ad7c25b906860028a0bf832f6d3f8d2b7ef5f114) ([#172](https://github.com/capawesome-team/capacitor-firebase/pull/172)): feat: support Email Link Authentication (by @trancee)

* [`e06605d`](https://github.com/capawesome-team/capacitor-firebase/commit/e06605dc113b4be051275f17439afc62131ab52f) ([#181](https://github.com/capawesome-team/capacitor-firebase/pull/181)): feat: add `tenantId` support

- [`590545d`](https://github.com/capawesome-team/capacitor-firebase/commit/590545db537a7f0f327217bc08e3343681d693b0) ([#194](https://github.com/capawesome-team/capacitor-firebase/pull/194)): feat: overwrite `skipNativeAuth` configuration option

* [`39830a1`](https://github.com/capawesome-team/capacitor-firebase/commit/39830a1a25263798c357eacff5dc4066a7ca2502) ([#176](https://github.com/capawesome-team/capacitor-firebase/pull/176)): feat: add Sign-In Anonymously (by @trancee)

### Patch Changes

- [`cf0d83d`](https://github.com/capawesome-team/capacitor-firebase/commit/cf0d83dc59100555055fee95f098ece839ed76ab) ([#192](https://github.com/capawesome-team/capacitor-firebase/pull/192)): fix(ios): `displayName` is missing when signing in with Apple using `skipNativeAuth`

* [`c1fb022`](https://github.com/capawesome-team/capacitor-firebase/commit/c1fb0220a4e633c2606c5a55daad164bf154188a) ([#196](https://github.com/capawesome-team/capacitor-firebase/pull/196)): fix(android): `serverAuthCode` is null on Play Games Sign-In

- [`eeeecae`](https://github.com/capawesome-team/capacitor-firebase/commit/eeeecaeb8a463bf51bcd535d2be488e554e23a7d) ([#186](https://github.com/capawesome-team/capacitor-firebase/pull/186)): fix: retain `authStateChangeEvent` until consumed on Android and iOS

## 1.0.0

### Major Changes

- [`83debcf`](https://github.com/capawesome-team/capacitor-firebase/commit/83debcf02500c6a9ecb363eb30b918ace7b416a5) ([#168](https://github.com/capawesome-team/capacitor-firebase/pull/168)): feat!: update to Capacitor 4 (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase#breaking-changes))

### Minor Changes

- [`20448e7`](https://github.com/capawesome-team/capacitor-firebase/commit/20448e7beb9c401ac2d36436035b33169105f0e4) ([#151](https://github.com/capawesome-team/capacitor-firebase/pull/151)): fix!: no more providers are loaded by default (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/authentication/BREAKING.md))

## 0.5.1

### Patch Changes

- [`e3ab129`](https://github.com/capawesome-team/capacitor-firebase/commit/e3ab1295b5d4a1cde0d7345a9b8e6552b1be7a5c) ([#157](https://github.com/capawesome-team/capacitor-firebase/pull/157)): fix(web): `customParameters` is not applied

* [`4a0e4df`](https://github.com/capawesome-team/capacitor-firebase/commit/4a0e4df7275dfa080d09ac4b3fa9e43448158f9f) ([#147](https://github.com/capawesome-team/capacitor-firebase/pull/147)): fix(android): `NullPointerException`

- [`2165073`](https://github.com/capawesome-team/capacitor-firebase/commit/2165073ec68d29706dd6bec19a04540b9aaaee38) ([#154](https://github.com/capawesome-team/capacitor-firebase/pull/154)): feat: expose `AdditionalUserInfo`

* [`c8543f6`](https://github.com/capawesome-team/capacitor-firebase/commit/c8543f6985983f9a96dc6d435429af20841c539b) ([#149](https://github.com/capawesome-team/capacitor-firebase/pull/149)): fix(android): catch all native errors and pass to the webview

## 0.5.0

### Minor Changes

- [`e72bb95`](https://github.com/capawesome-team/capacitor-firebase/commit/e72bb9526ff7a18092dbe53bac8fb03eec314be4): feat(ios)!: update Facebook iOS SDK to `13.2.0` (**BREAKING CHANGES**: see [`BREAKING.md`](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication/BREAKING.md))

## 0.3.1

### Patch Changes

- [`5da5fbf`](https://github.com/robingenz/capacitor-firebase/commit/5da5fbfaec6305d06f6909261cf46546331414fa) ([#107](https://github.com/robingenz/capacitor-firebase/pull/107)): fix(ios): provide access token for Twitter

* [`e4a4787`](https://github.com/robingenz/capacitor-firebase/commit/e4a47873adab9ceb6dd1800c8bfcf41f8060ab4e) ([#80](https://github.com/robingenz/capacitor-firebase/pull/80)): feat: support OAuth 2.0 scopes

- [`b7e1e6e`](https://github.com/robingenz/capacitor-firebase/commit/b7e1e6eb74986577082f574e1bcc05500283f68f) ([#98](https://github.com/robingenz/capacitor-firebase/pull/98)): feat(android): provide access token for Google

* [`35d4407`](https://github.com/robingenz/capacitor-firebase/commit/35d44079258e5abdd7c631e2ca801b32544173d3) ([#95](https://github.com/robingenz/capacitor-firebase/pull/95)): chore(deps): update native dependencies

## 0.3.0

### Patch Changes

- [`935744d`](https://github.com/robingenz/capacitor-firebase/commit/935744df7c0a6703606048db75e71d2b00132c57) ([#84](https://github.com/robingenz/capacitor-firebase/pull/84)): fix(web): apply `forceRefresh` option in the `getIdToken` method

## 0.2.2

### Patch Changes

- [`8da4212`](https://github.com/robingenz/capacitor-firebase/commit/8da42124fa4ea1656e6db247952cb84718e60e31) ([#59](https://github.com/robingenz/capacitor-firebase/pull/59)): feat: password authentication

* [`412e357`](https://github.com/robingenz/capacitor-firebase/commit/412e35796e3fd60167318785e4d06a07dee31dfe) ([#71](https://github.com/robingenz/capacitor-firebase/pull/71)): fix(ios): `removeAllListeners` method not found

- [`5648977`](https://github.com/robingenz/capacitor-firebase/commit/564897735718a9b5e559532c59c6a3c1e734e10f) ([#79](https://github.com/robingenz/capacitor-firebase/pull/79)): fix: `getIdToken` causes app crash if no user is signed in

## 0.2.1

### Patch Changes

- [`5c0f381`](https://github.com/robingenz/capacitor-firebase/commit/5c0f38164514dd38212cae8c4c7f28cfb8905416) ([#55](https://github.com/robingenz/capacitor-firebase/pull/55)): feat: provide access tokens for Google and Facebook

* [`243011c`](https://github.com/robingenz/capacitor-firebase/commit/243011cd2ef6960c74800c6539eb735bcf15fc8b) ([#58](https://github.com/robingenz/capacitor-firebase/pull/58)): fix: `accessToken` was returned as `idToken`

## 0.2.0

### Minor Changes

- [`ca9f3df`](https://github.com/robingenz/capacitor-firebase/commit/ca9f3df36e4d6e2446e7d70a1a8612d8f4941359) ([#22](https://github.com/robingenz/capacitor-firebase/pull/22)): feat: support Firebase Emulator

## 0.1.1

### Patch Changes

- [`51fd609`](https://github.com/robingenz/capacitor-firebase/commit/51fd6092d0e47242f797be9209cc7f33ccc39e93) ([#17](https://github.com/robingenz/capacitor-firebase/pull/17)): fix(android): build error

## 0.1.0

### Minor Changes

- [`be27343`](https://github.com/robingenz/capacitor-firebase/commit/be273433922cf71e55784d580fe0af4f95576c3c) ([#16](https://github.com/robingenz/capacitor-firebase/pull/16)): Initial release 🎉
