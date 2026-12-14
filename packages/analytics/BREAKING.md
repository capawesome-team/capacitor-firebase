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

If your `Podfile` has the `CapacitorFirebaseAnalytics/AnalyticsWithoutAdIdSupport` pod, enable the `AnalyticsWithoutAdIdSupport` package trait instead, see [Disable IDFA collection](https://github.com/capawesome-team/capacitor-firebase/tree/main/packages/analytics#disable-idfa-collection). The `CapacitorFirebaseAnalytics/Analytics` pod needs no replacement.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/analytics` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.3.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Screen class on iOS

In a Capacitor 9 app, the Firebase SDK can no longer take the screen class by itself on iOS. The screen of the app is now hosted by SwiftUI, and the name of that host is longer than the SDK allows. `setCurrentScreen(...)` therefore sends the class of the view controller that shows the web view, which is `CAPBridgeViewController` unless your app uses a subclass. This is the same value as before. Set the `screenClassOverride` option to send another one.

The automatic screen reporting of the Firebase SDK still sees the SwiftUI host. If your app relies on it, call `setCurrentScreen(...)` for each screen, or turn the automatic reporting off with the `FirebaseAutomaticScreenReportingEnabled` key in your `Info.plist` file.

### `setConsent`

This affects every app that calls `setConsent(...)`. The method now takes one optional property for each consent type, so that one call sets several consent types. This is how the Firebase SDKs work. The `type` and `status` options and the `ConsentType` enum have been removed.

```diff
- await FirebaseAnalytics.setConsent({
-   type: ConsentType.AdStorage,
-   status: ConsentStatus.Granted,
- });
- await FirebaseAnalytics.setConsent({
-   type: ConsentType.AnalyticsStorage,
-   status: ConsentStatus.Denied,
- });
+ await FirebaseAnalytics.setConsent({
+   adStorage: ConsentStatus.Granted,
+   analyticsStorage: ConsentStatus.Denied,
+ });
```

A consent type that is not set keeps its status, as before. A call without any consent type is rejected. This includes a call with the old options, so an old call is never ignored without notice.

A consent status other than `ConsentStatus.Granted` or `ConsentStatus.Denied` is rejected on all platforms. Before, Web treated such a value as denied.

The consent types `functionalityStorage`, `personalizationStorage` and `securityStorage` only exist on Web. On Android and iOS, setting them has no effect. Before, a call with `ConsentType.FunctionalityStorage` or `ConsentType.PersonalizationStorage` was rejected on Android and iOS.

On Web, set all consent types with one call at the start of the page. Until the first other call of this plugin, a `setConsent` call replaces the call before it. This was already so, but one call per consent type could then only set the last one.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseAnalyticsVersion` (`com.google.firebase:firebase-analytics`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-analytics') {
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

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `12.7.0`. The deprecated `GoogleAppMeasurementOnDeviceConversion`, `FirebaseAnalyticsOnDeviceConversion`, and `WithoutAdIdSupport` pods have been removed. No migration required if you're using `CapacitorFirebaseAnalytics/Analytics` or `CapacitorFirebaseAnalytics/AnalyticsWithoutAdIdSupport` subspecs.

### Variables

- On Android, the `firebaseAnalyticsVersion` variable has been updated to `23.0.0`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseAnalyticsVersion` variable has been updated to `22.2.0`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseAnalyticsVersion` variable has been updated to `20.5.1`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/analytics@1.4.0
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/analytics@0.5.1
```
