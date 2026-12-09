import type { PermissionState } from '@capacitor/core';
import { WebPlugin } from '@capacitor/core';
import type { MessagePayload, Messaging } from 'firebase/messaging';
import {
  deleteToken,
  getMessaging,
  getToken,
  isSupported as isSupportedInWeb,
  onMessage,
  onRegistered,
  onUnregistered,
  register,
  unregister,
} from 'firebase/messaging';

import type {
  Channel,
  DeleteChannelOptions,
  FirebaseMessagingPlugin,
  GetDeliveredNotificationsResult,
  GetTokenOptions,
  GetTokenResult,
  IsAvailableResult,
  IsSupportedResult,
  ListChannelsResult,
  NotificationReceivedEvent,
  PermissionStatus,
  RegisteredEvent,
  RegisterOptions,
  RemoveDeliveredNotificationsOptions,
  SubscribeToTopicOptions,
  UnregisteredEvent,
  UnsubscribeFromTopicOptions,
} from './definitions';
import { Notification } from './definitions';

export class FirebaseMessagingWeb
  extends WebPlugin
  implements FirebaseMessagingPlugin
{
  public static readonly notificationReceivedEvent = 'notificationReceived';
  public static readonly registeredEvent = 'registered';
  public static readonly unregisteredEvent = 'unregistered';

  constructor() {
    super();
    isSupportedInWeb().then(supported => {
      if (!supported) {
        return;
      }
      const messaging = getMessaging();
      onMessage(messaging, payload => this.handleNotificationReceived(payload));
    });
  }

  public async checkPermissions(): Promise<PermissionStatus> {
    await this.throwUnavailableErrorIfUnsupported();
    const receive = this.convertNotificationPermissionToPermissionState(
      Notification.permission,
    );
    return {
      receive,
    };
  }

  public async requestPermissions(): Promise<PermissionStatus> {
    await this.throwUnavailableErrorIfUnsupported();
    const notificationPermission = await Notification.requestPermission();
    const receive = this.convertNotificationPermissionToPermissionState(
      notificationPermission,
    );
    return {
      receive,
    };
  }

  public async isAvailable(): Promise<IsAvailableResult> {
    const isAvailable = await isSupportedInWeb();
    return {
      isAvailable,
    };
  }

  public async isSupported(): Promise<IsSupportedResult> {
    const isSupported = await isSupportedInWeb();
    return {
      isSupported,
    };
  }

  public async register(options?: RegisterOptions): Promise<void> {
    await this.throwUnavailableErrorIfUnsupported();
    const messaging = getMessaging();
    // The SDK rejects `register()` if no `onRegistered` handler is set.
    this.subscribeToRegistrationEvents(messaging);
    await register(messaging, {
      vapidKey: options?.vapidKey,
      serviceWorkerRegistration: options?.serviceWorkerRegistration,
    });
  }

  public async unregister(): Promise<void> {
    await this.throwUnavailableErrorIfUnsupported();
    const messaging = getMessaging();
    this.subscribeToRegistrationEvents(messaging);
    await unregister(messaging);
  }

  public async getToken(options: GetTokenOptions): Promise<GetTokenResult> {
    await this.throwUnavailableErrorIfUnsupported();
    const messaging = getMessaging();
    const token = await getToken(messaging, {
      vapidKey: options.vapidKey,
      serviceWorkerRegistration: options.serviceWorkerRegistration,
    });
    return {
      token,
    };
  }

  public async deleteToken(): Promise<void> {
    await this.throwUnavailableErrorIfUnsupported();
    const messaging = getMessaging();
    await deleteToken(messaging);
  }

  public async getDeliveredNotifications(): Promise<GetDeliveredNotificationsResult> {
    this.throwUnimplementedError();
  }

  public async removeDeliveredNotifications(
    _options: RemoveDeliveredNotificationsOptions,
  ): Promise<void> {
    this.throwUnimplementedError();
  }

  public async removeAllDeliveredNotifications(): Promise<void> {
    this.throwUnimplementedError();
  }

  public async subscribeToTopic(
    _options: SubscribeToTopicOptions,
  ): Promise<void> {
    this.throwUnimplementedError();
  }

  public async unsubscribeFromTopic(
    _options: UnsubscribeFromTopicOptions,
  ): Promise<void> {
    this.throwUnimplementedError();
  }

  public async createChannel(_options: Channel): Promise<void> {
    this.throwUnimplementedError();
  }

  public async deleteChannel(_options: DeleteChannelOptions): Promise<void> {
    this.throwUnimplementedError();
  }

  public async listChannels(): Promise<ListChannelsResult> {
    this.throwUnimplementedError();
  }

  private handleNotificationReceived(messagePayload: MessagePayload): void {
    const notification = this.createNotificationResult(messagePayload);
    const event: NotificationReceivedEvent = {
      notification,
    };
    this.notifyListeners(FirebaseMessagingWeb.notificationReceivedEvent, event);
  }

  private handleRegistered(installationId: string): void {
    const event: RegisteredEvent = {
      installationId,
    };
    this.notifyListeners(FirebaseMessagingWeb.registeredEvent, event, true);
  }

  private handleUnregistered(installationId: string): void {
    const event: UnregisteredEvent = {
      installationId,
    };
    this.notifyListeners(FirebaseMessagingWeb.unregisteredEvent, event, true);
  }

  private createNotificationResult(
    messagePayload: MessagePayload,
  ): Notification {
    const notification: Notification = {
      body: messagePayload.notification?.body,
      data: messagePayload.data,
      id: messagePayload.messageId,
      image: messagePayload.notification?.image,
      title: messagePayload.notification?.title,
    };
    return notification;
  }

  private convertNotificationPermissionToPermissionState(
    permission: NotificationPermission,
  ): PermissionState {
    switch (permission) {
      case 'granted':
      case 'denied':
        return permission;
      case 'default':
      default:
        return 'prompt';
    }
  }

  private subscribeToRegistrationEvents(messaging: Messaging): void {
    onRegistered(messaging, installationId =>
      this.handleRegistered(installationId),
    );
    onUnregistered(messaging, installationId =>
      this.handleUnregistered(installationId),
    );
  }

  private async throwUnavailableErrorIfUnsupported(): Promise<void> {
    const isSupported = await isSupportedInWeb();
    if (!isSupported) {
      throw this.unavailable('This method is not available on this device.');
    }
  }

  private throwUnimplementedError(): never {
    throw this.unimplemented('Not implemented on web.');
  }
}
