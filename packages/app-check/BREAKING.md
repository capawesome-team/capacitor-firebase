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

This plugin no longer supports CocoaPods, because Firebase no longer publishes its Apple SDKs to CocoaPods as of version 13. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update. Then follow the [Swift Package Manager](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/app-check#swift-package-manager) section of the installation.

### `symlink` package option

This plugin needs the `symlink` package option on iOS. The option needs version 9.1.0 or later of the Capacitor CLI (`@capacitor/cli`). With version 9.0.0, the iOS build fails, see [ionic-team/capacitor#8769](https://github.com/ionic-team/capacitor/issues/8769).

### Variables

- On Android, the `com.google.firebase:firebase-appcheck-playintegrity` library has been updated to version `20.1.0`.
- On Android, the `com.google.firebase:firebase-appcheck-debug` library has been updated to version `20.1.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `firebaseAppCheckPlayIntegrityVersion` (`com.google.firebase:firebase-appcheck-playintegrity`)
- `firebaseAppCheckDebugVersion` (`com.google.firebase:firebase-appcheck-debug`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-appcheck-playintegrity') {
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

### App Check provider on iOS

On iOS, the plugin now uses the provider that `initialize(...)` selects: App Attest by default and the debug provider if `debugToken` is set. Before, `initialize(...)` had no effect on the provider and DeviceCheck was used on a device.

What you need to do:

- **Set up App Attest.** Register your app with the App Attest provider in the Firebase console and add the App Attest capability to your app (see [Installation](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/app-check#ios)). DeviceCheck is no longer used.
- **Call `initialize(...)` at app start, before any other Firebase call.** Until then, no App Check token is available, as on Android. `getToken(...)` rejects with `App Check has not been initialized.` and the other Firebase products send their requests without a valid App Check token.
- **Set `debugToken` on a simulator.** Without it, App Attest is used, which is not supported on a simulator (see [Testing](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/app-check#testing)).
- **Remove your own provider factory.** If your app calls `AppCheck.setAppCheckProviderFactory(...)` in its native code, remove this call. The plugin now sets its own provider factory.
- **Install the provider factory if you configure Firebase yourself.** If your app calls `FirebaseApp.configure()` in its native code, call `FirebaseAppCheckPlugin.installProviderFactory()` right before it (see [Installation](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/app-check#ios)). Otherwise, `initialize(...)` rejects.

The `CustomAppCheckProviderFactory` class is no longer public.

### `debug` option

The deprecated `debug` option of the `initialize(...)` method has been removed. Replace `debug: true` with `debugToken: true`. Otherwise, the plugin no longer uses the debug provider, and App Check fails on emulators and simulators.

### `siteKey` option

The deprecated `siteKey` option of the `initialize(...)` method has been removed. It was only available on the Web. Replace `siteKey: '<key>'` with `provider: new ReCaptchaV3Provider('<key>')` and import `ReCaptchaV3Provider` from `firebase/app-check`. On the Web, `initialize(...)` now rejects with `provider must be provided.` if the `provider` option is not set.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `firebaseAppCheckPlayIntegrityVersion` variable has been updated to `19.0.1`.
- On Android, the `firebaseAppCheckDebugVersion` variable has been updated to `19.0.1`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseAppCheckPlayIntegrityVersion` variable has been updated to `18.0.0`.
- On Android, the `firebaseAppCheckDebugVersion` variable has been updated to `18.0.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseAppCheckPlayIntegrityVersion` variable has been updated to `17.1.2`.
- On Android, the `firebaseAppCheckDebugVersion` variable has been updated to `17.1.2`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/app-check@1.4.0
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.
