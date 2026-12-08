# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)
- [Version 5.x.x](#version-5xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods, because Firebase no longer publishes its Apple SDKs to CocoaPods as of version 13. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/remote-config` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Variables

- On Android, the `com.google.firebase:firebase-config` library has been updated to version `24.0.1`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseConfigVersion` (`com.google.firebase:firebase-config`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-config') {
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

### `source` property

The `source` property of `GetBooleanResult`, `GetNumberResult`, `GetStringResult` and `GetAllResultValue` is no longer optional. The plugin returns it on every platform, so only the types change. If your code creates one of these objects itself, for example in a test mock, add the `source` property.

### `setMinimumFetchInterval` method

The deprecated `setMinimumFetchInterval(...)` method and its `SetMinimumFetchIntervalOptions` interface have been removed. The method only worked on the Web. Replace `setMinimumFetchInterval({ minimumFetchIntervalInSeconds })` with `setSettings({ minimumFetchIntervalInSeconds })`, which works on Android, iOS and Web. A setting that a `setSettings(...)` call leaves out goes back to its default, so pass `fetchTimeoutInSeconds` in the same call if your app sets it.

### `setSettings` on the Web

On the Web, `setSettings(...)` now sets a setting that the call leaves out to its default value, as on Android and iOS. The defaults are 60 seconds for `fetchTimeoutInSeconds` and 43200 seconds for `minimumFetchIntervalInSeconds`.

Before, the Web kept the value of an earlier call. If your app sets the two settings in separate calls, pass both in one call.

### `fetchConfig` on Android and iOS

On Android and iOS, `fetchConfig(...)` now uses the minimum fetch interval of `setSettings(...)` if the call does not set `minimumFetchIntervalInSeconds`, as on the Web.

Before, such a call always used 43200 seconds (12 hours) on Android and iOS, also if `setSettings(...)` had set another interval. If your app relies on that, pass `minimumFetchIntervalInSeconds: 43200` to `fetchConfig(...)`.

On Android, `setSettings(...)` keeps its values across app starts. So `fetchConfig(...)` also uses an interval that your app has set in an earlier app start.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `firebaseConfigVersion` variable has been updated to `23.0.1`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseConfigVersion` variable has been updated to `22.1.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseConfigVersion` variable has been updated to `21.6.3`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/remote-config@1.4.0
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.
