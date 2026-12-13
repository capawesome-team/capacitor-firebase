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

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### `symlink` package option

Remove the `symlink` option for `@capacitor-firebase/firestore` from `experimental.ios.spm.packageOptions` in your Capacitor configuration. The plugin does not need it, and with the Capacitor CLI 9.0.0 the option stops the iOS build.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^13.4.0`. Ensure your project uses a compatible version of `firebase` before upgrading. This version of `firebase` needs Node.js 24.12 or later. See the [release notes](https://firebase.google.com/support/release-notes/js) for the changes of the SDK.

If your app imports from `firebase/firestore` and the type check fails with `Cannot find namespace 'Temporal'`, set `skipLibCheck` to `true` in your `tsconfig.json`. With TypeScript 6.0 or later, you can add `esnext.temporal` to `lib` instead.

### iOS Dependencies

The Firebase iOS SDK has been updated to version `13.3.0`. See the [release notes](https://firebase.google.com/support/release-notes/ios) for the changes of the SDK.

### Null values on Android

On Android, a field with the value `null` is now part of the data when a document is read. Before, such a field was missing. iOS and Web have always returned it. This applies to `getDocument`, `getCollection`, `getCollectionGroup` and the snapshot listeners, and also to fields in nested maps.

```typescript
// Document in Firestore: { name: 'Alice', nickname: null }
const { snapshot } = await FirebaseFirestore.getDocument({ reference: 'users/1' });
// Before on Android: { name: 'Alice' }
// Now on all platforms: { name: 'Alice', nickname: null }
```

The same applies to a server timestamp that the server has not confirmed yet. A snapshot listener event for such a pending write now contains the field with the value `null`. Before, the field was missing in that event.

Check code that treats a missing field and a `null` field differently, for example `data.nickname === undefined`, `'nickname' in data` or `{ ...defaults, ...data }`.

### Whole numbers on iOS

On iOS, a whole number such as `5` is now stored as an integer. Before, it was stored as a double. Android and Web have always stored an integer. The same applies to the values of filters and to the items of `arrayUnion` and `arrayRemove`.

Documents that were written on iOS before this version keep their doubles until they are written again. Firestore treats an integer and a double of the same value as equal in most places, but not in all:

- `==`, `!=`, `<`, `<=`, `>`, `>=`, `not-in`, `orderBy`, `arrayUnion` and `arrayRemove` treat `5` and `5.0` as the same value.
- `in`, `array-contains` and `array-contains-any` only return documents whose stored number type equals the type of the filter value. After the update, such a query no longer returns documents that hold the number as a double. Before the update, the same query on iOS did not return documents that were written on Android or Web.

If your app uses one of these three operators on a number field, write the affected documents again with this version, so that the field holds an integer.

Security rules that check the number type are affected as well: `is int` is now true and `is float` is now false for a whole number that is written on iOS.

### `FieldValue.increment` on Android

This affects apps that call `FieldValue.increment(...)` with a whole number on Android.

On Android, the operand is now sent as an integer if it is a whole number, as on iOS and Web. Before, it was always sent as a double, and Firestore turns an integer field into a double when it is incremented with a double. So `FieldValue.increment(1)` stored `6.0` on a field with the value `5`, and `1.0` on a field that did not exist yet. Now it stores `6` and `1`.

A field that was incremented on Android before this version holds a double, and it stays a double when it is incremented again, also with this version. To make it an integer again, set the field to a whole number once. The notes of [Whole numbers on iOS](#whole-numbers-on-ios) apply to these fields in the same way: the `in`, `array-contains` and `array-contains-any` operators and security rules such as `is int` tell an integer from a double.

### Cache size of `enablePersistence`

This affects apps that pass `cacheSizeBytes` to `enablePersistence(...)`.

On Android, a value under 2 GiB was ignored and the default cache size of 100 MB was used. The value is now applied, as on iOS and Web. If your app passes less than 100 MB, the cache on Android is now limited to that size.

On all platforms, a value under `1048576` (1 MB) is now rejected with the message `cacheSizeBytes must be -1 or at least 1048576.`, unless it is `-1` (no limit). The Firebase SDKs do not accept such a value. Before, Android ignored it, the app crashed on iOS and Web accepted it.

### Query limits above `2147483647`

This affects apps that pass a `limit` above `2147483647` to a query, for example `Number.MAX_SAFE_INTEGER` to get all documents.

Firestore accepts no limit above `2147483647`. On Android and Web, the plugin now treats a larger value as `2147483647`, as on iOS. Before, the result differed:

- On Android, the value was cut to its lower 32 bits. So `4294967297` returned one document, and `Number.MAX_SAFE_INTEGER` was rejected.
- On Web, the server refused the query. `getCollection` then waited for 10 seconds and returned only the documents from the cache.

```typescript
await FirebaseFirestore.getCollection({
  reference: 'users',
  queryConstraints: [{ type: 'limit', limit: Number.MAX_SAFE_INTEGER }],
});
// Before on Android: rejects with "Invalid Query. Query limit (-1) is invalid. Limit must be positive."
// Now on all platforms: returns all documents
```

On Android, a `limit` below `-2147483648` was cut in the same way and could return documents. It is now rejected like every other negative limit.

### Query limits with a fraction

This affects apps that pass a `limit` with a fraction to a query, for example `2.5`.

Firestore accepts only a whole number as a limit. A value with a fraction is now rejected on all platforms with the message `limit is invalid.`. Before, the result differed:

- On Android, the fraction was cut off. So `2.5` returned two documents.
- On iOS, the query was rejected with the message `limit must be provided.`.
- On Web, the server refused a query with `2.5`. `getCollection` then waited for 10 seconds and returned only the documents from the cache.

Pass a whole number, for example with `Math.floor(...)` or `Math.ceil(...)`.

On iOS, a `limit` that is no number at all, for example a string, is now rejected with `limit is invalid.` as well. Before, the message was `limit must be provided.`.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `firebaseFirestoreVersion` (`com.google.firebase:firebase-firestore`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.firebase:firebase-firestore') {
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

- On Android, the `firebaseFirestoreVersion` variable has been updated to `26.0.2`.

### Peer Dependencies

The `firebase` peer dependency has been updated to version `^12.6.0`. Ensure your project uses a compatible version of `firebase` before upgrading.

## Version 7.x.x

### Error codes

Error codes are now prefixed with `firestore/` to be consistent with the Firebase Web SDK.

### Dependencies

- The Firebase Javascript SDK has been updated to `11.2.0`.

### Variables

- On Android, the `firebaseFirestoreVersion` variable has been updated to `25.1.1`.

## Version 6.x.x

### Dependencies

- The Firebase Javascript SDK has been updated to `10.9.0`.

### `QueryDocumentSnapshot` interface

The `QueryDocumentSnapshot` interface has been replaced with the `DocumentSnapshot` interface.

### Variables

- On Android, the `firebaseFirestoreVersion` variable has been updated to `24.10.3`.
