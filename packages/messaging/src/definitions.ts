/// <reference types="@capacitor/cli" />

import type { PermissionState, PluginListenerHandle } from '@capacitor/core';

export type PresentationOption = 'badge' | 'sound' | 'alert' | 'criticalAlert';

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    /**
     * On iOS you can configure the way the push notifications are displayed when the app is in foreground.
     */
    FirebaseMessaging?: {
      /**
       * This is an array of strings you can combine. Possible values in the array are:
       *   - `badge`: badge count on the app icon is updated (default value)
       *   - `sound`: the device will ring/vibrate when the push notification is received
       *   - `alert`: the push notification is displayed as a banner and in the notification list
       *   - `criticalAlert`: the push notification is displayed in a native dialog and bypasses the mute switch
       *
       * An empty array can be provided if none of the options are desired.
       *
       * Only available for iOS.
       *
       * @example ["alert", "badge", "sound"]
       * @default ["alert", "badge", "sound"]
       * @since 0.2.2
       */
      presentationOptions: PresentationOption[];
    };
  }
}

export interface FirebaseMessagingPlugin {
  /**
   * Check permission to receive push notifications.
   *
   * On **Android**, this method only needs to be called on Android 13+.
   *
   * @since 0.2.2
   */
  checkPermissions(): Promise<PermissionStatus>;
  /**
   * Request permission to receive push notifications.
   *
   * On **Android**, this method only needs to be called on Android 13+.
   *
   * @since 0.2.2
   */
  requestPermissions(): Promise<PermissionStatus>;
  /**
   * Check whether push notifications are available on the device.
   *
   * On **Android**, this resolves to `false` if Google Play services is
   * missing, outdated, disabled or being updated on the device.
   *
   * On **iOS**, this always resolves to `true`.
   *
   * On **Web**, this resolves to `false` if the browser does not have all
   * the APIs or blocks the storage that Firebase Cloud Messaging needs.
   *
   * @since 9.0.0
   */
  isAvailable(): Promise<IsAvailableResult>;
  /**
   * Checks if all required APIs exist.
   *
   * Always returns `true` on Android and iOS.
   *
   * @since 0.3.1
   * @deprecated Use `isAvailable()` instead.
   */
  isSupported(): Promise<IsSupportedResult>;
  /**
   * Register the app instance with FCM using its Firebase Installation ID (FID).
   *
   * The FID is not returned by this method. It is delivered via the
   * `registered` event instead. Once you receive an FID, upload it to
   * your application server and remove any legacy FCM token previously
   * associated with this app instance.
   *
   * The `registered` event is emitted after every successful call, also if
   * the FID has not changed.
   *
   * This method does not change FCM auto-init. On Web, and on Android and iOS
   * while auto-init is off, the app instance only registers when you call
   * this method, so call it at every app start.
   *
   * On Android and iOS, Firebase Installation IDs must be enabled first.
   * Otherwise, this method rejects.
   *
   * On Web, this method requests the notification permission if it has not
   * been granted or denied yet, and rejects if the permission is denied.
   *
   * @since 9.0.0
   */
  register(options?: RegisterOptions): Promise<void>;
  /**
   * Unregister the app instance from FCM by deleting its FID-based registration.
   * Can be called, for example, when a user signs out.
   *
   * On success, the `unregistered` event is emitted with the unregistered FID.
   *
   * If FCM auto-init is on, the SDK may register the app instance again,
   * for example at the next app start.
   *
   * On Android and iOS, Firebase Installation IDs must be enabled first.
   * Otherwise, this method rejects.
   *
   * @since 9.0.0
   */
  unregister(): Promise<void>;
  /**
   * Register the app to receive push notifications.
   * Returns a FCM token that can be used to send push messages to that Messaging instance.
   *
   * This method also re-enables FCM auto-init.
   *
   * On Android and iOS, this method rejects once Firebase Installation IDs are enabled.
   *
   * @since 0.2.2
   * @deprecated FCM registration tokens are superseded by Firebase Installation IDs (FIDs). Use `register()` and the `registered` event instead.
   */
  getToken(options?: GetTokenOptions): Promise<GetTokenResult>;
  /**
   * Delete the FCM token and unregister the app to stop receiving push notifications.
   * Can be called, for example, when a user signs out.
   *
   * On Android and iOS, this method rejects once Firebase Installation IDs are enabled.
   *
   * @since 0.2.2
   * @deprecated Use `unregister()` instead.
   */
  deleteToken(): Promise<void>;
  /**
   * Get a list of notifications that are visible on the notifications screen.
   *
   * Note: This will return all delivered notifications, including local notifications, and not just FCM notifications.
   *
   * On Android, the data field of the FCM notification will NOT be included.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  getDeliveredNotifications(): Promise<GetDeliveredNotificationsResult>;
  /**
   * Remove specific notifications from the notifications screen.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  removeDeliveredNotifications(
    options: RemoveDeliveredNotificationsOptions,
  ): Promise<void>;
  /**
   * Remove all notifications from the notifications screen.
   *
   * Note: This will remove all delivered notifications, including local notifications, and not just FCM notifications.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  removeAllDeliveredNotifications(): Promise<void>;
  /**
   * Tell iOS that the app has finished handling a silent push notification
   * that it received through the `notificationReceived` listener.
   * iOS can then suspend the app again.
   *
   * If the app does not call this method, the plugin tells iOS itself,
   * 25 seconds after the notification was received.
   * The call resolves without effect if no notification with this `id`
   * waits to be completed.
   *
   * Only available for iOS.
   *
   * @since 9.0.0
   */
  completeNotification(options: CompleteNotificationOptions): Promise<void>;
  /**
   * Subscribes to a topic.
   * The call resolves once the server has confirmed the subscription.
   *
   * On Android, the call waits while the device has no network connection.
   * On an Android device without Google Play services, it never returns. Call
   * `isAvailable()` first.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  subscribeToTopic(options: SubscribeToTopicOptions): Promise<void>;
  /**
   * Unsubscribes from a topic.
   * The call resolves once the server has confirmed it.
   *
   * On Android, the call waits while the device has no network connection.
   * On an Android device without Google Play services, it never returns. Call
   * `isAvailable()` first.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  unsubscribeFromTopic(options: UnsubscribeFromTopicOptions): Promise<void>;
  /**
   * Create a notification channel.
   *
   * Only available for Android (SDK 26+).
   *
   * @since 1.4.0
   */
  createChannel(options: CreateChannelOptions): Promise<void>;
  /**
   * Delete a notification channel.
   *
   * Only available for Android (SDK 26+).
   *
   * @since 1.4.0
   */
  deleteChannel(options: DeleteChannelOptions): Promise<void>;
  /**
   * List the available notification channels.
   *
   * Only available for Android (SDK 26+).
   *
   * @since 1.4.0
   */
  listChannels(): Promise<ListChannelsResult>;
  /**
   * Called when the app instance is registered with FCM via its Firebase Installation ID (FID).
   *
   * Use the FID to target this app instance from your application server.
   *
   * On Android and iOS, this event is only emitted when Firebase Installation IDs are enabled.
   *
   * @since 9.0.0
   */
  addListener(
    eventName: 'registered',
    listenerFunc: RegisteredListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when the app instance is unregistered from FCM (the FID is no longer active).
   *
   * Use this to remove the FID from your application server.
   *
   * On Android and iOS, this event is only emitted when Firebase Installation IDs are enabled.
   *
   * @since 9.0.0
   */
  addListener(
    eventName: 'unregistered',
    listenerFunc: UnregisteredListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when a new FCM token is received.
   *
   * Only available for Android and iOS.
   *
   * This event is no longer emitted once Firebase Installation IDs are enabled.
   *
   * @since 0.2.2
   * @deprecated Use the `registered` event instead.
   */
  addListener(
    eventName: 'tokenReceived',
    listenerFunc: TokenReceivedListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when a new push notification is received.
   *
   * On **Android**, this listener is called for every push notification if the app is in the _foreground_.
   * If the app is in the _background_, then this listener is only called on data push notifications.
   * See https://firebase.google.com/docs/cloud-messaging/android/receive#handling_messages for more information.
   *
   * On **iOS**, this listener is called for every push notification if the app is in the _foreground_.
   * If the app is in the _background_, then this listener is only called for silent push notifications (messages with the `content-available` key).
   * Call `completeNotification(...)` when the app has finished handling a silent push notification.
   * See https://developer.apple.com/library/archive/documentation/NetworkingInternet/Conceptual/RemoteNotificationsPG/PayloadKeyReference.html for more information.
   *
   * @since 0.2.2
   */
  addListener(
    eventName: 'notificationReceived',
    listenerFunc: NotificationReceivedListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when a new push notification action is performed.
   *
   * Only available for Android and iOS.
   *
   * @since 0.2.2
   */
  addListener(
    eventName: 'notificationActionPerformed',
    listenerFunc: NotificationActionPerformedListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when the APNs token is received.
   *
   * Only available for iOS.
   *
   * @since 8.2.0
   */
  addListener(
    eventName: 'apnsTokenReceived',
    listenerFunc: ApnsTokenReceivedListener,
  ): Promise<PluginListenerHandle>;
  /**
   * Remove all listeners for this plugin.
   *
   * @since 0.2.2
   */
  removeAllListeners(): Promise<void>;
}

/**
 * @since 0.2.2
 */
export interface PermissionStatus {
  /**
   * @since 0.2.2
   */
  receive: PermissionState;
}

/**
 * @since 9.0.0
 */
export interface RegisterOptions {
  /**
   * The public key of your Web Push certificate (VAPID key).
   *
   * Only available for Web.
   *
   * @since 9.0.0
   */
  vapidKey?: string;
  /**
   * The service worker registration for receiving push messaging.
   * If the registration is not provided explicitly, you need to have a `firebase-messaging-sw.js` at your root location.
   *
   * Only available for Web.
   *
   * @since 9.0.0
   */
  serviceWorkerRegistration?: ServiceWorkerRegistration;
}

/**
 * @since 0.2.2
 * @deprecated Use `RegisterOptions` with `register()` instead.
 */
export interface GetTokenOptions {
  /**
   * Your VAPID public key, which is required to retrieve the current registration token on the web.
   *
   * Only available for Web.
   */
  vapidKey?: string;
  /**
   * The service worker registration for receiving push messaging.
   * If the registration is not provided explicitly, you need to have a `firebase-messaging-sw.js` at your root location.
   *
   * Only available for Web.
   */
  serviceWorkerRegistration?: ServiceWorkerRegistration;
}

/**
 * @since 9.0.0
 */
export interface IsAvailableResult {
  /**
   * Whether or not push notifications are available on the device.
   *
   * @since 9.0.0
   */
  isAvailable: boolean;
}

/**
 * @since 0.3.1
 */
export interface IsSupportedResult {
  /**
   * @since 0.3.1
   */
  isSupported: boolean;
}

/**
 * @since 0.2.2
 */
export interface GetTokenResult {
  /**
   * @since 0.2.2
   */
  token: string;
}

/**
 * @since 0.2.2
 */
export interface GetDeliveredNotificationsResult {
  /**
   * @since 0.2.2
   */
  notifications: Notification[];
}

/**
 * @since 0.2.2
 */
export interface RemoveDeliveredNotificationsOptions {
  /**
   * @since 0.4.0
   */
  notifications: Notification[];
}

/**
 * @since 9.0.0
 */
export interface CompleteNotificationOptions {
  /**
   * The identifier of the notification
   * from the `notificationReceived` listener.
   *
   * @since 9.0.0
   */
  id: string;
}

/**
 * @since 0.2.2
 */
export interface SubscribeToTopicOptions {
  /**
   * The name of the topic to subscribe.
   *
   * @since 0.2.2
   */
  topic: string;
}

/**
 * @since 0.2.2
 */
export interface UnsubscribeFromTopicOptions {
  /**
   * The name of the topic to unsubscribe from.
   *
   * @since 0.2.2
   */
  topic: string;
}

/**
 * @since 1.4.0
 */
export type CreateChannelOptions = Channel;

/**
 * @since 1.4.0
 */
export interface DeleteChannelOptions {
  /**
   * The channel identifier.
   *
   * @since 1.4.0
   */
  id: string;
}

/**
 * @since 1.4.0
 */
export interface ListChannelsResult {
  channels: Channel[];
}

/**
 * @since 1.4.0
 */
export interface Channel {
  /**
   * The description of this channel (presented to the user).
   *
   * @since 1.4.0
   */
  description?: string;
  /**
   * The channel identifier.
   *
   * @since 1.4.0
   */
  id: string;
  /**
   * The level of interruption for notifications posted to this channel.
   *
   * @since 1.4.0
   */
  importance?: Importance;
  /**
   * The light color for notifications posted to this channel.
   *
   * Only supported if lights are enabled on this channel and the device
   * supports it.
   *
   * Supported color formats are `#RRGGBB` and `#RRGGBBAA`.
   *
   * @since 1.4.0
   */
  lightColor?: string;
  /**
   * Whether notifications posted to this channel should display notification
   * lights, on devices that support it.
   *
   * @since 1.4.0
   */
  lights?: boolean;
  /**
   * The name of this channel (presented to the user).
   *
   * @since 1.4.0
   */
  name: string;
  /**
   * The sound that should be played for notifications posted to this channel.
   *
   * Notification channels with an importance of at least `3` should have a
   * sound.
   *
   * The file name of a sound file should be specified relative to the android
   * app `res/raw` directory.
   *
   * @since 1.4.0
   * @example "jingle.wav"
   */
  sound?: string;
  /**
   * Whether notifications posted to this channel should vibrate.
   *
   * @since 1.4.0
   */
  vibration?: boolean;
  /**
   * The visibility of notifications posted to this channel.
   *
   * This setting is for whether notifications posted to this channel appear on
   * the lockscreen or not, and if so, whether they appear in a redacted form.
   *
   * @since 1.4.0
   */
  visibility?: Visibility;
}

/**
 * The importance level.
 *
 * For more details, see the [Android Developer Docs](https://developer.android.com/reference/android/app/NotificationManager#IMPORTANCE_DEFAULT)
 *
 * @since 1.4.0
 */
export enum Importance {
  /**
   * @since 1.4.0
   */
  Min = 1,
  /**
   * @since 1.4.0
   */
  Low = 2,
  /**
   * @since 1.4.0
   */
  Default = 3,
  /**
   * @since 1.4.0
   */
  High = 4,
  /**
   * @since 1.4.0
   */
  Max = 5,
}

/**
 * The notification visibility.
 *
 * For more details, see the [Android Developer Docs](https://developer.android.com/reference/androidx/core/app/NotificationCompat#VISIBILITY_PRIVATE())
 *
 * @since 1.4.0
 */
export enum Visibility {
  /**
   * @since 1.4.0
   */
  Secret = -1,
  /**
   * @since 1.4.0
   */
  Private = 0,
  /**
   * @since 1.4.0
   */
  Public = 1,
}

/**
 * Callback to receive the token received event.
 *
 * @since 0.2.2
 */
export type TokenReceivedListener = (event: TokenReceivedEvent) => void;

/**
 * Callback to receive the notification received event.
 *
 * @since 0.2.2
 */
export type NotificationReceivedListener = (
  event: NotificationReceivedEvent,
) => void;

/**
 * Callback to receive the notification action performed event.
 *
 * @since 0.2.2
 */
export type NotificationActionPerformedListener = (
  event: NotificationActionPerformedEvent,
) => void;

/**
 * Callback to receive the registered event.
 *
 * @since 9.0.0
 */
export type RegisteredListener = (event: RegisteredEvent) => void;

/**
 * Callback to receive the unregistered event.
 *
 * @since 9.0.0
 */
export type UnregisteredListener = (event: UnregisteredEvent) => void;

/**
 * Callback to receive the APNs token received event.
 *
 * @since 8.2.0
 */
export type ApnsTokenReceivedListener = (event: ApnsTokenReceivedEvent) => void;

/**
 * @since 0.2.2
 */
export interface TokenReceivedEvent {
  /**
   * @since 0.2.2
   */
  token: string;
}

/**
 * @since 8.2.0
 */
export interface ApnsTokenReceivedEvent {
  /**
   * The native APNs token as an uppercase hex-encoded string.
   *
   * @since 8.2.0
   */
  token: string;
}

/**
 * @since 0.2.2
 */
export interface NotificationReceivedEvent {
  /**
   * @since 0.2.2
   */
  notification: Notification;
}

/**
 * @since 9.0.0
 */
export interface RegisteredEvent {
  /**
   * The Firebase Installation ID (FID) of this app instance.
   *
   * @since 9.0.0
   */
  installationId: string;
}

/**
 * @since 9.0.0
 */
export interface UnregisteredEvent {
  /**
   * The Firebase Installation ID (FID) that was unregistered.
   *
   * @since 9.0.0
   */
  installationId: string;
}

/**
 * @since 0.2.2
 */
export interface NotificationActionPerformedEvent {
  /**
   * The action performed on the notification.
   *
   * @since 0.2.2
   */
  actionId: string;
  /**
   * Text entered on the notification action.
   *
   * Only available for iOS.
   *
   * @since 0.2.2
   */
  inputValue?: string;
  /**
   * The notification in which the action was performed.
   *
   * @since 0.2.2
   */
  notification: Notification;
}

/**
 * @since 0.2.2
 */
export interface Notification {
  /**
   * The notification payload.
   *
   * @since 0.2.2
   */
  body?: string;
  /**
   * The action to be performed on the user opening the notification.
   *
   * Only available for Android.
   *
   * @since 0.2.2
   */
  clickAction?: string;
  /**
   * Any additional data that was included in the push notification payload.
   *
   * @since 0.2.2
   */
  data?: unknown;
  /**
   * The notification identifier.
   *
   * @since 0.2.2
   */
  id?: string;
  /**
   * The URL of an image that is downloaded on the device and displayed in the notification.
   *
   * Only available for Web.
   *
   * @since 0.2.2
   */
  image?: string;
  /**
   * Deep link from the notification.
   *
   * Only available for Android.
   *
   * @since 0.2.2
   */
  link?: string;
  /**
   * The notification subtitle.
   *
   * Only available for iOS.
   *
   * @since 0.2.2
   */
  subtitle?: string;
  /**
   * The notification string identifier.
   *
   * Only available for Android.
   *
   * @since 0.4.0
   */
  tag?: string;
  /**
   * The notification title.
   *
   * @since 0.2.2
   */
  title?: string;
}
