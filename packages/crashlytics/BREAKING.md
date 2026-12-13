# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)
- [Version 5.x.x](#version-5xx)
- [Version 1.x.x](#version-1xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

The run script for the dSYM upload is different with Swift Package Manager. Replace the script and its input files in your Xcode project, see [dSYM Upload](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/crashlytics#dsym-upload).

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/crashlytics` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Peer Dependencies

The plugin now has the `firebase` peer dependency in version `^13.4.0`, because `recordException(...)` and `log(...)` are now available on the Web. Install the `firebase` package next to the plugin. Without it, the build of your app fails. If your app only runs on Android and iOS, you can [tell your bundler to skip the package](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-js-sdk.md#apps-that-only-run-on-android-and-ios) instead. This version of `firebase` needs Node.js 24.12 or later.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.3.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Heap dump uploads on Android

This affects apps that run on Android 17 or newer and have not turned automatic data collection off.

The plugin now uses version `21.1.1` of the `firebase-crashlytics` library. From version `21.1.0` on, the Crashlytics SDK can upload a heap dump after your app ran out of memory or was ended by the memory limiter. It only does this if the settings that the SDK fetches from the Crashlytics server turn heap dump collection on. A heap dump is a copy of the memory of your app and can contain user data. The SDK does not upload it on a metered network, and not while data collection is turned off with `setEnabled(...)`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK. To stay on a version without heap dump uploads, set version `21.0.1` as shown in [Android Gradle variables](#android-gradle-variables). That version does not have the crash fixes of version `21.1.1`.

### Values of custom keys

On Android and iOS, `setCustomKey` now checks the `value` in the same way:

- A `value` that is missing or `null` is rejected with `value must be provided.`
- A `value` that does not match the `type` is rejected with `value is invalid.`

Before, some of these calls resolved and the value was not stored.

```typescript
await FirebaseCrashlytics.setCustomKey({ key: 'count', type: 'int', value: 'ten' });
// Before: resolves on iOS, but the value is not stored
// Now: rejects with "value is invalid."

await FirebaseCrashlytics.setCustomKey({ key: 'count', type: 'string', value: 10 });
// Before: resolves, but the value is not stored
// Now: rejects with "value is invalid."
```

On iOS, the check is now as strict as on Android. These values were stored before and are now rejected with `value is invalid.`:

- a boolean for the `type` `long`, `int`, `float` or `double`
- the numbers `0` and `1` for the `type` `boolean`
- a whole number outside the 32 bit range for the `type` `int`

On Android, a `value` of `null` is now always rejected with `value must be provided.`, as on iOS.

### `recordException` and `log` on the Web

On the Web, `recordException(...)` and `log(...)` no longer reject with `Not implemented on web.`. They now send data to Firebase Crashlytics. With the first call, Firebase also starts to report uncaught errors and unhandled promise rejections of your app on its own. See [Web](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/crashlytics#web) for the setup. If your app does not initialize Firebase on the Web, the two methods still reject, but now with the Firebase error code `app/no-app`.

If your app must not report on the Web, do not call the two methods there:

```typescript
import { Capacitor } from '@capacitor/core';
import { FirebaseCrashlytics } from '@capacitor-firebase/crashlytics';

const log = async (message: string) => {
  if (Capacitor.getPlatform() === 'web') {
    return;
  }
  await FirebaseCrashlytics.log({ message });
};
```

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseCrashlyticsVersion` (`com.google.firebase:firebase-crashlytics`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-crashlytics') {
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

- On Android, the `firebaseCrashlyticsVersion` variable has been updated to `20.0.3`.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseCrashlyticsVersion` variable has been updated to `19.4.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseCrashlyticsVersion` variable has been updated to `18.6.2`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/crashlytics@1.4.0
```

### Crashlytics Gradle plugin

Update the Crashlytics Gradle plugin in your root-level (project-level) Gradle file (usually `android/build.gradle`) to version `2.9.5`:

```diff
- classpath 'com.google.firebase:firebase-crashlytics-gradle:2.8.1'
+ classpath 'com.google.firebase:firebase-crashlytics-gradle:2.9.5'
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/crashlytics@0.5.1
```
