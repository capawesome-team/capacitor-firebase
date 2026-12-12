import {
  FirebaseAuthentication,
  Persistence,
  ProviderId,
} from '@capacitor-firebase/authentication';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake. Firebase only talks to the local Firebase emulators.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  authDomain: 'demo-capacitor-firebase.firebaseapp.com',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const eventNames = [
  'authStateChange',
  'idTokenChange',
  'phoneVerificationCompleted',
  'phoneVerificationFailed',
  'phoneCodeSent',
];
const newEmail = 'jane.roe@example.com';
const openIdConnectProviderId = 'oidc.example';

const getEmail = () => document.querySelector('#email').value;
const getPassword = () => document.querySelector('#password').value;
const getPhoneNumber = () => document.querySelector('#phoneNumber').value;
const getVerificationCode = () =>
  document.querySelector('#verificationCode').value;
const getOobCode = () => document.querySelector('#oobCode').value;
const getEmailLink = () => document.querySelector('#emailLink').value;
const getCustomToken = () => document.querySelector('#customToken').value;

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

const useEmulator = () =>
  FirebaseAuthentication.useEmulator({
    // An Android emulator device reaches the host computer at 10.0.2.2.
    host: Capacitor.getPlatform() === 'android' ? '10.0.2.2' : 'localhost',
    port: 9099,
  });

let verificationId;
let phoneCodeSentListener;

/** Replaces the listener on every call, so it still works after `removeAllListeners`. */
const storeVerificationIdOnCodeSent = async () => {
  await phoneCodeSentListener?.remove();
  phoneCodeSentListener = await FirebaseAuthentication.addListener(
    'phoneCodeSent',
    event => {
      verificationId = event.verificationId;
    },
  );
};

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  applyActionCode: () =>
    FirebaseAuthentication.applyActionCode({ oobCode: getOobCode() }),
  confirmPasswordReset: () =>
    FirebaseAuthentication.confirmPasswordReset({
      oobCode: getOobCode(),
      newPassword: getPassword(),
    }),
  confirmVerificationCode: () =>
    FirebaseAuthentication.confirmVerificationCode({
      verificationId,
      verificationCode: getVerificationCode(),
    }),
  createUserWithEmailAndPassword: () =>
    FirebaseAuthentication.createUserWithEmailAndPassword({
      email: getEmail(),
      password: getPassword(),
    }),
  deleteUser: () => FirebaseAuthentication.deleteUser(),
  fetchSignInMethodsForEmail: () =>
    FirebaseAuthentication.fetchSignInMethodsForEmail({ email: getEmail() }),
  getCurrentUser: () => FirebaseAuthentication.getCurrentUser(),
  getPendingAuthResult: () => FirebaseAuthentication.getPendingAuthResult(),
  getIdToken: () => FirebaseAuthentication.getIdToken(),
  getIdTokenResult: () => FirebaseAuthentication.getIdTokenResult(),
  getRedirectResult: () => FirebaseAuthentication.getRedirectResult(),
  getTenantId: () => FirebaseAuthentication.getTenantId(),
  isSignInWithEmailLink: () =>
    FirebaseAuthentication.isSignInWithEmailLink({
      emailLink: getEmailLink(),
    }),
  linkWithApple: () => FirebaseAuthentication.linkWithApple(),
  linkWithEmailAndPassword: () =>
    FirebaseAuthentication.linkWithEmailAndPassword({
      email: getEmail(),
      password: getPassword(),
    }),
  linkWithEmailLink: () =>
    FirebaseAuthentication.linkWithEmailLink({
      email: getEmail(),
      emailLink: getEmailLink(),
    }),
  linkWithFacebook: () => FirebaseAuthentication.linkWithFacebook(),
  linkWithGameCenter: () => FirebaseAuthentication.linkWithGameCenter(),
  linkWithGithub: () => FirebaseAuthentication.linkWithGithub(),
  linkWithGoogle: () => FirebaseAuthentication.linkWithGoogle(),
  linkWithMicrosoft: () => FirebaseAuthentication.linkWithMicrosoft(),
  linkWithOpenIdConnect: () =>
    FirebaseAuthentication.linkWithOpenIdConnect({
      providerId: openIdConnectProviderId,
    }),
  linkWithPhoneNumber: async () => {
    await storeVerificationIdOnCodeSent();
    return FirebaseAuthentication.linkWithPhoneNumber({
      phoneNumber: getPhoneNumber(),
    });
  },
  linkWithPlayGames: () => FirebaseAuthentication.linkWithPlayGames(),
  linkWithTwitter: () => FirebaseAuthentication.linkWithTwitter(),
  linkWithYahoo: () => FirebaseAuthentication.linkWithYahoo(),
  reload: () => FirebaseAuthentication.reload(),
  revokeAccessToken: () =>
    FirebaseAuthentication.revokeAccessToken({ token: 'example-token' }),
  sendEmailVerification: () => FirebaseAuthentication.sendEmailVerification(),
  sendPasswordResetEmail: () =>
    FirebaseAuthentication.sendPasswordResetEmail({ email: getEmail() }),
  sendSignInLinkToEmail: () =>
    FirebaseAuthentication.sendSignInLinkToEmail({
      email: getEmail(),
      actionCodeSettings: {
        url: 'https://example.com/finish-sign-in',
        handleCodeInApp: true,
      },
    }),
  setLanguageCode: () =>
    FirebaseAuthentication.setLanguageCode({ languageCode: 'en' }),
  setPersistence: () =>
    FirebaseAuthentication.setPersistence({
      persistence: Persistence.IndexedDbLocal,
    }),
  setTenantId: () =>
    FirebaseAuthentication.setTenantId({ tenantId: 'example-tenant' }),
  signInAnonymously: () => FirebaseAuthentication.signInAnonymously(),
  signInWithApple: () => FirebaseAuthentication.signInWithApple(),
  signInWithCustomToken: () =>
    FirebaseAuthentication.signInWithCustomToken({ token: getCustomToken() }),
  signInWithEmailAndPassword: () =>
    FirebaseAuthentication.signInWithEmailAndPassword({
      email: getEmail(),
      password: getPassword(),
    }),
  signInWithEmailLink: () =>
    FirebaseAuthentication.signInWithEmailLink({
      email: getEmail(),
      emailLink: getEmailLink(),
    }),
  signInWithFacebook: () => FirebaseAuthentication.signInWithFacebook(),
  signInWithGameCenter: () => FirebaseAuthentication.signInWithGameCenter(),
  signInWithGithub: () => FirebaseAuthentication.signInWithGithub(),
  signInWithGoogle: () => FirebaseAuthentication.signInWithGoogle(),
  signInWithMicrosoft: () => FirebaseAuthentication.signInWithMicrosoft(),
  signInWithOpenIdConnect: () =>
    FirebaseAuthentication.signInWithOpenIdConnect({
      providerId: openIdConnectProviderId,
    }),
  signInWithPhoneNumber: async () => {
    await storeVerificationIdOnCodeSent();
    return FirebaseAuthentication.signInWithPhoneNumber({
      phoneNumber: getPhoneNumber(),
    });
  },
  signInWithPlayGames: () => FirebaseAuthentication.signInWithPlayGames(),
  signInWithTwitter: () => FirebaseAuthentication.signInWithTwitter(),
  signInWithYahoo: () => FirebaseAuthentication.signInWithYahoo(),
  signOut: () => FirebaseAuthentication.signOut(),
  unlink: () =>
    FirebaseAuthentication.unlink({ providerId: ProviderId.PASSWORD }),
  updateEmail: () => FirebaseAuthentication.updateEmail({ newEmail }),
  updatePassword: () =>
    FirebaseAuthentication.updatePassword({ newPassword: getPassword() }),
  updateProfile: () =>
    FirebaseAuthentication.updateProfile({
      displayName: 'Jane Doe',
      photoUrl: 'https://example.com/jane-doe.png',
    }),
  useAppLanguage: () => FirebaseAuthentication.useAppLanguage(),
  useEmulator,
  verifyBeforeUpdateEmail: () =>
    FirebaseAuthentication.verifyBeforeUpdateEmail({ newEmail }),
  checkAppTrackingTransparencyPermission: () =>
    FirebaseAuthentication.checkAppTrackingTransparencyPermission(),
  requestAppTrackingTransparencyPermission: () =>
    FirebaseAuthentication.requestAppTrackingTransparencyPermission(),
  addListener: async () => {
    for (const eventName of eventNames) {
      await FirebaseAuthentication.addListener(eventName, event =>
        showEvent(eventName, event),
      );
    }
  },
  removeAllListeners: () => FirebaseAuthentication.removeAllListeners(),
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
