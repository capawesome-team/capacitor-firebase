# Set up authentication using Play Games Sign-In

## Android

1. Add `playgames.google.com` to the `providers` [configuration](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/authentication#configuration) array.
1.  Add the following project variable to your `variables.gradle` file (usually `android/variables.gradle`):
    ```diff
    ext {
    +    rgcfaIncludePlayGames = true
    }
    ```
    Run [`npx cap update`](https://capacitorjs.com/docs/cli/update) to update the native plugins and dependencies.
1.  Add your Play Games Services project ID to your `strings.xml` file (usually `android/app/src/main/res/values/strings.xml`). You find the ID under the name of your game on the **Configuration** page of Play Games Services in the [Play Console](https://play.google.com/console):
    ```diff
    <resources>
    +    <string name="game_services_project_id" translatable="false">0000000000</string>
    </resources>
    ```
1.  Add the following entry inside the `application` tag of your `AndroidManifest.xml` file (usually `android/app/src/main/AndroidManifest.xml`):
    ```diff
    <application>
    +    <meta-data android:name="com.google.android.gms.games.APP_ID" android:value="@string/game_services_project_id" />
    </application>
    ```
1.  See [Before you begin](https://firebase.google.com/docs/auth/android/play-games#before_you_begin) and follow the instructions to configure sign-in with Play Games correctly.  
    **Attention**: Skip step 2 in [Set up your Android project](https://firebase.google.com/docs/auth/android/play-games#set_up_your_android_project). The dependencies are already declared by the plugin.
1.  Optional: The Play Games Services SDK signs the player in when your app starts. A player without a Play Games profile is asked to create one at that moment. To only show this prompt when your app calls `signInWithPlayGames` or `linkWithPlayGames`, add the following entry inside the `application` tag of your `AndroidManifest.xml` file:
    ```diff
    <application>
    +    <meta-data android:name="com.google.android.gms.games.SUPPRESS_GAME_PROFILE_CREATION" android:value="true" />
    </application>
    ```
    See the [Play Games Services documentation](https://developer.android.com/games/pgs/android/android-signin) for more information.

**Attention**: The Play Games Services SDK does not tell the plugin why a sign-in did not complete. So `signInWithPlayGames` and `linkWithPlayGames` also reject with the error code `SIGN_IN_CANCELED` if the sign-in fails, for example with a wrong project ID. Check the steps above in this case.

## iOS

🚧 Currently not supported.

## Web

🚧 Currently not supported.
