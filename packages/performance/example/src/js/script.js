import { FirebasePerformance } from '@capacitor-firebase/performance';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const metricName = 'example_metric';
const attribute = 'example_attribute';

const getTraceName = () => document.querySelector('#traceName').value;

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
  startTrace: () =>
    FirebasePerformance.startTrace({ traceName: getTraceName() }),
  stopTrace: () => FirebasePerformance.stopTrace({ traceName: getTraceName() }),
  incrementMetric: () =>
    FirebasePerformance.incrementMetric({
      traceName: getTraceName(),
      metricName,
      incrementBy: 1,
    }),
  setEnabled: () => FirebasePerformance.setEnabled({ enabled: true }),
  isEnabled: () => FirebasePerformance.isEnabled(),
  putAttribute: () =>
    FirebasePerformance.putAttribute({
      traceName: getTraceName(),
      attribute,
      value: 'example value',
    }),
  getAttribute: () =>
    FirebasePerformance.getAttribute({ traceName: getTraceName(), attribute }),
  getAttributes: () =>
    FirebasePerformance.getAttributes({ traceName: getTraceName() }),
  removeAttribute: () =>
    FirebasePerformance.removeAttribute({
      traceName: getTraceName(),
      attribute,
    }),
  putMetric: () =>
    FirebasePerformance.putMetric({
      traceName: getTraceName(),
      metricName,
      num: 10,
    }),
  getMetric: () =>
    FirebasePerformance.getMetric({ traceName: getTraceName(), metricName }),
  record: () =>
    FirebasePerformance.record({
      traceName: getTraceName(),
      startTime: Date.now() - 1000,
      duration: 1000,
      options: {
        metrics: { [metricName]: 1 },
        attributes: { [attribute]: 'recorded' },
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
