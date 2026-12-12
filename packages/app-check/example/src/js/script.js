import { FirebaseAppCheck } from '@capacitor-firebase/app-check';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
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

const showTokenChangedEvent = event => {
  const text = `Token changed: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#tokenChangedEvent').textContent = text;
};

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  getToken: () => FirebaseAppCheck.getToken({ forceRefresh: false }),
  // The debug provider needs no attestation by Play Integrity or App Attest.
  initialize: () =>
    FirebaseAppCheck.initialize({
      debugToken: true,
      isTokenAutoRefreshEnabled: false,
    }),
  setTokenAutoRefreshEnabled: () =>
    FirebaseAppCheck.setTokenAutoRefreshEnabled({ enabled: true }),
  addListener: async () => {
    await FirebaseAppCheck.addListener('tokenChanged', showTokenChangedEvent);
  },
  removeAllListeners: () => FirebaseAppCheck.removeAllListeners(),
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
