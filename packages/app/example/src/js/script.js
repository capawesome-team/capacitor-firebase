import { FirebaseApp } from '@capacitor-firebase/app';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};

const getAppName = () => document.querySelector('#appName').value;

// Every platform has its own app ID, as in the fake config files of the native projects.
const getApplicationId = () =>
  `1:123456789012:${Capacitor.getPlatform()}:0123456789abcdef`;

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

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  getApps: () => FirebaseApp.getApps(),
  getName: () => FirebaseApp.getName(),
  getOptions: () => FirebaseApp.getOptions(),
  initializeApp: () =>
    FirebaseApp.initializeApp({
      name: getAppName(),
      options: {
        apiKey: firebaseConfig.apiKey,
        applicationId: getApplicationId(),
        gcmSenderId: firebaseConfig.messagingSenderId,
        projectId: firebaseConfig.projectId,
      },
    }),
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
