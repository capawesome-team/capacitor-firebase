# Capacitor Firebase Cloud Messaging Plugin

Unofficial Capacitor plugin for [Firebase Cloud Messaging](https://firebase.google.com/docs/cloud-messaging).[^1]

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Thousands of teams ship faster with Capawesome Cloud Native Builds and Live Updates" src="https://capawesome.io/assets/banners/cloud-teams-ship-faster-with-capacitor.png" />
  </a>
</div>

## Use Cases

The Firebase Cloud Messaging plugin is typically used to engage and re-engage users with push notifications, for example:

- **Push notifications**: Notify users about new content, messages, or offers, even when the app is not in the foreground.
- **Topic-based messaging**: Let users subscribe to topics such as news categories and send a message to all subscribers of a topic at once.
- **Device targeting**: Retrieve the FCM token of a device to send push messages to specific users or devices.
- **Background data sync**: Receive data push notifications in the background to keep the content of your app up to date.
- **Notification management**: List, remove, or clear the notifications that are visible on the notifications screen.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 9.x.x          | >=9.x.x           | Active support |
| 8.x.x          | 8.x.x             | Deprecated     |
| 7.x.x          | 7.x.x             | Deprecated     |
| 6.x.x          | 6.x.x             | Deprecated     |
| 5.x.x          | 5.x.x             | Deprecated     |
| 1.x.x          | 4.x.x             | Deprecated     |

## Guides

- [The Push Notifications Guide for Capacitor](https://capawesome.io/blog/capacitor-push-notifications-guide/)
- [How to Use Firebase in a Capacitor App](https://capawesome.io/blog/how-to-use-firebase-in-a-capacitor-app/): From push notifications to analytics and crash reporting — every Firebase plugin in one guide.

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Paste the following prompt into your AI tool:

```
Install the `@capacitor-firebase/messaging` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/firebase/cloud-messaging.md. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capacitor-firebase/messaging firebase
npx cap sync
```

The plugin only needs the `firebase` package on the Web. If your app only runs on Android and iOS, you can [install the plugin without it](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-js-sdk.md#apps-that-only-run-on-android-and-ios).

Add Firebase to your project if you haven't already ([Android](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#android) / [iOS](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#ios) / [Web](https://github.com/capawesome-team/capacitor-firebase/blob/main/docs/firebase-setup.md#web)).

### Android

#### Push Notification Icon

The Push Notification icon with the appropriate name should be added to the `android/app/src/main/AndroidManifest.xml` file:

```xml
<meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/push_icon_name" />
```

If no icon is specified, Android uses the application icon, but the push icon should be white pixels on a transparent background. Since the application icon does not usually look like this, it shows a white square or circle. Therefore, it is recommended to provide a separate icon for push notifications.

#### Enable Firebase Installation IDs

To use `register()`, `unregister()` and the `registered`/`unregistered` events, enable Firebase Installation IDs by adding this metadata value to the `android/app/src/main/AndroidManifest.xml` file:

```xml
<meta-data
    android:name="firebase_messaging_installation_id_enabled"
    android:value="true" />
```

> [!IMPORTANT]
> This switches the app from FCM registration tokens to Firebase Installation IDs. Once enabled, `getToken()` and `deleteToken()` reject and the `tokenReceived` event is no longer emitted. Without it, `register()` and `unregister()` reject.

#### Prevent auto initialization

When the app instance is registered, the library uploads the identifier and configuration data to Firebase.
If you prefer to prevent automatic registration, disable Analytics collection and FCM auto initialization by adding these metadata values to the `android/app/src/main/AndroidManifest.xml` file:

```xml
<meta-data
    android:name="firebase_messaging_auto_init_enabled"
    android:value="false" />
<meta-data
    android:name="firebase_analytics_collection_enabled"
    android:value="false" />
```

### iOS

#### CocoaPods

This plugin does not support CocoaPods, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate.

#### Setup

> **Important**: Make sure that no other Capacitor Push Notification plugin is installed (see [here](https://github.com/capawesome-team/capacitor-firebase/pull/267#issuecomment-1328885820)).

See [Prerequisites](https://capacitorjs.com/docs/guides/push-notifications-firebase#prerequisites) and complete the prerequisites first.

See [Upload the APNS Certificate or Key to Firebase](https://capacitorjs.com/docs/guides/push-notifications-firebase#upload-the-apns-certificate-or-key-to-firebase) and follow the instructions to upload the APNS Certificate or APNS Auth Key to Firebase.

> If you have difficulties with the instructions, you can also look at the corresponding sections of [this guide](https://capawesome.io/blog/capacitor-push-notifications-guide/#ios).

Add the following import to your app's `AppDelegate.swift`:

```swift
import FirebaseMessagingPlugin
```

Then add the following functions to the `AppDelegate` class:

```swift
func application(_ application: UIApplication, didRegisterForRemoteNotificationsWithDeviceToken deviceToken: Data) {
  NotificationCenter.default.post(name: .capacitorDidRegisterForRemoteNotifications, object: deviceToken)
}

func application(_ application: UIApplication, didFailToRegisterForRemoteNotificationsWithError error: Error) {
  NotificationCenter.default.post(name: .capacitorDidFailToRegisterForRemoteNotifications, object: error)
}

func application(_ application: UIApplication, didReceiveRemoteNotification userInfo: [AnyHashable : Any], fetchCompletionHandler completionHandler: @escaping (UIBackgroundFetchResult) -> Void) {
  FirebaseMessagingPlugin.handleRemoteNotificationReceived(userInfo, completionHandler: completionHandler)
}
```

The plugin calls `completionHandler` for you. It does so when your app calls [`completeNotification(...)`](#completenotification), and at the latest 25 seconds after the notification was received. If your app calls it itself, pass `nil` instead.

#### Silent push notifications

To receive silent push notifications while your app is in the background, add the `remote-notification` background mode to your `ios/App/App/Info.plist`:

```xml
<key>UIBackgroundModes</key>
<array>
  <string>remote-notification</string>
</array>
```

#### Enable Firebase Installation IDs

To use `register()`, `unregister()` and the `registered`/`unregistered` events, enable Firebase Installation IDs by editing your `ios/App/App/Info.plist` and setting the `FirebaseMessagingInstallationIdEnabled` key to `YES`:

```xml
<key>FirebaseMessagingInstallationIdEnabled</key>
<true/>
```

> [!IMPORTANT]
> This switches the app from FCM registration tokens to Firebase Installation IDs. Once enabled, `getToken()` and `deleteToken()` reject and the `tokenReceived` event is no longer emitted. Without it, `register()` and `unregister()` reject.

#### Prevent auto initialization

When the app instance is registered, the library uploads the identifier and configuration data to Firebase.
If you prefer to prevent automatic registration, disable FCM auto initialization by editing your `ios/App/App/Info.plist` and set `FirebaseMessagingAutoInitEnabled` key to `NO`.

### Web

1. See [Configure Web Credentials with FCM](https://firebase.google.com/docs/cloud-messaging/js/client#configure_web_credentials_with) and follow the instructions to configure your web credentials correctly.
1. Add a `firebase-messaging-sw.js` file to the root of your domain. This file can be empty if you do not want to receive push notifications in the background.
   See [Setting notification options in the service worker](https://firebase.google.com/docs/cloud-messaging/js/receive#setting_notification_options_in_the_service_worker) for more information.

## Configuration

<docgen-config>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

On iOS you can configure the way the push notifications are displayed when the app is in foreground.

| Prop                      | Type                              | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Default                                  | Since |
| ------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------- | ----- |
| **`presentationOptions`** | <code>PresentationOption[]</code> | This is an array of strings you can combine. Possible values in the array are: - `badge`: badge count on the app icon is updated (default value) - `sound`: the device will ring/vibrate when the push notification is received - `alert`: the push notification is displayed as a banner and in the notification list - `criticalAlert`: the push notification is displayed in a native dialog and bypasses the mute switch An empty array can be provided if none of the options are desired. Only available for iOS. | <code>["alert", "badge", "sound"]</code> | 0.2.2 |

### Examples

In `capacitor.config.json`:

```json
{
  "plugins": {
    "FirebaseMessaging": {
      "presentationOptions": ["alert", "badge", "sound"]
    }
  }
}
```

In `capacitor.config.ts`:

```ts
/// <reference types="@capacitor-firebase/messaging" />

import { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  plugins: {
    FirebaseMessaging: {
      presentationOptions: ["alert", "badge", "sound"],
    },
  },
};

export default config;
```

</docgen-config>

## Demo

A working example can be found here: [robingenz/capacitor-firebase-plugin-demo](https://github.com/robingenz/capacitor-firebase-plugin-demo)

## Starter templates

The following starter templates are available:

- [Ionstarter Angular Firebase](https://ionstarter.dev/)

## Usage

The following examples show how to check and request notification permissions, manage the FCM token, listen for incoming notifications and their actions, subscribe to topics, and manage delivered notifications.

### Check and request permissions

Check and request the permission to receive push notifications. On Android, these methods only need to be called on Android 13+:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const checkPermissions = async () => {
  const result = await FirebaseMessaging.checkPermissions();
  return result.receive;
};

const requestPermissions = async () => {
  const result = await FirebaseMessaging.requestPermissions();
  return result.receive;
};
```

### Register with a Firebase Installation ID

Register the app instance with FCM using its Firebase Installation ID (FID). On [Android](#enable-firebase-installation-ids) and [iOS](#enable-firebase-installation-ids-1), enable Firebase Installation IDs first.

The FID is not returned by `register()`. It is delivered via the `registered` event. Upload it to your application server so it can be used as the target for push messages, and remove any legacy FCM token previously stored for this app instance. Unregister, for example when a user signs out, to stop receiving push notifications. The `unregistered` event is emitted with the FID that is no longer active:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const register = async () => {
  await FirebaseMessaging.addListener('registered', event => {
    console.log('registered', { event });
  });
  await FirebaseMessaging.addListener('unregistered', event => {
    console.log('unregistered', { event });
  });
  await FirebaseMessaging.register();
};

const unregister = async () => {
  await FirebaseMessaging.unregister();
};
```

Things to know:

- `register()` does not change FCM auto-init. On the Web, and on [Android](#prevent-auto-initialization) and [iOS](#prevent-auto-initialization-1) while auto-init is off, the app instance only registers when you call `register()`, so call it at every app start.
- The `registered` event is emitted after every successful `register()` call, also if the FID has not changed.
- While FCM auto-init is on, the SDK may register the app instance again after `unregister()`, for example at the next app start.
- On your server, use the `fid` field of the FCM HTTP v1 API to send a message to the FID.
- Subscribe to your topics again when the FID changes.
- On the Web, do not use `register()` together with `getToken()`.
- On the Web, a call of a callable function can stop the delivery of messages to the FID, because the Firebase JavaScript SDK then requests an FCM registration token on its own. See [firebase-js-sdk#10135](https://github.com/firebase/firebase-js-sdk/issues/10135).
- On Android, a callable function no longer receives an FCM registration token (`instanceIdToken`) once Firebase Installation IDs are enabled.

### Retrieve or delete the FCM token (deprecated)

> [!WARNING]
> FCM registration tokens are superseded by Firebase Installation IDs. Use `register()`, `unregister()` and the `registered`/`unregistered` events instead (see above).

Register the app to receive push notifications and retrieve the FCM token that can be used to send push messages to the device. Delete the token, for example when a user signs out, to stop receiving push notifications. You can also be notified when a new token is received using the `tokenReceived` event, which is only available on Android and iOS:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const getToken = async () => {
  const result = await FirebaseMessaging.getToken();
  return result.token;
};

const deleteToken = async () => {
  await FirebaseMessaging.deleteToken();
};

const addTokenReceivedListener = async () => {
  await FirebaseMessaging.addListener('tokenReceived', event => {
    console.log('tokenReceived', { event });
  });
};
```

### Listen for incoming push notifications

Be notified when a push notification is received. If the app is in the background, this listener is only called for data push notifications on Android and for silent push notifications on iOS:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const addNotificationReceivedListener = async () => {
  await FirebaseMessaging.addListener('notificationReceived', event => {
    console.log('notificationReceived', { event });
  });
};
```

### Complete a silent push notification

Tell iOS when your app has finished handling a silent push notification, so that iOS can suspend the app again. Call this from your `notificationReceived` listener. If your app does not, the plugin tells iOS itself, 25 seconds after the notification was received. Only available on iOS:

```typescript
import { Capacitor } from '@capacitor/core';
import type { NotificationReceivedEvent } from '@capacitor-firebase/messaging';
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const completeNotification = async (event: NotificationReceivedEvent) => {
  const id = event.notification.id;
  if (Capacitor.getPlatform() === 'ios' && id) {
    await FirebaseMessaging.completeNotification({ id });
  }
};
```

### React to notification actions

Be notified when an action is performed on a push notification, for example when the user taps on it. Only available on Android and iOS:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const addNotificationActionPerformedListener = async () => {
  await FirebaseMessaging.addListener('notificationActionPerformed', event => {
    console.log('notificationActionPerformed', { event });
  });
};
```

### Subscribe to topics

Subscribe to or unsubscribe from a topic to receive push messages that are sent to that topic. Only available on Android and iOS:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const subscribeToTopic = async () => {
  await FirebaseMessaging.subscribeToTopic({ topic: 'news' });
};

const unsubscribeFromTopic = async () => {
  await FirebaseMessaging.unsubscribeFromTopic({ topic: 'news' });
};
```

### Manage delivered notifications

Get, remove, or clear the notifications that are currently visible on the notifications screen. Only available on Android and iOS:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const getDeliveredNotifications = async () => {
  const result = await FirebaseMessaging.getDeliveredNotifications();
  return result.notifications;
};

const removeDeliveredNotifications = async () => {
  await FirebaseMessaging.removeDeliveredNotifications({
    notifications: [
      {
        id: '798dfhliblqew89pzads',
      },
    ],
  });
};

const removeAllDeliveredNotifications = async () => {
  await FirebaseMessaging.removeAllDeliveredNotifications();
};
```

### Remove all listeners

Remove all listeners that have been added for this plugin:

```typescript
import { FirebaseMessaging } from '@capacitor-firebase/messaging';

const removeAllListeners = async () => {
  await FirebaseMessaging.removeAllListeners();
};
```

## API

<docgen-index>

* [`checkPermissions()`](#checkpermissions)
* [`requestPermissions()`](#requestpermissions)
* [`isAvailable()`](#isavailable)
* [`isSupported()`](#issupported)
* [`register(...)`](#register)
* [`unregister()`](#unregister)
* [`getToken(...)`](#gettoken)
* [`deleteToken()`](#deletetoken)
* [`getDeliveredNotifications()`](#getdeliverednotifications)
* [`removeDeliveredNotifications(...)`](#removedeliverednotifications)
* [`removeAllDeliveredNotifications()`](#removealldeliverednotifications)
* [`completeNotification(...)`](#completenotification)
* [`subscribeToTopic(...)`](#subscribetotopic)
* [`unsubscribeFromTopic(...)`](#unsubscribefromtopic)
* [`createChannel(...)`](#createchannel)
* [`deleteChannel(...)`](#deletechannel)
* [`listChannels()`](#listchannels)
* [`addListener('registered', ...)`](#addlistenerregistered-)
* [`addListener('unregistered', ...)`](#addlistenerunregistered-)
* [`addListener('tokenReceived', ...)`](#addlistenertokenreceived-)
* [`addListener('notificationReceived', ...)`](#addlistenernotificationreceived-)
* [`addListener('notificationActionPerformed', ...)`](#addlistenernotificationactionperformed-)
* [`addListener('apnsTokenReceived', ...)`](#addlistenerapnstokenreceived-)
* [`removeAllListeners()`](#removealllisteners)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### checkPermissions()

```typescript
checkPermissions() => Promise<PermissionStatus>
```

Check permission to receive push notifications.

On **Android**, this method only needs to be called on Android 13+.

**Returns:** <code>Promise&lt;<a href="#permissionstatus">PermissionStatus</a>&gt;</code>

**Since:** 0.2.2

--------------------


### requestPermissions()

```typescript
requestPermissions() => Promise<PermissionStatus>
```

Request permission to receive push notifications.

On **Android**, this method only needs to be called on Android 13+.

**Returns:** <code>Promise&lt;<a href="#permissionstatus">PermissionStatus</a>&gt;</code>

**Since:** 0.2.2

--------------------


### isAvailable()

```typescript
isAvailable() => Promise<IsAvailableResult>
```

Check whether push notifications are available on the device.

On **Android**, this resolves to `false` if Google Play services is
missing, outdated, disabled or being updated on the device.

On **iOS**, this always resolves to `true`.

On **Web**, this resolves to `false` if the browser does not have all
the APIs or blocks the storage that Firebase Cloud Messaging needs.

**Returns:** <code>Promise&lt;<a href="#isavailableresult">IsAvailableResult</a>&gt;</code>

**Since:** 9.0.0

--------------------


### isSupported()

```typescript
isSupported() => Promise<IsSupportedResult>
```

Checks if all required APIs exist.

Always returns `true` on Android and iOS.

**Returns:** <code>Promise&lt;<a href="#issupportedresult">IsSupportedResult</a>&gt;</code>

**Since:** 0.3.1

--------------------


### register(...)

```typescript
register(options?: RegisterOptions | undefined) => Promise<void>
```

Register the app instance with FCM using its Firebase Installation ID (FID).

The FID is not returned by this method. It is delivered via the
`registered` event instead. Once you receive an FID, upload it to
your application server and remove any legacy FCM token previously
associated with this app instance.

The `registered` event is emitted after every successful call, also if
the FID has not changed.

This method does not change FCM auto-init. On Web, and on Android and iOS
while auto-init is off, the app instance only registers when you call
this method, so call it at every app start.

On Android and iOS, Firebase Installation IDs must be enabled first.
Otherwise, this method rejects.

On Web, this method requests the notification permission if it has not
been granted or denied yet, and rejects if the permission is denied.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#registeroptions">RegisterOptions</a></code> |

**Since:** 9.0.0

--------------------


### unregister()

```typescript
unregister() => Promise<void>
```

Unregister the app instance from FCM by deleting its FID-based registration.
Can be called, for example, when a user signs out.

On success, the `unregistered` event is emitted with the unregistered FID.

If FCM auto-init is on, the SDK may register the app instance again,
for example at the next app start.

On Android and iOS, Firebase Installation IDs must be enabled first.
Otherwise, this method rejects.

**Since:** 9.0.0

--------------------


### getToken(...)

```typescript
getToken(options?: GetTokenOptions | undefined) => Promise<GetTokenResult>
```

Register the app to receive push notifications.
Returns a FCM token that can be used to send push messages to that Messaging instance.

This method also re-enables FCM auto-init.

On Android and iOS, this method rejects once Firebase Installation IDs are enabled.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#gettokenoptions">GetTokenOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#gettokenresult">GetTokenResult</a>&gt;</code>

**Since:** 0.2.2

--------------------


### deleteToken()

```typescript
deleteToken() => Promise<void>
```

Delete the FCM token and unregister the app to stop receiving push notifications.
Can be called, for example, when a user signs out.

On Android and iOS, this method rejects once Firebase Installation IDs are enabled.

**Since:** 0.2.2

--------------------


### getDeliveredNotifications()

```typescript
getDeliveredNotifications() => Promise<GetDeliveredNotificationsResult>
```

Get a list of notifications that are visible on the notifications screen.

Note: This will return all delivered notifications, including local notifications, and not just FCM notifications.

On Android, the data field of the FCM notification will NOT be included.

Only available for Android and iOS.

**Returns:** <code>Promise&lt;<a href="#getdeliverednotificationsresult">GetDeliveredNotificationsResult</a>&gt;</code>

**Since:** 0.2.2

--------------------


### removeDeliveredNotifications(...)

```typescript
removeDeliveredNotifications(options: RemoveDeliveredNotificationsOptions) => Promise<void>
```

Remove specific notifications from the notifications screen.

Only available for Android and iOS.

| Param         | Type                                                                                                |
| ------------- | --------------------------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#removedeliverednotificationsoptions">RemoveDeliveredNotificationsOptions</a></code> |

**Since:** 0.2.2

--------------------


### removeAllDeliveredNotifications()

```typescript
removeAllDeliveredNotifications() => Promise<void>
```

Remove all notifications from the notifications screen.

Note: This will remove all delivered notifications, including local notifications, and not just FCM notifications.

Only available for Android and iOS.

**Since:** 0.2.2

--------------------


### completeNotification(...)

```typescript
completeNotification(options: CompleteNotificationOptions) => Promise<void>
```

Tell iOS that the app has finished handling a silent push notification
that it received through the `notificationReceived` listener.
iOS can then suspend the app again.

If the app does not call this method, the plugin tells iOS itself,
25 seconds after the notification was received.
The call resolves without effect if no notification with this `id`
waits to be completed.

Only available for iOS.

| Param         | Type                                                                                |
| ------------- | ----------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#completenotificationoptions">CompleteNotificationOptions</a></code> |

**Since:** 9.0.0

--------------------


### subscribeToTopic(...)

```typescript
subscribeToTopic(options: SubscribeToTopicOptions) => Promise<void>
```

Subscribes to a topic.
The call resolves once the server has confirmed the subscription.

On Android, the call waits while the device has no network connection.
On an Android device without Google Play services, it never returns. Call
`isAvailable()` first.

Only available for Android and iOS.

| Param         | Type                                                                        |
| ------------- | --------------------------------------------------------------------------- |
| **`options`** | <code><a href="#subscribetotopicoptions">SubscribeToTopicOptions</a></code> |

**Since:** 0.2.2

--------------------


### unsubscribeFromTopic(...)

```typescript
unsubscribeFromTopic(options: UnsubscribeFromTopicOptions) => Promise<void>
```

Unsubscribes from a topic.
The call resolves once the server has confirmed it.

On Android, the call waits while the device has no network connection.
On an Android device without Google Play services, it never returns. Call
`isAvailable()` first.

Only available for Android and iOS.

| Param         | Type                                                                                |
| ------------- | ----------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#unsubscribefromtopicoptions">UnsubscribeFromTopicOptions</a></code> |

**Since:** 0.2.2

--------------------


### createChannel(...)

```typescript
createChannel(options: CreateChannelOptions) => Promise<void>
```

Create a notification channel.

Only available for Android (SDK 26+).

| Param         | Type                                        |
| ------------- | ------------------------------------------- |
| **`options`** | <code><a href="#channel">Channel</a></code> |

**Since:** 1.4.0

--------------------


### deleteChannel(...)

```typescript
deleteChannel(options: DeleteChannelOptions) => Promise<void>
```

Delete a notification channel.

Only available for Android (SDK 26+).

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code><a href="#deletechanneloptions">DeleteChannelOptions</a></code> |

**Since:** 1.4.0

--------------------


### listChannels()

```typescript
listChannels() => Promise<ListChannelsResult>
```

List the available notification channels.

Only available for Android (SDK 26+).

**Returns:** <code>Promise&lt;<a href="#listchannelsresult">ListChannelsResult</a>&gt;</code>

**Since:** 1.4.0

--------------------


### addListener('registered', ...)

```typescript
addListener(eventName: 'registered', listenerFunc: RegisteredListener) => Promise<PluginListenerHandle>
```

Called when the app instance is registered with FCM via its Firebase Installation ID (FID).

Use the FID to target this app instance from your application server.

On Android and iOS, this event is only emitted when Firebase Installation IDs are enabled.

| Param              | Type                                                              |
| ------------------ | ----------------------------------------------------------------- |
| **`eventName`**    | <code>'registered'</code>                                         |
| **`listenerFunc`** | <code><a href="#registeredlistener">RegisteredListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 9.0.0

--------------------


### addListener('unregistered', ...)

```typescript
addListener(eventName: 'unregistered', listenerFunc: UnregisteredListener) => Promise<PluginListenerHandle>
```

Called when the app instance is unregistered from FCM (the FID is no longer active).

Use this to remove the FID from your application server.

On Android and iOS, this event is only emitted when Firebase Installation IDs are enabled.

| Param              | Type                                                                  |
| ------------------ | --------------------------------------------------------------------- |
| **`eventName`**    | <code>'unregistered'</code>                                           |
| **`listenerFunc`** | <code><a href="#unregisteredlistener">UnregisteredListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 9.0.0

--------------------


### addListener('tokenReceived', ...)

```typescript
addListener(eventName: 'tokenReceived', listenerFunc: TokenReceivedListener) => Promise<PluginListenerHandle>
```

Called when a new FCM token is received.

Only available for Android and iOS.

This event is no longer emitted once Firebase Installation IDs are enabled.

| Param              | Type                                                                    |
| ------------------ | ----------------------------------------------------------------------- |
| **`eventName`**    | <code>'tokenReceived'</code>                                            |
| **`listenerFunc`** | <code><a href="#tokenreceivedlistener">TokenReceivedListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.2.2

--------------------


### addListener('notificationReceived', ...)

```typescript
addListener(eventName: 'notificationReceived', listenerFunc: NotificationReceivedListener) => Promise<PluginListenerHandle>
```

Called when a new push notification is received.

On **Android**, this listener is called for every push notification if the app is in the _foreground_.
If the app is in the _background_, then this listener is only called on data push notifications.
See https://firebase.google.com/docs/cloud-messaging/android/receive#handling_messages for more information.

On **iOS**, this listener is called for every push notification if the app is in the _foreground_.
If the app is in the _background_, then this listener is only called for silent push notifications (messages with the `content-available` key).
Call `completeNotification(...)` when the app has finished handling a silent push notification.
See https://developer.apple.com/library/archive/documentation/NetworkingInternet/Conceptual/RemoteNotificationsPG/PayloadKeyReference.html for more information.

| Param              | Type                                                                                  |
| ------------------ | ------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'notificationReceived'</code>                                                   |
| **`listenerFunc`** | <code><a href="#notificationreceivedlistener">NotificationReceivedListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.2.2

--------------------


### addListener('notificationActionPerformed', ...)

```typescript
addListener(eventName: 'notificationActionPerformed', listenerFunc: NotificationActionPerformedListener) => Promise<PluginListenerHandle>
```

Called when a new push notification action is performed.

Only available for Android and iOS.

| Param              | Type                                                                                                |
| ------------------ | --------------------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'notificationActionPerformed'</code>                                                          |
| **`listenerFunc`** | <code><a href="#notificationactionperformedlistener">NotificationActionPerformedListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.2.2

--------------------


### addListener('apnsTokenReceived', ...)

```typescript
addListener(eventName: 'apnsTokenReceived', listenerFunc: ApnsTokenReceivedListener) => Promise<PluginListenerHandle>
```

Called when the APNs token is received.

Only available for iOS.

| Param              | Type                                                                            |
| ------------------ | ------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'apnsTokenReceived'</code>                                                |
| **`listenerFunc`** | <code><a href="#apnstokenreceivedlistener">ApnsTokenReceivedListener</a></code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 8.2.0

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove all listeners for this plugin.

**Since:** 0.2.2

--------------------


### Interfaces


#### PermissionStatus

| Prop          | Type                                                        | Since |
| ------------- | ----------------------------------------------------------- | ----- |
| **`receive`** | <code><a href="#permissionstate">PermissionState</a></code> | 0.2.2 |


#### IsAvailableResult

| Prop              | Type                 | Description                                                    | Since |
| ----------------- | -------------------- | -------------------------------------------------------------- | ----- |
| **`isAvailable`** | <code>boolean</code> | Whether or not push notifications are available on the device. | 9.0.0 |


#### IsSupportedResult

| Prop              | Type                 | Since |
| ----------------- | -------------------- | ----- |
| **`isSupported`** | <code>boolean</code> | 0.3.1 |


#### RegisterOptions

| Prop                            | Type                                   | Description                                                                                                                                                                                                | Since |
| ------------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`vapidKey`**                  | <code>string</code>                    | The public key of your Web Push certificate (VAPID key). Only available for Web.                                                                                                                           | 9.0.0 |
| **`serviceWorkerRegistration`** | <code>ServiceWorkerRegistration</code> | The service worker registration for receiving push messaging. If the registration is not provided explicitly, you need to have a `firebase-messaging-sw.js` at your root location. Only available for Web. | 9.0.0 |


#### GetTokenResult

| Prop        | Type                | Since |
| ----------- | ------------------- | ----- |
| **`token`** | <code>string</code> | 0.2.2 |


#### GetTokenOptions

| Prop                            | Type                                   | Description                                                                                                                                                                                                |
| ------------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`vapidKey`**                  | <code>string</code>                    | Your VAPID public key, which is required to retrieve the current registration token on the web. Only available for Web.                                                                                    |
| **`serviceWorkerRegistration`** | <code>ServiceWorkerRegistration</code> | The service worker registration for receiving push messaging. If the registration is not provided explicitly, you need to have a `firebase-messaging-sw.js` at your root location. Only available for Web. |


#### GetDeliveredNotificationsResult

| Prop                | Type                        | Since |
| ------------------- | --------------------------- | ----- |
| **`notifications`** | <code>Notification[]</code> | 0.2.2 |


#### Notification

| Prop              | Type                 | Description                                                                                                     | Since |
| ----------------- | -------------------- | --------------------------------------------------------------------------------------------------------------- | ----- |
| **`body`**        | <code>string</code>  | The notification payload.                                                                                       | 0.2.2 |
| **`clickAction`** | <code>string</code>  | The action to be performed on the user opening the notification. Only available for Android.                    | 0.2.2 |
| **`data`**        | <code>unknown</code> | Any additional data that was included in the push notification payload.                                         | 0.2.2 |
| **`id`**          | <code>string</code>  | The notification identifier.                                                                                    | 0.2.2 |
| **`image`**       | <code>string</code>  | The URL of an image that is downloaded on the device and displayed in the notification. Only available for Web. | 0.2.2 |
| **`link`**        | <code>string</code>  | Deep link from the notification. Only available for Android.                                                    | 0.2.2 |
| **`subtitle`**    | <code>string</code>  | The notification subtitle. Only available for iOS.                                                              | 0.2.2 |
| **`tag`**         | <code>string</code>  | The notification string identifier. Only available for Android.                                                 | 0.4.0 |
| **`title`**       | <code>string</code>  | The notification title.                                                                                         | 0.2.2 |


#### RemoveDeliveredNotificationsOptions

| Prop                | Type                        | Since |
| ------------------- | --------------------------- | ----- |
| **`notifications`** | <code>Notification[]</code> | 0.4.0 |


#### CompleteNotificationOptions

| Prop     | Type                | Description                                                                  | Since |
| -------- | ------------------- | ---------------------------------------------------------------------------- | ----- |
| **`id`** | <code>string</code> | The identifier of the notification from the `notificationReceived` listener. | 9.0.0 |


#### SubscribeToTopicOptions

| Prop        | Type                | Description                         | Since |
| ----------- | ------------------- | ----------------------------------- | ----- |
| **`topic`** | <code>string</code> | The name of the topic to subscribe. | 0.2.2 |


#### UnsubscribeFromTopicOptions

| Prop        | Type                | Description                                | Since |
| ----------- | ------------------- | ------------------------------------------ | ----- |
| **`topic`** | <code>string</code> | The name of the topic to unsubscribe from. | 0.2.2 |


#### Channel

| Prop              | Type                                              | Description                                                                                                                                                                                                                                                | Since |
| ----------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`description`** | <code>string</code>                               | The description of this channel (presented to the user).                                                                                                                                                                                                   | 1.4.0 |
| **`id`**          | <code>string</code>                               | The channel identifier.                                                                                                                                                                                                                                    | 1.4.0 |
| **`importance`**  | <code><a href="#importance">Importance</a></code> | The level of interruption for notifications posted to this channel.                                                                                                                                                                                        | 1.4.0 |
| **`lightColor`**  | <code>string</code>                               | The light color for notifications posted to this channel. Only supported if lights are enabled on this channel and the device supports it. Supported color formats are `#RRGGBB` and `#RRGGBBAA`.                                                          | 1.4.0 |
| **`lights`**      | <code>boolean</code>                              | Whether notifications posted to this channel should display notification lights, on devices that support it.                                                                                                                                               | 1.4.0 |
| **`name`**        | <code>string</code>                               | The name of this channel (presented to the user).                                                                                                                                                                                                          | 1.4.0 |
| **`sound`**       | <code>string</code>                               | The sound that should be played for notifications posted to this channel. Notification channels with an importance of at least `3` should have a sound. The file name of a sound file should be specified relative to the android app `res/raw` directory. | 1.4.0 |
| **`vibration`**   | <code>boolean</code>                              | Whether notifications posted to this channel should vibrate.                                                                                                                                                                                               | 1.4.0 |
| **`visibility`**  | <code><a href="#visibility">Visibility</a></code> | The visibility of notifications posted to this channel. This setting is for whether notifications posted to this channel appear on the lockscreen or not, and if so, whether they appear in a redacted form.                                               | 1.4.0 |


#### DeleteChannelOptions

| Prop     | Type                | Description             | Since |
| -------- | ------------------- | ----------------------- | ----- |
| **`id`** | <code>string</code> | The channel identifier. | 1.4.0 |


#### ListChannelsResult

| Prop           | Type                   |
| -------------- | ---------------------- |
| **`channels`** | <code>Channel[]</code> |


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### RegisteredEvent

| Prop                 | Type                | Description                                              | Since |
| -------------------- | ------------------- | -------------------------------------------------------- | ----- |
| **`installationId`** | <code>string</code> | The Firebase Installation ID (FID) of this app instance. | 9.0.0 |


#### UnregisteredEvent

| Prop                 | Type                | Description                                               | Since |
| -------------------- | ------------------- | --------------------------------------------------------- | ----- |
| **`installationId`** | <code>string</code> | The Firebase Installation ID (FID) that was unregistered. | 9.0.0 |


#### TokenReceivedEvent

| Prop        | Type                | Since |
| ----------- | ------------------- | ----- |
| **`token`** | <code>string</code> | 0.2.2 |


#### NotificationReceivedEvent

| Prop               | Type                                                  | Since |
| ------------------ | ----------------------------------------------------- | ----- |
| **`notification`** | <code><a href="#notification">Notification</a></code> | 0.2.2 |


#### NotificationActionPerformedEvent

| Prop               | Type                                                  | Description                                                      | Since |
| ------------------ | ----------------------------------------------------- | ---------------------------------------------------------------- | ----- |
| **`actionId`**     | <code>string</code>                                   | The action performed on the notification.                        | 0.2.2 |
| **`inputValue`**   | <code>string</code>                                   | Text entered on the notification action. Only available for iOS. | 0.2.2 |
| **`notification`** | <code><a href="#notification">Notification</a></code> | The notification in which the action was performed.              | 0.2.2 |


#### ApnsTokenReceivedEvent

| Prop        | Type                | Description                                               | Since |
| ----------- | ------------------- | --------------------------------------------------------- | ----- |
| **`token`** | <code>string</code> | The native APNs token as an uppercase hex-encoded string. | 8.2.0 |


### Type Aliases


#### PermissionState

<code>'prompt' | 'prompt-with-rationale' | 'granted' | 'denied'</code>


#### CreateChannelOptions

<code><a href="#channel">Channel</a></code>


#### RegisteredListener

Callback to receive the registered event.

<code>(event: <a href="#registeredevent">RegisteredEvent</a>): void</code>


#### UnregisteredListener

Callback to receive the unregistered event.

<code>(event: <a href="#unregisteredevent">UnregisteredEvent</a>): void</code>


#### TokenReceivedListener

Callback to receive the token received event.

<code>(event: <a href="#tokenreceivedevent">TokenReceivedEvent</a>): void</code>


#### NotificationReceivedListener

Callback to receive the notification received event.

<code>(event: <a href="#notificationreceivedevent">NotificationReceivedEvent</a>): void</code>


#### NotificationActionPerformedListener

Callback to receive the notification action performed event.

<code>(event: <a href="#notificationactionperformedevent">NotificationActionPerformedEvent</a>): void</code>


#### ApnsTokenReceivedListener

Callback to receive the APNs token received event.

<code>(event: <a href="#apnstokenreceivedevent">ApnsTokenReceivedEvent</a>): void</code>


### Enums


#### Importance

| Members       | Value          | Since |
| ------------- | -------------- | ----- |
| **`Min`**     | <code>1</code> | 1.4.0 |
| **`Low`**     | <code>2</code> | 1.4.0 |
| **`Default`** | <code>3</code> | 1.4.0 |
| **`High`**    | <code>4</code> | 1.4.0 |
| **`Max`**     | <code>5</code> | 1.4.0 |


#### Visibility

| Members       | Value           | Since |
| ------------- | --------------- | ----- |
| **`Secret`**  | <code>-1</code> | 1.4.0 |
| **`Private`** | <code>0</code>  | 1.4.0 |
| **`Public`**  | <code>1</code>  | 1.4.0 |

</docgen-api>

## FAQ

### What is the difference between the Capacitor Firebase Cloud Messaging plugin and the Capacitor Push Notifications plugin?

The [Capacitor Push Notifications](https://capacitorjs.com/docs/apis/push-notifications) plugin supports Android (FCM) and iOS (APNs). The Capacitor Firebase Cloud Messaging plugin, on the other hand, uses the Firebase SDK for [Android](https://firebase.google.com/docs/cloud-messaging/android/client), [iOS](https://firebase.google.com/docs/cloud-messaging/ios/client) and [Web](https://firebase.google.com/docs/cloud-messaging/js/client) and provides additional features such as topic subscriptions and the ability to receive notifications in the foreground.

### Why is the `notificationReceived` listener not called when the app is in the background?

This is the expected behavior of the underlying platforms. On Android, the listener is called for every push notification only while the app is in the foreground. If the app is in the background, it is only called for data push notifications. On iOS, the listener is only called in the background for silent push notifications, which are messages with the `content-available` key. They need the background mode from the [Installation](#silent-push-notifications) section.

### Why is my push notification icon on Android displayed as a white square?

Android expects the push notification icon to consist of white pixels on a transparent background. If no dedicated icon is specified, Android falls back to the application icon, which usually does not meet this requirement and is therefore displayed as a white square or circle. Provide a separate push notification icon as described in the [Installation](#installation) section.

### Do I need to request permissions before receiving push notifications?

Yes, use the `checkPermissions()` and `requestPermissions()` methods to check and request the permission to receive push notifications, as shown in the [usage example](#check-and-request-permissions) above. On Android, these methods only need to be called on Android 13+.

## Related Plugins

- [Firebase Authentication](https://capawesome.io/docs/sdks/capacitor/firebase/authentication/): Sign in users with Firebase Authentication.
- [Firebase Analytics](https://capawesome.io/docs/sdks/capacitor/firebase/analytics/): Log events and user properties with Firebase Analytics.
- [Badge](https://capawesome.io/docs/sdks/capacitor/badge/): Access and update the badge number of the app icon.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/messaging/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-firebase/blob/main/packages/messaging/LICENSE).

[^1]: This project is not affiliated with, endorsed by, sponsored by, or approved by Google LLC or any of their affiliates or subsidiaries.
