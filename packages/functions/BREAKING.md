# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods, because Firebase no longer publishes its Apple SDKs to CocoaPods as of version 13. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/functions` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Variables

- On Android, the `firebaseFunctionsVersion` variable has been updated to `23.0.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Emulator over HTTP on iOS

On iOS, the Firebase SDK no longer sends Auth, App Check and FCM tokens over HTTP to an emulator host other than `localhost`. If such a token exists, for example because a user is signed in, the call now rejects with an `unauthenticated` error. This affects a real device that connects to the emulator on your computer. The simulator is not affected. Use the simulator or connect to the emulator over HTTPS.

### Variables

- On Android, the `firebaseFunctionsVersion` variable has been updated to `23.0.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Emulator over HTTP on iOS

On iOS, the Firebase SDK no longer sends Auth, App Check and FCM tokens over HTTP to an emulator host other than `localhost`. If such a token exists, for example because a user is signed in, the call now rejects with an `unauthenticated` error. This affects a real device that connects to the emulator on your computer. The simulator is not affected. Use the simulator or connect to the emulator over HTTPS.

### Null values on Android

On Android, a `null` in the result of a function is now returned. Before, it was missing: a function that returns `null` gave a result without `data`, and a key with the value `null` was missing in an object. iOS and Web have always returned it. This applies to `callByName` and `callByUrl`, and also to objects nested in objects or arrays. A `null` item in an array was already returned.

```typescript
// The function returns { name: 'Alice', nickname: null }
const { data } = await FirebaseFunctions.callByName({ name: 'getUser' });
// Before on Android: { name: 'Alice' }
// Now on all platforms: { name: 'Alice', nickname: null }
```

Check code that treats a missing value and a `null` value differently, for example `data.nickname === undefined`, a default value such as `const { data = [] } = result` or `{ ...defaults, ...data }`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `firebaseFunctionsVersion` variable has been updated to `22.1.0`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseFunctionsVersion` variable has been updated to `21.1.0`.
