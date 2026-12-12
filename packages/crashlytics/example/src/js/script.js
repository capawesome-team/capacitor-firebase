import { FirebaseCrashlytics } from '@capacitor-firebase/crashlytics';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};

const getMessage = () => document.querySelector('#message').value;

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
  crash: () => FirebaseCrashlytics.crash({ message: getMessage() }),
  setCustomKey: () =>
    FirebaseCrashlytics.setCustomKey({
      key: 'example_key',
      value: 'example value',
      type: 'string',
    }),
  setUserId: () => FirebaseCrashlytics.setUserId({ userId: 'example-user' }),
  log: () => FirebaseCrashlytics.log({ message: getMessage() }),
  setEnabled: () => FirebaseCrashlytics.setEnabled({ enabled: true }),
  isEnabled: () => FirebaseCrashlytics.isEnabled(),
  didCrashOnPreviousExecution: () =>
    FirebaseCrashlytics.didCrashOnPreviousExecution(),
  sendUnsentReports: () => FirebaseCrashlytics.sendUnsentReports(),
  deleteUnsentReports: () => FirebaseCrashlytics.deleteUnsentReports(),
  recordException: () =>
    FirebaseCrashlytics.recordException({ message: getMessage() }),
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
