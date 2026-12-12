import { FirebaseFunctions } from '@capacitor-firebase/functions';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake. Firebase only talks to the local Firebase emulators.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
// An Android emulator device reaches the host computer at 10.0.2.2.
const emulatorHost =
  Capacitor.getPlatform() === 'android' ? '10.0.2.2' : 'localhost';
const emulatorPort = 5001;
const functionName = 'echo';
const region = 'us-central1';
const sampleData = {
  string: 'Hello World!',
  number: 123,
  boolean: true,
  array: [1, 2, 3],
  object: { key: 'value' },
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

const useEmulator = () =>
  FirebaseFunctions.useEmulator({ host: emulatorHost, port: emulatorPort });

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  callByName: () =>
    FirebaseFunctions.callByName({
      name: functionName,
      region,
      data: sampleData,
    }),
  callByUrl: () =>
    FirebaseFunctions.callByUrl({
      url: `http://${emulatorHost}:${emulatorPort}/${firebaseConfig.projectId}/${region}/${functionName}`,
      data: sampleData,
    }),
  useEmulator,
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
  showOutput(useEmulator);
});
