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

This plugin no longer supports CocoaPods, because Firebase no longer publishes its Apple SDKs to CocoaPods as of version 13. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update. Then follow the [Swift Package Manager](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/app#swift-package-manager) section of the installation.

### `symlink` package option

An app that uses this plugin together with the `@capacitor/app` plugin needs the `symlink` package option on iOS. The option needs version 9.1.0 or later of the Capacitor CLI (`@capacitor/cli`). With version 9.0.0, the iOS build fails, see [ionic-team/capacitor#8769](https://github.com/ionic-team/capacitor/issues/8769).

### Variables

- On Android, the `com.google.firebase:firebase-common` library has been updated to version `23.0.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseCommonVersion` (`com.google.firebase:firebase-common`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-common') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### No default app on iOS

On iOS, `getName` and `getOptions` now reject when there is no default app. The error message is `The default app has not been initialized.` Before, `getName` returned an empty name and `getOptions` returned empty strings. Android and Web have always rejected in this case.

```typescript
// Without a default app
const result = await FirebaseApp.getName();
// Before on iOS: { name: '' }
// Now on all platforms: the call rejects
```

Check code that tests for an empty name or for empty option values to find out whether a default app exists.

### Missing option values on Android

On Android, `getOptions` now returns an empty string for a value that the configuration does not hold. Before, the key was missing in the result. iOS and Web have always returned an empty string.

```typescript
const result = await FirebaseApp.getOptions();
// Before on Android, without a database URL: no `databaseUrl` key
// Now on all platforms: { databaseUrl: '', ... }
```

Check code that tests for a missing value, for example `result.databaseUrl === undefined`, `'databaseUrl' in result` or a fallback such as `result.databaseUrl ?? 'none'`. An empty string does not trigger `??`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `firebaseCommonVersion` variable has been updated to `22.0.1`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseCommonVersion` variable has been updated to `21.0.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseCommonVersion` variable has been updated to `20.4.2`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/app@1.4.0
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/app@0.5.1
```
