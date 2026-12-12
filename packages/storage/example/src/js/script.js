import { FirebaseStorage } from '@capacitor-firebase/storage';
import { Capacitor } from '@capacitor/core';
import { Directory, Encoding, Filesystem } from '@capacitor/filesystem';
import { initializeApp } from 'firebase/app';

// All values are fake. Firebase only talks to the local Firebase emulators.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  storageBucket: 'demo-capacitor-firebase.appspot.com',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const folderPath = 'examples';
const sampleText = 'Hello World!';

const getPath = () => document.querySelector('#path').value;

/** Android and iOS upload a file from the cache folder. The Web uploads a blob. */
const createSampleFile = async () => {
  if (!Capacitor.isNativePlatform()) {
    return { blob: new Blob([sampleText], { type: 'text/plain' }) };
  }
  const { uri } = await Filesystem.writeFile({
    path: 'upload.txt',
    data: sampleText,
    directory: Directory.Cache,
    encoding: Encoding.UTF8,
  });
  return { uri };
};

/** Android and iOS download into the cache folder. The Web gets a blob in the callback. */
const getDownloadUri = async () => {
  if (!Capacitor.isNativePlatform()) {
    return undefined;
  }
  const { uri } = await Filesystem.getUri({
    path: 'download.txt',
    directory: Directory.Cache,
  });
  return uri;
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

const showProgress = (event, error) => {
  const text = error
    ? `Progress error: ${error.message ?? error}`
    : `Progress: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#progress').textContent = text;
};

const useEmulator = () =>
  FirebaseStorage.useEmulator({
    // An Android emulator device reaches the host computer at 10.0.2.2.
    host: Capacitor.getPlatform() === 'android' ? '10.0.2.2' : 'localhost',
    port: 9199,
  });

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  deleteFile: () => FirebaseStorage.deleteFile({ path: getPath() }),
  getDownloadUrl: () => FirebaseStorage.getDownloadUrl({ path: getPath() }),
  getMetadata: () => FirebaseStorage.getMetadata({ path: getPath() }),
  listFiles: () => FirebaseStorage.listFiles({ path: folderPath }),
  updateMetadata: () =>
    FirebaseStorage.updateMetadata({
      path: getPath(),
      metadata: { customMetadata: { source: 'example app' } },
    }),
  downloadFile: async () => {
    const uri = await getDownloadUri();
    return FirebaseStorage.downloadFile({ path: getPath(), uri }, showProgress);
  },
  uploadFile: async () => {
    const sampleFile = await createSampleFile();
    return FirebaseStorage.uploadFile(
      {
        path: getPath(),
        ...sampleFile,
        metadata: { contentType: 'text/plain' },
      },
      showProgress,
    );
  },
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
