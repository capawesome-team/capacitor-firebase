# Capacitor Firebase App Plugin

Unofficial Capacitor plugin for [Firebase App](https://firebase.google.com/docs).[^1]

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Thousands of teams ship faster with Capawesome Cloud Native Builds and Live Updates" src="https://capawesome.io/assets/banners/cloud-teams-ship-faster-with-capacitor.png" />
  </a>
</div>

## Use Cases

The Firebase App plugin is typically used to access the core Firebase configuration of your app, for example:

- **Configuration checks**: Read the Firebase configuration options such as the API key, application ID, and project ID at runtime to verify that the app is connected to the correct Firebase project.
- **Multi-environment apps**: Distinguish between staging and production builds by inspecting the Google Cloud project ID.
- **Debug screens**: Display Firebase project details such as the storage bucket or database URL in an internal debug view.
- **Multiple Firebase projects**: Initialize another Firebase app at runtime, for example to connect to a second Firebase project.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 9.x.x          | >=9.x.x           | Active support |
| 8.x.x          | 8.x.x             | Deprecated     |
| 7.x.x          | 7.x.x             | Deprecated     |
| 6.x.x          | 6.x.x             | Deprecated     |
| 5.x.x          | 5.x.x             | Deprecated     |
| 1.x.x          | 4.x.x             | Deprecated     |

## Guides

- [How to Use Firebase in a Capacitor App](https://capawesome.io/blog/how-to-use-firebase-in-a-capacitor-app/): The starting point for the whole plugin family and the setup every Firebase plugin shares.

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Add the [Capawesome Skills](https://github.com/capawesome-team/skills) to your AI tool using the following command:

```bash
npx skills add capawesome-team/skills --skill capacitor-plugins
```

Then use the following prompt:

```
Use the `capacitor-plugins` skill from `capawesome-team/skills` to install the `@capacitor-firebase/app` plugin in my project.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capacitor-firebase/app firebase
npx cap sync
```

The plugin only needs the `firebase` package on the Web. If your app only runs on Android and iOS, you can [install the plugin without it](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-js-sdk.md#apps-that-only-run-on-android-and-ios).

Add Firebase to your project if you haven't already ([Android](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#android) / [iOS](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#ios) / [Web](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#web)).

### Android

#### Variables

If needed, you can define the following project variable in your app’s `variables.gradle` file to change the default version of the dependency:

- `$firebaseCommonVersion` version of `com.google.firebase:firebase-common` (default: `23.0.0`)

This can be useful if you encounter dependency conflicts with other plugins in your project.

### iOS

This plugin supports [Swift Package Manager](https://capacitorjs.com/docs/ios/spm) only. CocoaPods is not supported.

#### Swift Package Manager

If your app also uses the `@capacitor/app` plugin, add the following to your `capacitor.config.json` (or `capacitor.config.ts`) to avoid a [SwiftPM package identity collision](https://github.com/capawesome-team/capacitor-firebase/issues/959):

```json
{
  "experimental": {
    "ios": {
      "spm": {
        "packageOptions": {
          "@capacitor-firebase/app": {
            "symlink": true
          }
        }
      }
    }
  }
}
```

**Attention**: The `symlink` option does not work with the Capacitor CLI 9.0.0, see [ionic-team/capacitor#8769](https://github.com/ionic-team/capacitor/issues/8769). Until a fixed version of the Capacitor CLI is available, the iOS build fails if your app uses this plugin together with the `@capacitor/app` plugin.

## Configuration

No configuration required for this plugin.

## Demo

A working example can be found here: [robingenz/capacitor-firebase-plugin-demo](https://github.com/robingenz/capacitor-firebase-plugin-demo)

## Usage

The following examples show how to get the Firebase app name and its configuration options, and how to initialize another app.

### Get the app name

Retrieve the unique name of the Firebase app:

```typescript
import { FirebaseApp } from '@capacitor-firebase/app';

const getName = async () => {
  const result = await FirebaseApp.getName();
};
```

### Get the Firebase configuration options

Retrieve the configuration options of the Firebase app, such as the API key, application ID, and project ID:

```typescript
import { FirebaseApp } from '@capacitor-firebase/app';

const getOptions = async () => {
  const result = await FirebaseApp.getOptions();
};
```

### Initialize another app

Initialize another Firebase app at runtime, for example to connect to a second Firebase project. Android, iOS and Web each have their own app ID and API key in a Firebase project, so pass the values of the platform the app runs on.

On Android and iOS, the app exists until the native app is restarted and survives a reload of the web view. On Web, it exists until the page is reloaded. So check with `getApps()` whether the app already exists:

```typescript
import { FirebaseApp } from '@capacitor-firebase/app';

const initializeApp = async () => {
  const { apps } = await FirebaseApp.getApps();
  if (apps.some(app => app.name === 'secondary')) {
    return;
  }
  await FirebaseApp.initializeApp({
    name: 'secondary',
    options: {
      apiKey: 'YOUR_API_KEY',
      applicationId: 'YOUR_APP_ID',
      gcmSenderId: 'YOUR_SENDER_ID',
      projectId: 'YOUR_PROJECT_ID',
    },
  });
};
```

Then pass the name as `appName` to the methods of a plugin that supports it, such as [Cloud Firestore](https://capawesome.io/docs/sdks/capacitor/firebase/cloud-firestore/), to use this app in place of the default app.

## API

<docgen-index>

* [`getApps()`](#getapps)
* [`getName()`](#getname)
* [`getOptions()`](#getoptions)
* [`initializeApp(...)`](#initializeapp)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### getApps()

```typescript
getApps() => Promise<GetAppsResult>
```

Get all initialized apps, including the default app.

**Returns:** <code>Promise&lt;<a href="#getappsresult">GetAppsResult</a>&gt;</code>

**Since:** 8.7.0

--------------------


### getName()

```typescript
getName() => Promise<GetNameResult>
```

Get the name for this app.

**Returns:** <code>Promise&lt;<a href="#getnameresult">GetNameResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### getOptions()

```typescript
getOptions() => Promise<GetOptionsResult>
```

Get the configuration options for this app.

**Returns:** <code>Promise&lt;<a href="#getoptionsresult">GetOptionsResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### initializeApp(...)

```typescript
initializeApp(options: InitializeAppOptions) => Promise<void>
```

Initialize an additional app with its own name and configuration options.

Pass the name as `appName` to the methods of a plugin that supports it,
such as Cloud Firestore, to use this app in place of the default app.

On Android and iOS, the app exists until the native app is restarted
and survives a reload of the web view.
On Web, it exists until the page is reloaded.
The call is rejected if an app with the same name already exists,
so check `getApps()` first.

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code><a href="#initializeappoptions">InitializeAppOptions</a></code> |

**Since:** 8.7.0

--------------------


### Interfaces


#### GetAppsResult

| Prop       | Type               | Description                                      | Since |
| ---------- | ------------------ | ------------------------------------------------ | ----- |
| **`apps`** | <code>App[]</code> | The initialized apps, including the default app. | 8.7.0 |


#### App

| Prop       | Type                | Description                                                                                                       | Since |
| ---------- | ------------------- | ----------------------------------------------------------------------------------------------------------------- | ----- |
| **`name`** | <code>string</code> | The unique name of the app. The name of the default app differs between the platforms. Use `getName()` to get it. | 8.7.0 |


#### GetNameResult

| Prop       | Type                | Description                  | Since |
| ---------- | ------------------- | ---------------------------- | ----- |
| **`name`** | <code>string</code> | The unique name of this app. | 0.1.0 |


#### GetOptionsResult

| Prop                | Type                | Description                                                                                | Since |
| ------------------- | ------------------- | ------------------------------------------------------------------------------------------ | ----- |
| **`apiKey`**        | <code>string</code> | API key used for authenticating requests from your app.                                    | 0.1.0 |
| **`applicationId`** | <code>string</code> | Google app ID used to uniquely identify an instance of an app.                             | 0.1.0 |
| **`databaseUrl`**   | <code>string</code> | The database root URL. An empty string if the configuration holds no value.                | 0.1.0 |
| **`gcmSenderId`**   | <code>string</code> | The Project Number. An empty string if the configuration holds no value.                   | 0.1.0 |
| **`projectId`**     | <code>string</code> | The Google Cloud project ID. An empty string if the configuration holds no value.          | 0.1.0 |
| **`storageBucket`** | <code>string</code> | The Google Cloud Storage bucket name. An empty string if the configuration holds no value. | 0.1.0 |


#### InitializeAppOptions

| Prop          | Type                                                        | Description                                                                             | Since |
| ------------- | ----------------------------------------------------------- | --------------------------------------------------------------------------------------- | ----- |
| **`name`**    | <code>string</code>                                         | The unique name of the app. Only letters, numbers, hyphens and underscores are allowed. | 8.7.0 |
| **`options`** | <code><a href="#firebaseoptions">FirebaseOptions</a></code> | The configuration options of the app.                                                   | 8.7.0 |


#### FirebaseOptions

| Prop                | Type                | Description                                                                                                                                                                               | Since |
| ------------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`apiKey`**        | <code>string</code> | API key used for authenticating requests from your app. On iOS, the value must have the format of a real API key: the letter `A` followed by 38 letters, numbers, hyphens or underscores. | 8.7.0 |
| **`applicationId`** | <code>string</code> | Google app ID used to uniquely identify an instance of an app. Every platform has its own app ID, so pass the one of the platform the app runs on.                                        | 8.7.0 |
| **`databaseUrl`**   | <code>string</code> | The database root URL.                                                                                                                                                                    | 8.7.0 |
| **`gcmSenderId`**   | <code>string</code> | The Project Number.                                                                                                                                                                       | 8.7.0 |
| **`projectId`**     | <code>string</code> | The Google Cloud project ID.                                                                                                                                                              | 8.7.0 |
| **`storageBucket`** | <code>string</code> | The Google Cloud Storage bucket name.                                                                                                                                                     | 8.7.0 |

</docgen-api>

## FAQ

### Which platforms does this plugin support?

The plugin supports Android, iOS, and Web. All methods are available on all three platforms.

### Do I need to configure anything before using this plugin?

No plugin-specific configuration is required. However, you must add Firebase to your project first. The [Installation](#installation) section links to the Firebase setup instructions for Android, iOS, and Web.

### What information does `getOptions` return?

The `getOptions()` method returns the configuration options of the Firebase app: the API key used for authenticating requests, the Google App ID, the database root URL, the project number, the Google Cloud project ID, and the Google Cloud Storage bucket name.

### Can I use more than one Firebase project in my app?

Yes. Initialize another app with `initializeApp(...)` and pass its name as `appName` to the methods of a plugin that supports it, such as Cloud Firestore. See [Initialize another app](#initialize-another-app) for an example. Plugins without an `appName` option always use the default app.

### How do I fix the SwiftPM package identity collision on iOS?

Add the `symlink` package option for `@capacitor-firebase/app` to your Capacitor configuration as described in the [Installation](#swift-package-manager) section.

### Is this an official Firebase plugin?

No, this is an unofficial Capacitor plugin for the Firebase App SDK. The project is not affiliated with, endorsed by, sponsored by, or approved by Google LLC or any of their affiliates or subsidiaries.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Firebase Analytics](https://capawesome.io/docs/sdks/capacitor/firebase/analytics/): Log events and track user interactions with Firebase Analytics.
- [Firebase Authentication](https://capawesome.io/docs/sdks/capacitor/firebase/authentication/): Authenticate users with Firebase Authentication.
- [Firebase Crashlytics](https://capawesome.io/docs/sdks/capacitor/firebase/crashlytics/): Track and report app crashes with Firebase Crashlytics.
- [Firebase Cloud Messaging](https://capawesome.io/docs/sdks/capacitor/firebase/cloud-messaging/): Receive push notifications with Firebase Cloud Messaging.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/app/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/app/LICENSE).

[^1]: This project is not affiliated with, endorsed by, sponsored by, or approved by Google LLC or any of their affiliates or subsidiaries.
