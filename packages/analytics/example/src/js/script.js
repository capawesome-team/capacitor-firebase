import {
  ConsentStatus,
  FirebaseAnalytics,
} from '@capacitor-firebase/analytics';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const sampleEmailAddress = 'jane.doe@example.com';
const samplePhoneNumber = '+15555550100';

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
  getAppInstanceId: () => FirebaseAnalytics.getAppInstanceId(),
  setConsent: () =>
    FirebaseAnalytics.setConsent({ analyticsStorage: ConsentStatus.Granted }),
  setUserId: () => FirebaseAnalytics.setUserId({ userId: 'example-user' }),
  setUserProperty: () =>
    FirebaseAnalytics.setUserProperty({ key: 'favorite_food', value: 'pizza' }),
  setCurrentScreen: () =>
    FirebaseAnalytics.setCurrentScreen({ screenName: 'Example' }),
  logEvent: () =>
    FirebaseAnalytics.logEvent({
      name: 'select_content',
      params: { content_type: 'button', item_id: 'logEvent' },
    }),
  setSessionTimeoutDuration: () =>
    FirebaseAnalytics.setSessionTimeoutDuration({ duration: 1800 }),
  setEnabled: () => FirebaseAnalytics.setEnabled({ enabled: true }),
  isEnabled: () => FirebaseAnalytics.isEnabled(),
  resetAnalyticsData: () => FirebaseAnalytics.resetAnalyticsData(),
  logTransaction: () =>
    FirebaseAnalytics.logTransaction({ transactionId: '2000000000000000' }),
  initiateOnDeviceConversionMeasurementWithEmailAddress: () =>
    FirebaseAnalytics.initiateOnDeviceConversionMeasurementWithEmailAddress({
      emailAddress: sampleEmailAddress,
    }),
  initiateOnDeviceConversionMeasurementWithPhoneNumber: () =>
    FirebaseAnalytics.initiateOnDeviceConversionMeasurementWithPhoneNumber({
      phoneNumber: samplePhoneNumber,
    }),
  initiateOnDeviceConversionMeasurementWithHashedEmailAddress: () =>
    FirebaseAnalytics.initiateOnDeviceConversionMeasurementWithHashedEmailAddress(
      { emailAddressToHash: sampleEmailAddress },
    ),
  initiateOnDeviceConversionMeasurementWithHashedPhoneNumber: () =>
    FirebaseAnalytics.initiateOnDeviceConversionMeasurementWithHashedPhoneNumber(
      { phoneNumberToHash: samplePhoneNumber },
    ),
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
