import { FirebaseRemoteConfig } from '@capacitor-firebase/remote-config';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const sampleDefaults = {
  welcome_message: 'Hello World!',
  show_banner: true,
  item_count: 3,
};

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

const showConfigUpdate = (event, error) => {
  const text = error
    ? `Config update error: ${error.message ?? error}`
    : `Config update: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#configUpdate').textContent = text;
};

let callbackId;

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  activate: () => FirebaseRemoteConfig.activate(),
  fetchAndActivate: () => FirebaseRemoteConfig.fetchAndActivate(),
  fetchConfig: () =>
    FirebaseRemoteConfig.fetchConfig({ minimumFetchIntervalInSeconds: 0 }),
  getBoolean: () => FirebaseRemoteConfig.getBoolean({ key: 'show_banner' }),
  getNumber: () => FirebaseRemoteConfig.getNumber({ key: 'item_count' }),
  getString: () => FirebaseRemoteConfig.getString({ key: 'welcome_message' }),
  getAll: () => FirebaseRemoteConfig.getAll(),
  getInfo: () => FirebaseRemoteConfig.getInfo(),
  setCustomSignals: () =>
    FirebaseRemoteConfig.setCustomSignals({
      customSignals: { app_language: 'en' },
    }),
  setDefaults: () =>
    FirebaseRemoteConfig.setDefaults({ defaults: sampleDefaults }),
  setSettings: () =>
    FirebaseRemoteConfig.setSettings({
      fetchTimeoutInSeconds: 10,
      minimumFetchIntervalInSeconds: 0,
    }),
  addConfigUpdateListener: async () => {
    callbackId =
      await FirebaseRemoteConfig.addConfigUpdateListener(showConfigUpdate);
    return { callbackId };
  },
  removeConfigUpdateListener: () =>
    FirebaseRemoteConfig.removeConfigUpdateListener({ id: callbackId }),
  removeAllListeners: () => FirebaseRemoteConfig.removeAllListeners(),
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
