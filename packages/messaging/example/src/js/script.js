import { FirebaseMessaging, Importance } from '@capacitor-firebase/messaging';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const eventNames = [
  'registered',
  'unregistered',
  'tokenReceived',
  'notificationReceived',
  'notificationActionPerformed',
  'apnsTokenReceived',
];
const channelId = 'example';

const getTopic = () => document.querySelector('#topic').value;

const getNotificationId = () => document.querySelector('#notificationId').value;

const showOutput = async createOutput => {
  let text;
  try {
    const result = await createOutput();
    text = JSON.stringify(result ?? 'Done', null, 2);
  } catch (error) {
    text = `${error.code ?? 'Error'}: ${error.message}`;
  }
  console.log(text);
  document.querySelector('#output').textContent = text;
};

const showEvent = (eventName, event) => {
  const text = `${eventName}: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#event').textContent = text;
};

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  checkPermissions: () => FirebaseMessaging.checkPermissions(),
  requestPermissions: () => FirebaseMessaging.requestPermissions(),
  isAvailable: () => FirebaseMessaging.isAvailable(),
  isSupported: () => FirebaseMessaging.isSupported(),
  register: () => FirebaseMessaging.register(),
  unregister: () => FirebaseMessaging.unregister(),
  getToken: () => FirebaseMessaging.getToken(),
  deleteToken: () => FirebaseMessaging.deleteToken(),
  getDeliveredNotifications: () =>
    FirebaseMessaging.getDeliveredNotifications(),
  removeDeliveredNotifications: async () => {
    const { notifications } =
      await FirebaseMessaging.getDeliveredNotifications();
    return FirebaseMessaging.removeDeliveredNotifications({ notifications });
  },
  removeAllDeliveredNotifications: () =>
    FirebaseMessaging.removeAllDeliveredNotifications(),
  completeNotification: () =>
    FirebaseMessaging.completeNotification({ id: getNotificationId() }),
  subscribeToTopic: () =>
    FirebaseMessaging.subscribeToTopic({ topic: getTopic() }),
  unsubscribeFromTopic: () =>
    FirebaseMessaging.unsubscribeFromTopic({ topic: getTopic() }),
  createChannel: () =>
    FirebaseMessaging.createChannel({
      id: channelId,
      name: 'Example',
      importance: Importance.Default,
    }),
  deleteChannel: () => FirebaseMessaging.deleteChannel({ id: channelId }),
  listChannels: () => FirebaseMessaging.listChannels(),
  addListener: async () => {
    for (const eventName of eventNames) {
      await FirebaseMessaging.addListener(eventName, event =>
        showEvent(eventName, event),
      );
    }
  },
  removeAllListeners: () => FirebaseMessaging.removeAllListeners(),
};

const bindActions = () => {
  for (const [buttonId, action] of Object.entries(actions)) {
    document
      .querySelector(`#${buttonId}`)
      .addEventListener('click', () => showOutput(action));
  }
};

document.addEventListener('DOMContentLoaded', () => {
  if (!Capacitor.isNativePlatform()) {
    initializeApp(firebaseConfig);
  }
  bindActions();
});
