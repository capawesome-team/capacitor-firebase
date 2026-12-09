# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)
- [Version 5.x.x](#version-5xx)
- [Version 1.x.x](#version-1xx)
- [Version 0.4.x](#version-04x)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

For each of the pods `CapacitorFirebaseAuthentication/Google` and `CapacitorFirebaseAuthentication/Facebook` in your `Podfile`, enable the package trait with the same name (`Google`, `Facebook`), see [Google and Facebook SDK with Swift Package Manager](#google-and-facebook-sdk-with-swift-package-manager).

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/authentication` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Android Dependencies

- On Android, the `androidxCredentialsVersion` variable has been updated to `1.6.0`.
- On Android, the `androidxCredentialsPlayServicesAuthVersion` variable has been updated to `1.6.0`.

Version `22.0.0` of `play-services-auth` no longer contains the legacy Google Sign-In API. If another library in your app still uses this API, set version `21.6.0` of `com.google.android.gms:play-services-auth` in your app's `android/app/build.gradle` file, as shown under [Android Gradle variables](#android-gradle-variables).

If you followed the Google setup guide of an earlier version, your `variables.gradle` file sets `androidxCredentialsVersion = '1.3.0'`. Remove this line, so that both Credential Manager libraries use the same version.

Version `1.6.0` of the `androidx.credentials:credentials` library adds the `USE_BIOMETRIC` and `USE_FINGERPRINT` permissions to the manifest of your app. This affects apps that set the `rgcfaIncludeGoogle` variable. Android grants both permissions without a prompt.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. The Google Sign-In SDK has been updated to version `10.1.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

This paragraph affects apps that enable the `Facebook` package trait. The Facebook SDK is now limited to version `18.0.x`, and Swift Package Manager resolves version `18.0.3`. Versions `18.1.0` to `19.0.1` of the Facebook SDK can stop an app from starting on iOS versions before iOS 26 after an App Store update, see the [changelog](https://github.com/facebook/facebook-ios-sdk/blob/main/CHANGELOG.md) of the Facebook SDK. Check these two cases:

- If your app already uses version `18.1.0` or `18.1.1` of the Facebook SDK, it goes back to version `18.0.3` and loses the changes and fixes of these versions, for example Limited Login Refresh.
- If your app or another package needs a newer version of the Facebook SDK, the packages cannot be resolved.

### `linkWithPhoneNumber` without a signed in user

On Android and iOS, `linkWithPhoneNumber` now rejects with `No user is signed in.` if no user is signed in on the native layer. No verification code is sent in this case.

Before, the call resolved and the code was sent. The error only came later, from `confirmVerificationCode` or the `phoneVerificationFailed` listener.

If your app uses the `skipNativeAuth` configuration option, no user is signed in on the native layer. Start the verification with `signInWithPhoneNumber` instead.

### Provider link methods without a signed in user

A provider link method such as `linkWithGoogle` or `linkWithGithub` now rejects with `No user is signed in.` before the provider flow opens if no user is signed in on the native layer. This applies to all provider link methods on iOS and to `linkWithFacebook`, `linkWithGoogle` and `linkWithPlayGames` on Android. The other provider link methods on Android already did this, and so did the Web.

Before, the sign-in page or sheet of the provider opened first, and the call only rejected with this error after the user had finished the flow.

A link call that starts while a sign-in is still running is now rejected as well. Wait until the sign-in has finished before you call a link method.

### `confirmVerificationCode` with more than one verification

On Android and iOS, `confirmVerificationCode` now does what the call that started the verification asked for. A code from `signInWithPhoneNumber` signs in with the `skipNativeAuth` option of that call, and a code from `linkWithPhoneNumber` links. The plugin finds the verification by its `verificationId`.

Before, it followed the last `signInWithPhoneNumber` or `linkWithPhoneNumber` call, also if that call started another verification or failed.

On Android, a second call for the same phone number within the `timeout` of the first call starts no new verification, unless `resendCode` is set. The code then follows the first call.

### `confirmVerificationCode` and the `skipNativeAuth` configuration option

On Android and iOS, `confirmVerificationCode` now follows the `skipNativeAuth` configuration option for a `verificationId` that the plugin does not know. This is the case after an app restart, because the plugin does not keep a verification across a restart. So the code signs in, also if the verification was started with `linkWithPhoneNumber`, and the `skipNativeAuth` option of the call before the restart is not kept.

Before, the confirm followed the last `signInWithPhoneNumber` or `linkWithPhoneNumber` call since the restart. Without such a call, the user was signed in on the native layer, also with `skipNativeAuth` set to `true`.

### `skipNativeAuth` with web page providers and Game Center on iOS

On iOS, `signInWithGithub`, `signInWithMicrosoft`, `signInWithOpenIdConnect`, `signInWithTwitter`, `signInWithYahoo` and `signInWithGameCenter` no longer follow the `skipNativeAuth` option. They now always sign the user in on the native layer, as the web page providers already do on Android.

Before, such a call with `skipNativeAuth` resolved without a user. The `credential` of the result held no tokens, so your app could not use it to sign in with the Firebase JavaScript SDK.

Now, such a call signs the user in on the native layer and returns the `user`. This also triggers the `authStateChange` and `idTokenChange` listeners. Call `signOut()` to sign this user out again. If you pass `skipNativeAuth: false` to one of these methods, you can remove it.

The option still works with `signInWithApple`, `signInWithFacebook`, `signInWithGoogle` and `signInWithPhoneNumber`.

### `skipNativeAuth` option of the call with anonymous and email sign-in on iOS

On iOS, `signInAnonymously`, `signInWithEmailAndPassword` and `signInWithEmailLink` now follow the `skipNativeAuth` option of the call, as on Android. If the call does not set the option, the configuration value is used.

Before, these methods only read the configuration value on iOS.

These methods cannot be used with `skipNativeAuth` and reject if the option is on. So two cases change on iOS:

- A call with `skipNativeAuth: true` now rejects, also if the configuration option is off. Before, it signed the user in on the native layer.
- A call with `skipNativeAuth: false` now signs the user in on the native layer, also if the configuration option is on. Before, it rejected.

### `useCredentialManager` option

This affects apps that pass the `useCredentialManager` option to `signInWithGoogle(...)` or `linkWithGoogle(...)`.

The `useCredentialManager` option has been removed. With the value `false`, it selected the legacy Google Sign-In API, and Google removed this API from version `22.0.0` of the `play-services-auth` library. The plugin now always uses the Credential Manager API to sign in with Google on Android. Remove the option from your calls:

```diff
- await FirebaseAuthentication.signInWithGoogle({ useCredentialManager: false });
+ await FirebaseAuthentication.signInWithGoogle();
```

For apps that set the option to `false`, the sign-in changes in these points:

- The user sees the sign-in sheet of Credential Manager instead of the account dialog of the legacy API.
- The result only contains an `accessToken` and a `serverAuthCode` if you pass the `scopes` option. They are issued for the scopes that you pass. The legacy API always returned both.
- With the `scopes` option, the user confirms the access on a second screen after the sign-in sheet. If the user closes that screen, the call is rejected.
- If no credential is available, the call is rejected with the error code `CREDENTIAL_NOT_AVAILABLE`.

### Play Games sign-in on Android

This affects apps that call `signInWithPlayGames(...)` or `linkWithPlayGames(...)`.

The plugin now uses the Play Games Services v2 SDK to sign in with Play Games. Before, it used the legacy Google Sign-In API, and Google removed this API from version `22.0.0` of the `play-services-auth` library.

Update your app as follows:

1. Set the `rgcfaIncludePlayGames` variable to `true` in your `variables.gradle` file. Without it, the Play Games SDK is not part of your app, and the app crashes when it uses Play Games sign-in. The `rgcfaIncludeGoogle` variable is no longer needed for Play Games.
2. Add your Play Games Services project ID to your app, as described in [Set up authentication using Play Games Sign-In](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/authentication/docs/setup-play-games.md).

The behavior changes in these points:

- The Play Games Services v2 SDK signs the player in when your app starts, before your app calls the plugin. A player without a Play Games profile is asked to create one at that moment. The setup guide shows how to turn this prompt off.
- If the sign-in does not complete, the call is rejected with the error code `SIGN_IN_CANCELED`. The SDK gives no reason. So this is also the result if the sign-in fails, for example without a network connection or with a wrong setup.
- The `credential` of the result no longer contains an `idToken`. The `serverAuthCode` is still returned.
- The `scopes` option is ignored. The `serverAuthCode` is only issued for the default scopes of Play Games. Before, the plugin always requested the email address and an ID token. If your backend exchanges the `serverAuthCode`, it no longer gets them.
- `signOut()` no longer signs the player out of Play Games. The Play Games Services v2 SDK has no sign-out. The player manages the account in the system settings.
- If Android ends your app while the sign-in is open, the sign-in is no longer finished after the restart, and the user starts it again. Before, the result could still arrive after the restart, through the `appRestoredResult` listener of the `@capacitor/app` plugin.

### Error code for the password reset limit on iOS

On iOS, `sendPasswordResetEmail` now rejects with the error code `auth/too-many-requests` when the limit for password reset emails is reached, as on Android and Web.

Before, the error code was `auth/internal-error`.

### Error code for the password policy

On Android and iOS, a call that sets a password, for example `createUserWithEmailAndPassword` or `updatePassword`, now rejects with the error code `auth/password-does-not-meet-requirements` if the password does not meet the password policy of your Firebase project. The Web has always returned this code. Before, neither Android nor iOS returned it. On Android, the error message changed as well.

### `authDomain` configuration option

The `authDomain` configuration option is now applied on Android and iOS. Before, the option was ignored and the default domain of the Firebase project was used.

If your Capacitor configuration contains `authDomain`, the sign-in pages of the web based providers (for example GitHub, Microsoft, Twitter, Yahoo and OpenID Connect) now open on that domain. Check the value before you upgrade:

- It must be the host name without a scheme, for example `auth.example.com`.
- It must be an authorized domain of your Firebase project and be set up as a custom auth domain.

Remove the option if you want to keep the default domain.

### Canceled sign-in and link flows

If the user cancels a sign-in or link flow, the call now rejects with the new error code `SIGN_IN_CANCELED` (`ErrorCode.SignInCanceled`) and the message `The user canceled the sign-in flow.` on every platform. Before, the error code and the message depended on the platform and the provider:

| Platform | Provider                                                 | Error code before           |
| -------- | -------------------------------------------------------- | --------------------------- |
| Android  | Apple, GitHub, Microsoft, Twitter, Yahoo, OpenID Connect | `auth/web-context-canceled` |
| Android  | Facebook, Google, Play Games                             | none                        |
| iOS      | GitHub, Microsoft, Twitter, Yahoo, OpenID Connect        | `auth/popup-closed-by-user` |
| iOS      | Apple, Facebook, Game Center, Google                     | none                        |
| Web      | Every provider in popup mode                             | `auth/popup-closed-by-user` |

```typescript
try {
  await FirebaseAuthentication.signInWithGithub();
} catch (error) {
  // Before on Android: 'auth/web-context-canceled'
  // Before on iOS and Web: 'auth/popup-closed-by-user'
  // Now on all platforms: 'SIGN_IN_CANCELED'
  console.log(error.code);
}
```

Check code that compares the error code or the error message of a canceled flow.

The following changes belong to it:

- On Android and iOS, the `phoneVerificationFailed` listener reports a closed reCAPTCHA page with the new code and message. Before, the code was `auth/web-context-canceled` on Android and `auth/popup-closed-by-user` on iOS.
- On Android, `getPendingAuthResult` rejects with the new code and message if the pending flow was canceled.
- On Web, the error of a canceled flow is no longer a `FirebaseError`.
- On iOS, a Facebook sign-in that returns no token is no longer reported as canceled. It rejects with the message `Facebook did not return a token.`
- On Android, a Google consent screen that could not be opened is no longer reported as canceled. It rejects with the message `The consent screen could not be opened.`
- On Android and Web, a flow that the user cancels on the page of the provider rejects with the new code and message as well. Before, the code was `auth/user-cancelled`.

### Google and Facebook SDK with Swift Package Manager

On iOS with Swift Package Manager, the GoogleSignIn and Facebook SDKs are no longer included by default. Before, both were included unless you listed other package traits. Android has always worked this way.

If your app uses `signInWithGoogle`, `linkWithGoogle`, `signInWithFacebook` or `linkWithFacebook`, enable the package trait of the provider in your `capacitor.config.json` (or `capacitor.config.ts`):

```json
{
  "experimental": {
    "ios": {
      "spm": {
        "swiftToolsVersion": "6.1",
        "packageTraits": {
          "@capacitor-firebase/authentication": ["Google", "Facebook"]
        }
      }
    }
  }
}
```

The example includes both SDKs. List only the traits that you need. Package traits require the `swiftToolsVersion` from the example. Run `npx cap sync` after the change.

Without the trait, the method rejects with an error that says the SDK is not included in this build. If your `AppDelegate.swift` imports the Facebook SDK, as described in the setup guide, the build fails instead until you enable the `Facebook` trait.

The `Lite` package trait was removed, because no SDK is included by default. Remove `Lite` from your configuration, otherwise the build fails.

### Devices that cannot run the sign-in flow on Android

On Android, the following calls now reject with the error code `UNAVAILABLE` if the device cannot run the sign-in flow. Before, they rejected without an error code.

- `signInWithApple`, `signInWithGithub`, `signInWithMicrosoft`, `signInWithOpenIdConnect`, `signInWithTwitter`, `signInWithYahoo` and their link methods, if no browser is installed. Before, the message was `No browser is available to complete the sign-in flow.`
- `signInWithGoogle` and `linkWithGoogle`, if Credential Manager reports that the device does not support it (`GetCredentialUnsupportedException`).
- `signInWithPlayGames` and `linkWithPlayGames`, if Google Play services are missing, too old, disabled or invalid on the device, or if the installed version lacks a feature that Play Games needs.

If your app checks the error message for one of these cases, check for `UNAVAILABLE` instead.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `firebaseAuthVersion` (`com.google.firebase:firebase-auth`)
- `playServicesAuthVersion` (`com.google.android.gms:play-services-auth`)
- `playServicesGamesV2Version` (`com.google.android.gms:play-services-games-v2`)
- `facebookLoginVersion` (`com.facebook.android:facebook-login`)
- `librariesIdentityGoogleidVersion` (`com.google.android.libraries.identity.googleid:googleid`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-auth') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### `ActionCodeSettings` interface

The `dynamicLinkDomain` property in `ActionCodeSettings` has been replaced with `linkDomain`.

### Error codes

The following methods now correctly return `UNIMPLEMENTED` instead of generic error messages when called on platforms where they are not implemented:

- On **Web**: `getPendingAuthResult()`, `linkWithGameCenter(...)`, `linkWithPlayGames(...)`, `signInWithPlayGames()`, `signInWithGameCenter()`, `requestAppTrackingTransparencyPermission()`, and `checkAppTrackingTransparencyPermission()` now return `UNIMPLEMENTED`.
- On **Android**: `getRedirectResult()`, `setPersistence(...)`, `signInWithGameCenter()`, `requestAppTrackingTransparencyPermission()`, and `checkAppTrackingTransparencyPermission()` now return `UNIMPLEMENTED`.
- On **iOS**: `getPendingAuthResult()`, `getRedirectResult()`, `linkWithPlayGames(...)`, `setPersistence(...)`, and `signInWithPlayGames()` now return `UNIMPLEMENTED`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

### iOS Dependencies

The Google Sign-In SDK has been updated to version `9.0.0`.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `facebookLoginVersion` variable has been updated to `18.0.0`.
- On Android, the `firebaseAuthVersion` variable has been updated to `23.1.0`.
- On Android, the `playServicesAuthVersion` variable has been updated to `20.7.0`.

### Google Sign-In

On **Android**, the `accessToken` and `serverAuthCode` are now only requested when the `scopes` option is set.

### Error codes

Error codes are now prefixed with `auth/` to be consistent with the Firebase Web SDK.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseAuthVersion` variable has been updated to `22.3.1`.
- On Android, the `playServicesAuthVersion` variable has been updated to `21.0.0`.
- On Android, the `facebookLoginVersion` variable has been updated to `16.3.0`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/authentication@1.4.0
```

### Error handling

Errors generated by the Firebase SDK now contain a `code` property.
This can be used to identify the specific Firebase Authentication error.

```ts
try {
  const result = await FirebaseAuthentication.signInWithEmailAndPassword({
    email: 'mail@example.com',
    password: '1234',
  });
  console.log(result.user);
} catch (error) {
  if (error.code === 'wrong-password') {
    alert('The password is invalid or the user does not have a password.');
  }
}
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

### Phone Number Sign-In

Deprecated parameters were removed from the API for Phone Number Sign-In and a new method `confirmVerificationCode(...)` was added.

**Before**:

```ts
import { FirebaseAuthentication } from '@capacitor-firebase/authentication';

const signInWithPhoneNumber = async () => {
  const { verificationId } = await FirebaseAuthentication.signInWithPhoneNumber(
    {
      phoneNumber: '123456789',
    },
  );
  const verificationCode = window.prompt(
    'Please enter the verification code that was sent to your mobile device.',
  );
  const result = await FirebaseAuthentication.signInWithPhoneNumber({
    verificationId,
    verificationCode,
  });
  return result.user;
};
```

**Now**:

```ts
import { FirebaseAuthentication } from '@capacitor-firebase/authentication';

const signInWithPhoneNumber = async () => {
  return new Promise(async resolve => {
    // Attach `phoneCodeSent` listener to be notified as soon as the SMS is sent
    await FirebaseAuthentication.addListener('phoneCodeSent', async event => {
      // Ask the user for the SMS code
      const verificationCode = window.prompt(
        'Please enter the verification code that was sent to your mobile device.',
      );
      // Confirm the verification code
      const result = await FirebaseAuthentication.confirmVerificationCode({
        verificationId: event.verificationId,
        verificationCode,
      });
      resolve(result.user);
    });
    // Attach `phoneVerificationCompleted` listener to be notified if phone verification could be finished automatically
    await FirebaseAuthentication.addListener(
      'phoneVerificationCompleted',
      async event => {
        resolve(event.result.user);
      },
    );
    // Start sign in with phone number and send the SMS
    await FirebaseAuthentication.signInWithPhoneNumber({
      phoneNumber: '123456789',
    });
  });
};
```

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/authentication@0.5.1
```

### `providers` configuration option

Using the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) option you can select which providers (Google, Facebook, ...) should be loaded by the plugin.  
Previously, all providers were loaded by default.  
From now on, _no providers will be loaded by default_.  
Please set the `providers` configuration option and specify all providers you use.

**Example** (`capacitor.config.ts`):

```ts
/// <reference types="@capacitor-firebase/authentication" />

import { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  plugins: {
    FirebaseAuthentication: {
      skipNativeAuth: false,
      providers: ['apple.com', 'facebook.com'],
    },
  },
};

export default config;
```

### Facebook Sign-In

⚠️ You may encounter the following error with Gradle lint: `Class referenced in the manifest, com.facebook.FacebookActivity, was not found in the project or the libraries [MissingClass]`.  
Check out this comment in that case: [issues/117#issuecomment-1208612107](https://github.com/capawesome-team/capacitor-firebase/issues/117#issuecomment-1208612107).

## Version 0.4.x

Add the following `string` element to `android/app/src/main/res/values/strings.xml` after the `resources` element:

```diff
<string name="facebook_app_id">[APP_ID]</string>
<string name="fb_login_protocol_scheme">fb[APP_ID]</string>
+ <string name="facebook_client_token">[CLIENT_TOKEN]</string>
```

Add the following `meta-data` element to `android/app/src/main/AndroidManifest.xml` inside the `application` element:

```diff
<meta-data
   android:name="com.facebook.sdk.ApplicationId"
   android:value="@string/facebook_app_id"/>

+<meta-data
+   android:name="com.facebook.sdk.ClientToken"
+   android:value="@string/facebook_client_token"/>
```
