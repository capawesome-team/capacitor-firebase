# Third-Party SDKs

This app uses the following SDKs, among others:

| Provider   | Android                                         | iOS                             | Web        |
| ---------- | ----------------------------------------------- | ------------------------------- | ---------- |
| Firebase   | `com.google.firebase:firebase-auth`             | `FirebaseAuth`                  | `firebase` |
| Google     | `com.google.android.gms:play-services-auth`     | `GoogleSignIn`                  | -          |
| Facebook   | `com.facebook.android:facebook-login`           | `FBSDKCoreKit`, `FBSDKLoginKit` | -          |
| Play Games | `com.google.android.gms:play-services-games-v2` | -                               | -          |

## Facebook SDK

Facebook collects various data with the Facebook Login SDK. 
[Here](https://www.facebook.com/business/m/one-sheeters/gdpr-developer-faqs) you can find more information about this, including how to disable app event logging.

From version 19 on, the Facebook SDK for Android also sends the screen title, the app link URL and sampled information about the layout of your app screens.
The [changelog](https://github.com/facebook/facebook-android-sdk/blob/main/CHANGELOG.md) of the SDK shows how to turn this off.

## Play Games Services SDK

The Play Games Services SDK is only part of your app if you set the `rgcfaIncludePlayGames` variable. It signs the player in when your app starts.
See [Set up authentication using Play Games Sign-In](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/authentication/docs/setup-play-games.md) for more information.
