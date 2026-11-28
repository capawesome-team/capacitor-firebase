# Set up authentication using Google Sign-In

## Android

1. Add `google.com` to the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) array.
1. Add the following project variable to your `variables.gradle` file (usually `android/variables.gradle`):
   ```diff
   ext {
   +    rgcfaIncludeGoogle = true
   +    androidxCredentialsVersion = '1.3.0'
   }
   ```
   Run [`npx cap update`](https://capacitorjs.com/docs/cli/update) to update the native plugins and dependencies.
1. Specify your app's SHA-1 fingerprint from the [Settings page](https://console.firebase.google.com/project/_/settings/general/) of the Firebase console.
   Refer to [Authenticating Your Client](https://developers.google.com/android/guides/client-auth) for details on how to get your app's SHA-1 fingerprint.

   **Attention**: If you distribute your app via Google Play, [Play App Signing](https://developer.android.com/studio/publish/app-signing#app-signing-google-play) re-signs your app with a different certificate than your upload key.
   You must therefore also add the SHA-1 fingerprint of the **app signing key certificate**, which you find on the **App signing** page of the [Play Console](https://play.google.com/console), and download the updated `google-services.json` file afterwards.
   Otherwise, sign-in only works for locally signed builds and fails for builds installed from Google Play.
1. Enable Google Sign-In in the Firebase console:
   1. Open the **Auth** section in the [Firebase console](https://console.firebase.google.com/).
   1. Open the **Sign-in method** tab and enable **Google** Sign In.

## iOS

1. Add `google.com` to the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) array.
1. If you are using **CocoaPods** for your iOS project, add the `CapacitorFirebaseAuthentication/Google` pod to your `Podfile` (usually `ios/App/Podfile`):

   ```diff
   target 'App' do
     capacitor_pods
     # Add your Pods here
   +  pod 'CapacitorFirebaseAuthentication/Google', :path => '../../node_modules/@capacitor-firebase/authentication'
   end
   ```

   **Attention**: Do not add the pod in the section `def capacitor_pods`, but under the comment `# Add your Pods here` ([example](https://github.com/robingenz/capacitor-firebase-plugin-demo/blob/e1684a0af6871442ed0a87dceeeba6fd9ce0185d/ios/App/Podfile#L30)).

   Run [`npx cap update`](https://capacitorjs.com/docs/cli/update) to update the native plugins and dependencies.

1. If you are using **Swift Package Manager** for your iOS project, no additional configuration is needed for the package dependencies. The `Google` package trait is enabled by default and includes the GoogleSignIn dependencies. See [Package traits](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#package-traits) if you want to exclude them.
1. If you are using **CocoaPods** for your iOS project, add the following post install script to your `Podfile` (usually `ios/App/Podfile`) to disable code signing for bundles:
   ```ruby
   post_install do |installer|
       installer.pods_project.targets.each do |target|
           target.build_configurations.each do |config|
               if target.respond_to?(:product_type) and target.product_type == "com.apple.product-type.bundle"
                   target.build_configurations.each do |config|
                       config.build_settings['CODE_SIGNING_ALLOWED'] = 'NO'
                   end
               end
           end
       end
   end
   ```
   (See [here](https://stackoverflow.com/q/73765469/6731412) for more information.)
1. Add custom URL schemes to your Xcode project:
   1. Open your project configuration.
      Select your app from the **TARGETS** section, then select the **Info** tab, and expand the **URL Types** section.
   1. Click the **+** button, and add a URL scheme for your reversed client ID.
      You find this value in your `GoogleService-Info.plist` configuration file.
      Look for the `REVERSED_CLIENT_ID` key and paste the value of that key into the **URL Schemes** box on the configuration page.
      Leave the other fields blank.
1. (Optional) If App Check enforcement is enabled for **Google Identity for iOS** in the [App Check](https://console.firebase.google.com/project/_/appcheck) section of the Firebase console, the Google Sign-In SDK must send an App Check token with every sign-in request. Otherwise, sign-in fails with `Error 400: invalid_request`. To set this up:
   1. Register your iOS app with the **App Attest** provider in the [App Check](https://console.firebase.google.com/project/_/appcheck/apps) section of the Firebase console.
   1. Make sure that all OAuth clients of your project are linked to an app. The **Google Identity for iOS** section of the App Check page shows a message if a client is not linked.
   1. In Xcode, add the **App Attest** capability to your app and set the App Attest environment in your `.entitlements` file to `production`.
   1. Add the `GIDClientID` key to your `Info.plist` file (usually `ios/App/App/Info.plist`) with the value of the `CLIENT_ID` key from your `GoogleService-Info.plist` file.
   1. Set the `useAppCheckForGoogleSignIn` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) option to `true`.

   On the iOS simulator, the plugin uses the App Check debug provider instead of App Attest. The debug token is logged to the Xcode console and must be registered in the Firebase console (**Manage debug tokens**). See [Use App Check with the debug provider](https://developers.google.com/identity/sign-in/ios/appcheck/debug-provider) for more information.

   If the App Check token cannot be fetched, the sign-in request is sent without it. Once the setup has worked on a device, the Google Sign-In SDK keeps sending the token until the app is deleted, also when the option is set back to `false`.

   See [Get started with App Check for Google Sign-In on iOS](https://developers.google.com/identity/sign-in/ios/appcheck/get-started) for more information.

## Web

1. See [Before you begin](https://firebase.google.com/docs/auth/web/google-signin#before_you_begin) and follow the instructions to configure and enable sign-in with Google correctly.
