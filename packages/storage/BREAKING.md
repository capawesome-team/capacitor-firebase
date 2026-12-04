# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods, because Firebase no longer publishes its Apple SDKs to CocoaPods as of version 13. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/storage` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Variables

- On Android, the `firebaseStorageVersion` variable has been updated to `23.0.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Variables

- On Android, the `firebaseStorageVersion` variable has been updated to `23.0.0`.

See the [release notes](https://firebase.google.com/support/release-notes/android) for the changes of the SDK.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.2.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Paths of listed files on Android

On Android, `listFiles` now returns the `path` of each file without a leading slash. iOS and Web have always returned it without one.

```typescript
const result = await FirebaseStorage.listFiles({ path: 'images' });
// Before on Android: { items: [{ path: '/images/mountains.png', ... }], ... }
// Now on all platforms: { items: [{ path: 'images/mountains.png', ... }], ... }
```

Check code that removes the leading slash itself or compares the `path` with a text that starts with a slash.

### Emulator over HTTP on iOS

On iOS, the Firebase SDK no longer sends Auth and App Check tokens over HTTP to an emulator host other than `localhost`. If such a token exists, for example because a user is signed in, the call now rejects with an `unauthenticated` error. This affects a real device that connects to the emulator on your computer. The simulator is not affected. Use the simulator or connect to the emulator over HTTPS.

### Generation numbers on iOS

On iOS, `getMetadata` now returns `generation` and `metadataGeneration` as strings. Before, both were numbers. Android and Web have always returned strings.

```typescript
const result = await FirebaseStorage.getMetadata({ path: 'images/mountains.png' });
// Before on iOS: { generation: 1700000000000000, metadataGeneration: 1, ... }
// Now on all platforms: { generation: '1700000000000000', metadataGeneration: '1', ... }
```

Check code that compares these values with a number or calculates with them, for example `result.metadataGeneration === 1`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `firebaseStorageVersion` variable has been updated to `22.0.1`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseStorageVersion` variable has been updated to `21.0.1`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### Variables

- On Android, the `firebaseStorageVersion` variable has been updated to `20.3.0`.
