# Capacitor Firebase Cloud Storage Plugin

Unofficial Capacitor plugin for [Firebase Cloud Storage](https://firebase.google.com/docs/storage/).[^1]

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Thousands of teams ship faster with Capawesome Cloud Native Builds and Live Updates" src="https://capawesome.io/assets/banners/cloud-teams-ship-faster-with-capacitor.png" />
  </a>
</div>

## Use Cases

The Firebase Cloud Storage plugin is typically used to store and serve user-generated content, for example:

- **User-generated content**: Upload photos or other files created by your users to Cloud Storage.
- **File downloads**: Download files to the local file system on Android and iOS or as a `Blob` on the Web.
- **Content delivery**: Retrieve the download URL of a file to display or share it.
- **File management**: List the files in a directory, read and update their metadata, or delete them.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 9.x.x          | >=9.x.x           | Active support |
| 8.x.x          | 8.x.x             | Deprecated     |
| 7.x.x          | 7.x.x             | Deprecated     |
| 6.x.x          | 6.x.x             | Deprecated     |

## Guides

- [Upload & Manage Files with Firebase Storage in Capacitor](https://capawesome.io/blog/capacitor-firebase-cloud-storage-guide/): Upload, download, and manage user-generated files with this plugin.
- [How to Wrap an Angular App with Capacitor and Firebase](https://capawesome.io/blog/how-to-wrap-an-angular-app-with-capacitor-and-firebase/): Uses this plugin alongside Cloud Firestore to store and serve user-uploaded files.
- [How to Use Firebase in a Capacitor App](https://capawesome.io/blog/how-to-use-firebase-in-a-capacitor-app/): The shared Firebase setup, and how file storage pairs with the database and sign-in.

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Add the [Capawesome Skills](https://github.com/capawesome-team/skills) to your AI tool using the following command:

```bash
npx skills add capawesome-team/skills --skill capacitor-plugins
```

Then use the following prompt:

```
Use the `capacitor-plugins` skill from `capawesome-team/skills` to install the `@capacitor-firebase/storage` plugin in my project.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capacitor-firebase/storage firebase
npx cap sync
```

The plugin only needs the `firebase` package on the Web. If your app only runs on Android and iOS, you can [install the plugin without it](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-js-sdk.md#apps-that-only-run-on-android-and-ios).

Add Firebase to your project if you haven't already ([Android](https://firebase.google.com/docs/android/setup) / [iOS](https://firebase.google.com/docs/ios/setup)).

### Android

#### Variables

If needed, you can define the following project variable in your app’s `variables.gradle` file to change the default version of the dependency:

- `$firebaseStorageVersion` version of `com.google.firebase:firebase-storage` (default: `23.0.0`)

This can be useful if you encounter dependency conflicts with other plugins in your project.

#### Permissions

If you use the `useEmulator(...)` method, your app needs the `ACCESS_LOCAL_NETWORK` permission on Android 17 (API level 37) and later. This also applies to the address `10.0.2.2` of an Android emulator device. Add the permission to the manifest of your debug builds, for example `android/app/src/debug/AndroidManifest.xml`:

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <uses-permission android:name="android.permission.ACCESS_LOCAL_NETWORK" />
</manifest>
```

Then grant the permission, for example with `adb shell pm grant <your-app-id> android.permission.ACCESS_LOCAL_NETWORK`. See [Accessing Devices on the Local Network](https://capacitorjs.com/docs/android/configuration#accessing-devices-on-the-local-network) for other ways to grant it. Without the permission, the calls to the emulator time out.

### iOS

This plugin supports [Swift Package Manager](https://capacitorjs.com/docs/ios/spm) only. CocoaPods is not supported.

## Configuration

No configuration required for this plugin.

## Demo

A working example can be found here: [robingenz/capacitor-firebase-plugin-demo](https://github.com/robingenz/capacitor-firebase-plugin-demo)

## Starter templates

The following starter templates are available:

- [Ionstarter Angular Firebase](https://ionstarter.dev/)

## Usage

The following examples show how to upload and download files, get a download URL, list files, read and update file metadata, delete files, and connect to the Cloud Storage emulator.

### Upload a file

Upload a file to Cloud Storage. On Android and iOS, provide the `uri` to the file to upload. On the Web, provide the data to upload as a `Blob` using the `blob` option instead. The callback is invoked with the upload progress and with `completed` set to `true` once the upload is finished:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const uploadFile = async () => {
  return new Promise((resolve, reject) => {
    FirebaseStorage.uploadFile(
      {
        path: 'images/mountains.png',
        uri: 'file:///var/mobile/Containers/Data/Application/E397A70D-67E4-4258-236E-W1D9E12111D4/Library/Caches/092F8464-DE60-40B3-8A23-EB83160D9F9F/mountains.png',
      },
      (event, error) => {
        if (error) {
          reject(error);
        } else if (event?.completed) {
          resolve();
        }
      }
    );
  });
};
```

### Download a file

Download a file from Cloud Storage. On Android and iOS, the file is downloaded to the local file system using the `uri` option. On the Web, the downloaded file is returned as a `Blob` in the callback event:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const downloadFileWithFirebaseStorage = async () => {
  return new Promise((resolve, reject) => {
    FirebaseStorage.downloadFile(
      {
        path: 'images/mountains.png',
        uri: 'file:///var/mobile/Containers/Data/Application/E397A70D-67E4-4258-236E-W1D9E12111D4/Library/Caches/mountains.png', // Only available for Android and iOS
      },
      (event, error) => {
        if (error) {
          reject(error);
        } else if (event?.completed) {
          // On Web, the downloaded file is available as a Blob in event.blob
          resolve(event?.blob);
        }
      }
    );
  });
};
```

### Download a file with the Filesystem plugin

Alternatively, you can retrieve the download URL of the file and download it using the official [Capacitor Filesystem](https://capacitorjs.com/docs/apis/filesystem) plugin:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';
import { Filesystem, Directory } from '@capacitor/filesystem';

const downloadFileWithFilesystem = async () => {
  const { downloadUrl } = await FirebaseStorage.getDownloadUrl({
    path: 'images/mountains.png',
  });
  const { path } = await Filesystem.downloadFile({
    url: downloadUrl,
    path: 'mountains.png',
    directory: Directory.Cache,
  });
  return path;
};
```

### Get a download URL

Retrieve the download URL of a file, for example to display or share it:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const getDownloadUrl = async () => {
  const { downloadUrl } = await FirebaseStorage.getDownloadUrl({
    path: 'images/mountains.png',
  });
  return downloadUrl;
};
```

### List files in a directory

List the files in a directory. Use the `maxResults` and `pageToken` options to paginate through large directories:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const listFiles = async () => {
  const { items } = await FirebaseStorage.listFiles({
    path: 'images',
  });
  return items;
};
```

### Read and update file metadata

Read the metadata of a file, such as its size, content type, and timestamps, or update it, including user-defined custom metadata:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const getMetadata = async () => {
  const result = await FirebaseStorage.getMetadata({
    path: 'images/mountains.png',
  });
  return result;
};

const updateMetadata = async () => {
  await FirebaseStorage.updateMetadata({
    path: 'images/mountains.png',
    metadata: {
      contentType: 'image/png',
      customMetadata: {
        foo: 'bar',
      },
    },
  });
};
```

### Delete a file

Delete a file from Cloud Storage:

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const deleteFile = async () => {
  await FirebaseStorage.deleteFile({
    path: 'images/mountains.png',
  });
};
```

### Use the Cloud Storage emulator

During development, you can instrument your app to talk to the local Cloud Storage emulator. When using an Android emulator device, `10.0.2.2` is the special IP address to connect to the `localhost` of the host computer. Note that on Android, the cleartext traffic must be allowed, which is not intended for use in production. On Android 17 and later, your app also needs the [local network permission](#permissions):

```typescript
import { FirebaseStorage } from '@capacitor-firebase/storage';

const useEmulator = async () => {
  await FirebaseStorage.useEmulator({
    host: '10.0.2.2',
    port: 9001,
  });
};
```

## API

<docgen-index>

* [`deleteFile(...)`](#deletefile)
* [`getDownloadUrl(...)`](#getdownloadurl)
* [`getMetadata(...)`](#getmetadata)
* [`listFiles(...)`](#listfiles)
* [`updateMetadata(...)`](#updatemetadata)
* [`downloadFile(...)`](#downloadfile)
* [`uploadFile(...)`](#uploadfile)
* [`useEmulator(...)`](#useemulator)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### deleteFile(...)

```typescript
deleteFile(options: DeleteFileOptions) => Promise<void>
```

Delete a file.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#deletefileoptions">DeleteFileOptions</a></code> |

**Since:** 5.3.0

--------------------


### getDownloadUrl(...)

```typescript
getDownloadUrl(options: GetDownloadUrlOptions) => Promise<GetDownloadUrlResult>
```

Get the download url for a file.

| Param         | Type                                                                    |
| ------------- | ----------------------------------------------------------------------- |
| **`options`** | <code><a href="#getdownloadurloptions">GetDownloadUrlOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#getdownloadurlresult">GetDownloadUrlResult</a>&gt;</code>

**Since:** 5.3.0

--------------------


### getMetadata(...)

```typescript
getMetadata(options: GetMetadataOptions) => Promise<GetMetadataResult>
```

Get the metadata for a file.

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#getmetadataoptions">GetMetadataOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#getmetadataresult">GetMetadataResult</a>&gt;</code>

**Since:** 5.3.0

--------------------


### listFiles(...)

```typescript
listFiles(options: ListFilesOptions) => Promise<ListFilesResult>
```

List files in a directory.

| Param         | Type                                                          |
| ------------- | ------------------------------------------------------------- |
| **`options`** | <code><a href="#listfilesoptions">ListFilesOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#listfilesresult">ListFilesResult</a>&gt;</code>

**Since:** 5.3.0

--------------------


### updateMetadata(...)

```typescript
updateMetadata(options: UpdateMetadataOptions) => Promise<void>
```

Update the metadata for a file.

| Param         | Type                                                                    |
| ------------- | ----------------------------------------------------------------------- |
| **`options`** | <code><a href="#updatemetadataoptions">UpdateMetadataOptions</a></code> |

**Since:** 5.3.0

--------------------


### downloadFile(...)

```typescript
downloadFile(options: DownloadFileOptions, callback: DownloadFileCallback) => Promise<CallbackId>
```

Download a file.

On **Android** and **iOS**, the file is downloaded to the local file system
using the `uri` option.

On **Web**, the file is downloaded as a `Blob` and returned in the
callback event.

| Param          | Type                                                                  |
| -------------- | --------------------------------------------------------------------- |
| **`options`**  | <code><a href="#downloadfileoptions">DownloadFileOptions</a></code>   |
| **`callback`** | <code><a href="#downloadfilecallback">DownloadFileCallback</a></code> |

**Returns:** <code>Promise&lt;string&gt;</code>

**Since:** 8.2.0

--------------------


### uploadFile(...)

```typescript
uploadFile(options: UploadFileOptions, callback: UploadFileCallback) => Promise<CallbackId>
```

Upload a file.

| Param          | Type                                                              |
| -------------- | ----------------------------------------------------------------- |
| **`options`**  | <code><a href="#uploadfileoptions">UploadFileOptions</a></code>   |
| **`callback`** | <code><a href="#uploadfilecallback">UploadFileCallback</a></code> |

**Returns:** <code>Promise&lt;string&gt;</code>

**Since:** 5.3.0

--------------------


### useEmulator(...)

```typescript
useEmulator(options: UseEmulatorOptions) => Promise<void>
```

Instrument your app to talk to the Cloud Storage emulator.

On Android, the cleartext traffic must be allowed. On the Capacitor configuration:
```
{
  server: {
    cleartext: true
  }
}
```
**The cleartext traffic is not intended for use in production.**

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#useemulatoroptions">UseEmulatorOptions</a></code> |

**Since:** 6.1.0

--------------------


### Interfaces


#### DeleteFileOptions

| Prop       | Type                | Description                                                   | Since |
| ---------- | ------------------- | ------------------------------------------------------------- | ----- |
| **`path`** | <code>string</code> | The full path to the file to delete, including the file name. | 5.3.0 |


#### GetDownloadUrlResult

| Prop              | Type                | Description                    | Since |
| ----------------- | ------------------- | ------------------------------ | ----- |
| **`downloadUrl`** | <code>string</code> | The download url for the file. | 5.3.0 |


#### GetDownloadUrlOptions

| Prop       | Type                | Description                                                                     | Since |
| ---------- | ------------------- | ------------------------------------------------------------------------------- | ----- |
| **`path`** | <code>string</code> | The full path to the file to get the download url for, including the file name. | 5.3.0 |


#### GetMetadataResult

| Prop                     | Type                                    | Description                                                                       | Since |
| ------------------------ | --------------------------------------- | --------------------------------------------------------------------------------- | ----- |
| **`bucket`**             | <code>string</code>                     | The bucket this file is contained in.                                             | 5.3.0 |
| **`createdAt`**          | <code>number</code>                     | The timestamp at which the file was created in milliseconds since the epoch.      | 5.3.0 |
| **`generation`**         | <code>string</code>                     | The object's generation.                                                          | 5.3.0 |
| **`md5Hash`**            | <code>string</code>                     | The md5 hash of the file.                                                         | 5.3.0 |
| **`metadataGeneration`** | <code>string</code>                     | The object's metadata generation.                                                 | 5.3.0 |
| **`name`**               | <code>string</code>                     | The short name of this file, which is the last component of the full path.        | 5.3.0 |
| **`path`**               | <code>string</code>                     | The full path to the file, including the file name.                               | 5.3.0 |
| **`size`**               | <code>number</code>                     | The size of the file in bytes.                                                    | 5.3.0 |
| **`updatedAt`**          | <code>number</code>                     | The timestamp at which the file was last updated in milliseconds since the epoch. | 5.3.0 |
| **`cacheControl`**       | <code>string</code>                     | Served as the `Cache-Control` header on object download.                          | 6.1.0 |
| **`contentDisposition`** | <code>string</code>                     | Served as the `Content-Disposition` header on object download.                    | 6.1.0 |
| **`contentEncoding`**    | <code>string</code>                     | Served as the `Content-Encoding` header on object download.                       | 6.1.0 |
| **`contentLanguage`**    | <code>string</code>                     | Served as the `Content-Language` header on object download.                       | 6.1.0 |
| **`contentType`**        | <code>string</code>                     | Served as the `Content-Type` header on object download.                           | 6.1.0 |
| **`customMetadata`**     | <code>{ [key: string]: string; }</code> | Additional user-defined custom metadata.                                          | 6.1.0 |


#### GetMetadataOptions

| Prop       | Type                | Description                                                                 | Since |
| ---------- | ------------------- | --------------------------------------------------------------------------- | ----- |
| **`path`** | <code>string</code> | The full path to the file to get the metadata for, including the file name. | 5.3.0 |


#### ListFilesResult

| Prop                | Type                            | Description                                                                           | Since |
| ------------------- | ------------------------------- | ------------------------------------------------------------------------------------- | ----- |
| **`items`**         | <code>StorageReference[]</code> | The list of files in the directory.                                                   | 5.3.0 |
| **`nextPageToken`** | <code>string</code>             | If set, there might be more results for this list. Use this token to resume the list. | 5.3.0 |


#### StorageReference

| Prop         | Type                | Description                                                                | Since |
| ------------ | ------------------- | -------------------------------------------------------------------------- | ----- |
| **`bucket`** | <code>string</code> | The bucket this file is contained in.                                      | 5.3.0 |
| **`path`**   | <code>string</code> | The full path to the file, including the file name.                        | 5.3.0 |
| **`name`**   | <code>string</code> | The short name of this file, which is the last component of the full path. | 5.3.0 |


#### ListFilesOptions

| Prop             | Type                | Description                                                                                                             | Default           | Since |
| ---------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------- | ----------------- | ----- |
| **`path`**       | <code>string</code> | The full path to the directory to list files for.                                                                       |                   | 5.3.0 |
| **`maxResults`** | <code>number</code> | The maximum number of results to return.                                                                                | <code>1000</code> | 5.3.0 |
| **`pageToken`**  | <code>string</code> | The page token, returned by a previous call to this method. If provided, listing is resumed from the previous position. |                   | 5.3.0 |


#### UpdateMetadataOptions

| Prop           | Type                                                          | Description                                                                    | Since |
| -------------- | ------------------------------------------------------------- | ------------------------------------------------------------------------------ | ----- |
| **`path`**     | <code>string</code>                                           | The full path to the file to update the metadata for, including the file name. | 5.3.0 |
| **`metadata`** | <code><a href="#settablemetadata">SettableMetadata</a></code> | The metadata to update.                                                        | 5.3.0 |


#### SettableMetadata

| Prop                     | Type                                    | Description                                                    | Since |
| ------------------------ | --------------------------------------- | -------------------------------------------------------------- | ----- |
| **`cacheControl`**       | <code>string</code>                     | Served as the `Cache-Control` header on object download.       | 5.3.0 |
| **`contentDisposition`** | <code>string</code>                     | Served as the `Content-Disposition` header on object download. | 5.3.0 |
| **`contentEncoding`**    | <code>string</code>                     | Served as the `Content-Encoding` header on object download.    | 5.3.0 |
| **`contentLanguage`**    | <code>string</code>                     | Served as the `Content-Language` header on object download.    | 5.3.0 |
| **`contentType`**        | <code>string</code>                     | Served as the `Content-Type` header on object download.        | 5.3.0 |
| **`customMetadata`**     | <code>{ [key: string]: string; }</code> | Additional user-defined custom metadata.                       | 5.3.0 |


#### DownloadFileOptions

| Prop       | Type                | Description                                                          | Since |
| ---------- | ------------------- | -------------------------------------------------------------------- | ----- |
| **`path`** | <code>string</code> | The full path to the file to download, including the file name.      | 8.2.0 |
| **`uri`**  | <code>string</code> | The uri to download the file to. Only available for Android and iOS. | 8.2.0 |


#### DownloadFileCallbackEvent

| Prop                   | Type                 | Description                                                                         | Since |
| ---------------------- | -------------------- | ----------------------------------------------------------------------------------- | ----- |
| **`progress`**         | <code>number</code>  | The download progress, as a percentage between 0 and 1.                             | 8.2.0 |
| **`bytesTransferred`** | <code>number</code>  | The number of bytes that have been transferred. Only available for Android and Web. | 8.2.0 |
| **`totalBytes`**       | <code>number</code>  | The total number of bytes to be transferred. Only available for Android and Web.    | 8.2.0 |
| **`completed`**        | <code>boolean</code> | Whether the download is completed or not.                                           | 8.2.0 |
| **`blob`**             | <code>Blob</code>    | The downloaded file as a Blob. Only available for Web.                              | 8.2.0 |


#### UploadFileOptions

| Prop           | Type                                                      | Description                                                           | Since |
| -------------- | --------------------------------------------------------- | --------------------------------------------------------------------- | ----- |
| **`blob`**     | <code>Blob</code>                                         | The data to upload. Only available for Web.                           | 5.3.0 |
| **`path`**     | <code>string</code>                                       | The full path where data should be uploaded, including the file name. | 5.3.0 |
| **`uri`**      | <code>string</code>                                       | The uri to the file to upload. Only available for Android and iOS.    | 5.3.0 |
| **`metadata`** | <code><a href="#uploadmetadata">UploadMetadata</a></code> | The metadata to set for the file.                                     | 5.4.0 |


#### UploadMetadata

| Prop          | Type                | Description                                                      | Since |
| ------------- | ------------------- | ---------------------------------------------------------------- | ----- |
| **`md5Hash`** | <code>string</code> | The base64-encoded MD5 hash of the file. Only available for Web. | 5.4.0 |


#### UploadFileCallbackEvent

| Prop                   | Type                 | Description                                                                         | Since |
| ---------------------- | -------------------- | ----------------------------------------------------------------------------------- | ----- |
| **`progress`**         | <code>number</code>  | The upload progress, as a percentage between 0 and 1.                               | 5.3.0 |
| **`bytesTransferred`** | <code>number</code>  | The number of bytes that have been transferred. Only available for Android and Web. | 5.3.0 |
| **`totalBytes`**       | <code>number</code>  | The total number of bytes to be transferred. Only available for Android and Web.    | 5.3.0 |
| **`completed`**        | <code>boolean</code> | Whether the upload is completed or not.                                             | 5.3.0 |


#### UseEmulatorOptions

| Prop       | Type                | Description                                                                                                                                                                     | Default           | Since |
| ---------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------- | ----- |
| **`host`** | <code>string</code> | The emulator host without any port or scheme. Note when using a Android Emulator device: 10.0.2.2 is the special IP address to connect to the 'localhost' of the host computer. |                   | 6.1.0 |
| **`port`** | <code>number</code> | The emulator port.                                                                                                                                                              | <code>9199</code> | 6.1.0 |


### Type Aliases


#### DownloadFileCallback

<code>(event: <a href="#downloadfilecallbackevent">DownloadFileCallbackEvent</a> | null, error: any): void</code>


#### CallbackId

<code>string</code>


#### UploadFileCallback

<code>(event: <a href="#uploadfilecallbackevent">UploadFileCallbackEvent</a> | null, error: any): void</code>

</docgen-api>

## FAQ

### How do I track the progress of an upload or download?

The `uploadFile(...)` and `downloadFile(...)` methods accept a callback that is invoked with events containing the `progress` as a fraction between 0 and 1 and a `completed` flag. The `bytesTransferred` and `totalBytes` properties are only available on Android and Web.

### How does downloading a file differ between the platforms?

On Android and iOS, the file is downloaded to the local file system using the `uri` option. On the Web, the downloaded file is returned as a `Blob` in the callback event. Alternatively, you can retrieve the download URL with `getDownloadUrl(...)` and download the file with the official Capacitor Filesystem plugin, as shown in the [usage example](#download-a-file-with-the-filesystem-plugin) above.

### How do I upload a file selected by the user?

On Android and iOS, pass the `uri` of the file to the `uploadFile(...)` method. On the Web, pass the data as a `Blob` using the `blob` option instead. You can use the [File Picker](https://capawesome.io/docs/sdks/capacitor/file-picker/) plugin to let the user select a file on the device.

### How can I store additional information about a file?

You can set metadata for a file when uploading it using the `metadata` option or update it later with `updateMetadata(...)`, including user-defined key-value pairs via `customMetadata`. Use `getMetadata(...)` to read the metadata of a file, such as its size, content type, and timestamps.

### Can I test against the Cloud Storage emulator?

Yes, use the `useEmulator(...)` method to instrument your app to talk to the local Cloud Storage emulator, as shown in the [usage example](#use-the-cloud-storage-emulator) above. When testing on an Android emulator device, use `10.0.2.2` as the host to reach the `localhost` of the host computer. Keep in mind that on Android, the cleartext traffic must be allowed for this, which is not intended for use in production. On Android 17 and later, your app also needs the [local network permission](#permissions). On a real iOS device, calls reject with an `unauthenticated` error if a user is signed in and the emulator is reached over HTTP at a host other than `localhost`. Use the simulator or HTTPS in this case.

## Related Plugins

- [File Picker](https://capawesome.io/docs/sdks/capacitor/file-picker/): Let the user select a file, directory, image, or video from the device.
- [File Compressor](https://capawesome.io/docs/sdks/capacitor/file-compressor/): Compress files such as PNG, JPEG, and WebP images before uploading them.
- [Firebase Cloud Firestore](https://capawesome.io/docs/sdks/capacitor/firebase/cloud-firestore/): Store and sync app data in Cloud Firestore.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/storage/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/storage/LICENSE).

[^1]: This project is not affiliated with, endorsed by, sponsored by, or approved by Google LLC or any of their affiliates or subsidiaries.
