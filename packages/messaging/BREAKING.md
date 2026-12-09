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
- [Version 0.3.x](#version-03x)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/messaging` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Android Dependencies

With version `26.0.2` of the `firebase-messaging` library, the Firebase SDK sends topic requests directly to the FCM Registration API. If the API key of your Android app has API restrictions, make sure that the FCM Registration API and the Firebase Installations API are on its allowlist.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Token and topic calls on Android

On Android, `deleteToken`, `subscribeToTopic` and `unsubscribeFromTopic` now wait for the Firebase SDK, as on iOS. They resolve when the operation is done and reject when it fails.

Before, these calls resolved at once, also when the operation failed later.

```typescript
await FirebaseMessaging.subscribeToTopic({ topic: 'invalid topic!' });
// Before: resolves on Android
// Now: rejects with the error of the Firebase SDK
```

Things to know about `subscribeToTopic` and `unsubscribeFromTopic`:

- Without a network connection, or while the server cannot be reached, the call waits and the Firebase SDK tries again later. Do not let the start of your app wait for these calls.
- On a device without Google Play services, the call rejects with the error code `UNAVAILABLE`.
- If your app sets the version of `firebase-messaging` itself, use `26.0.2` or later. With an older version, a topic call can stay open for good, for example when the server refuses it or when it starts without a network.

### `isSupported` on Android

On Android, `isSupported` now returns `false` on a device without Google Play services. Before, it always returned `true`.

### Devices and browsers without push support

The calls that need push support now reject with the error code `UNAVAILABLE` where `isAvailable` returns `false`:

- On Android, `checkPermissions`, `requestPermissions`, `getToken`, `deleteToken`, `register`, `unregister`, `subscribeToTopic` and `unsubscribeFromTopic` reject on a device without Google Play services. Before, `checkPermissions`, `requestPermissions` and `deleteToken` resolved, and `getToken` rejected with the error message of the Firebase SDK and no error code.
- On Web, `checkPermissions`, `requestPermissions`, `getToken`, `deleteToken`, `register` and `unregister` reject in a browser without push support. Before, `checkPermissions` and `requestPermissions` resolved with `receive: 'denied'`, and `getToken` and `deleteToken` rejected with an error of the browser or the Firebase SDK.

Call `isAvailable` first, or check for `UNAVAILABLE`.

### Missing `GoogleService-Info.plist` on iOS

On iOS, a missing `GoogleService-Info.plist` file is no longer reported as `UNAVAILABLE`, because it is a mistake in the setup of the app. The calls that need Firebase, such as `getToken` and `subscribeToTopic`, now reject without an error code in this case. The message stays the same. Add the file to your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseMessagingVersion` (`com.google.firebase:firebase-messaging`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-messaging') {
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

### Variables

- On Android, the `firebaseMessagingVersion` variable has been updated to `25.0.1`.

### Error codes

On **Web**, the following methods now correctly return `UNIMPLEMENTED` instead of `UNAVAILABLE` when called:

- `getDeliveredNotifications()`
- `removeDeliveredNotifications(...)`
- `removeAllDeliveredNotifications()`
- `subscribeToTopic(...)`
- `unsubscribeFromTopic(...)`
- `createChannel(...)`
- `deleteChannel(...)`
- `listChannels()`

These are mobile-specific features that cannot be implemented on the web platform.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseMessagingVersion` variable has been updated to `24.1.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseMessagingVersion` variable has been updated to `23.4.1`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/messaging@1.4.0
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/messaging@0.5.1
```

### `tokenReceived` event

The `tokenReceived` event is no longer triggered by the `getToken` method.
If you have used these methods in combination so far, please check your implementation.

## Version 0.4.x

The `removeDeliveredNotifications` now requires a notifications array as parameter:

```diff
export interface RemoveDeliveredNotificationsOptions {
-  ids: string[];
+  notifications: Notification[];
}
```

## Version 0.3.x

The `Notification.id` property is now optional:

```diff
export interface Notification {
  /**
   * The notification identifier.
   *
   * @since 0.2.2
   */
-  id: string;
+  id?: string;
   ...
}
```
