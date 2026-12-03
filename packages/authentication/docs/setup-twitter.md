# Set up authentication using Twitter Sign-In

## Android

1. Add `twitter.com` to the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) array.
1. See [Before you begin](https://firebase.google.com/docs/auth/android/twitter-login#before_you_begin) and follow the instructions to configure sign-in with Twitter correctly.  
   **Attention**: Skip step 6. The dependency for the Firebase Authentication Android library is already declared by the plugin.

## iOS

1. Add `twitter.com` to the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) array.
1. See [Before you begin](https://firebase.google.com/docs/auth/ios/twitter-login#before_you_begin) and follow the instructions to configure and enable sign-in with Twitter correctly.  
   **Attention**: Skip the steps that add the Firebase SDK. The plugin already adds `FirebaseAuth`.
1. Add custom URL schemes to your Xcode project:
   1. Open your project configuration.
      Select your app from the **TARGETS** section, then select the **Info** tab, and expand the **URL Types** section.
   1. Click the **+** button, and add a URL scheme for your reversed client ID.
      You find this value in your `GoogleService-Info.plist` configuration file.
      Look for the `REVERSED_CLIENT_ID` key and paste the value of that key into the **URL Schemes** box on the configuration page.
      Leave the other fields blank.

## Web

1. See [Before you begin](https://firebase.google.com/docs/auth/web/twitter-login#before_you_begin) and follow the instructions to configure and enable sign-in with Twitter correctly.
