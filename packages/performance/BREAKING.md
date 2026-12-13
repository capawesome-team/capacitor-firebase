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

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/performance` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.3.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Invalid trace names

On Android and iOS, `startTrace` now rejects a trace name that is empty, longer than 100 characters or starts with an underscore. Whitespace at both ends does not count. The error message is `traceName is invalid.`

Before, `startTrace` resolved for such a name and no trace was recorded.

```typescript
await FirebasePerformance.startTrace({ traceName: '_my_trace' });
// Before: resolves, but no trace is recorded
// Now: rejects with "traceName is invalid."
```

Two more things change on Android:

- Later calls for such a trace, for example `putAttribute` or `stopTrace`, resolved as well. They now reject with `No trace was found with the provided traceName.`, as on iOS.
- The names that the Android SDK uses for its own traces, for example names that start with `_st_`, were started and recorded before. They are now rejected like every other name with a leading underscore.

### Result of `getAttributes`

On Android and iOS, `getAttributes` no longer returns the attributes under the old key `result`. All platforms return them under `attributes`, as documented.

```typescript
const result = await FirebasePerformance.getAttributes({ traceName: 'my_trace' });
// Before on Android and iOS: result.result
// Now on all platforms: result.attributes
```

Replace `result.result` with `result.attributes`.

### Null values on Android

On Android, `getAttribute` now returns `value: null` for an attribute that is not set. Before, `value` was missing in the result. iOS and Web have always returned `null`.

```typescript
const result = await FirebasePerformance.getAttribute({ traceName: 'my_trace', attribute: 'never_set' });
// Before on Android: {}
// Now on all platforms: { value: null }
```

Check code that treats a missing value and a `null` value differently, for example `result.value === undefined`, `'value' in result` or a default value such as `const { value = 'none' } = result`.

### Large `incrementBy` values on Android

This affects apps that call `incrementMetric` on Android with a whole number above `2147483647` or below `-2147483648` as `incrementBy`.

On Android, the metric now changes by that number, as on iOS and Web. Before, such a number was ignored and the metric grew by `1`.

```typescript
await FirebasePerformance.incrementMetric({
  traceName: 'my_trace',
  metricName: 'bytes',
  incrementBy: 3000000000,
});
// Before on Android: the metric grows by 1
// Now on all platforms: the metric grows by 3000000000
```

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebasePerfVersion` (`com.google.firebase:firebase-perf`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-perf') {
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

- On Android, the `firebasePerfVersion` variable has been updated to `22.0.4`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebasePerfVersion` variable has been updated to `21.0.4`.

### Error Handling

The web implementation now throws an error when a `trace` is not found for a given `traceName`. This behavior was already in place on iOS and Android in earlier versions.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebasePerfVersion` variable has been updated to `20.5.2`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `1.4.0`:

```
npm i @capacitor-firebase/performance@1.4.0
```

### Performance Monitoring Gradle plugin

Update the Performance Monitoring Gradle plugin in your root-level (project-level) Gradle file (usually `android/build.gradle`) to version `1.4.2`:

```diff
- classpath 'com.google.firebase:perf-plugin::1.4.1'
+ classpath 'com.google.firebase:perf-plugin::1.4.2'
```

### Localized error messages

On Android, error messages were previously generated with `getLocalizedMessage`. They are no longer localized and are generated with `getMessage` instead.

You should therefore check your error handling.

## Version 1.x.x

### Capacitor 4

This plugin now supports Capacitor 4 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 3, please install version `0.5.1`:

```
npm i @capacitor-firebase/performance@0.5.1
```

### Rename methods and interfaces

Method `setPerformanceCollectionEnabled` was renamed to `setEnabled`.  
Interface `SetPerformanceCollectionEnabledOptions` was renamed to `SetEnabledOptions`.

Method `isPerformanceCollectionEnabled` was renamed to `isEnabled`.  
Interface `IsPerformanceCollectionEnabledResult` was renamed to `IsEnabledResult`.
