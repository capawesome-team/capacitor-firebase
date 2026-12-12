import { FirebaseFirestore } from '@capacitor-firebase/firestore';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake. Firebase only talks to the local Firebase emulators.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
const collectionReference = 'users';
const sampleData = { first: 'Alan', last: 'Turing', born: 1912 };

const getDocumentReference = () =>
  document.querySelector('#documentReference').value;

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

const showSnapshot = (event, error) => {
  const text = error
    ? `Snapshot error: ${error.message ?? error}`
    : `Snapshot: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#snapshot').textContent = text;
};

const useEmulator = () =>
  FirebaseFirestore.useEmulator({
    // An Android emulator device reaches the host computer at 10.0.2.2.
    host: Capacitor.getPlatform() === 'android' ? '10.0.2.2' : 'localhost',
    port: 8080,
  });

let callbackId;

/** One entry per method of the plugin interface. The key is the ID of the button. */
const actions = {
  addDocument: () =>
    FirebaseFirestore.addDocument({
      reference: collectionReference,
      data: sampleData,
    }),
  addCollectionGroupSnapshotListener: async () => {
    callbackId = await FirebaseFirestore.addCollectionGroupSnapshotListener(
      { reference: collectionReference },
      showSnapshot,
    );
    return { callbackId };
  },
  addCollectionSnapshotListener: async () => {
    callbackId = await FirebaseFirestore.addCollectionSnapshotListener(
      { reference: collectionReference },
      showSnapshot,
    );
    return { callbackId };
  },
  addDocumentSnapshotListener: async () => {
    callbackId = await FirebaseFirestore.addDocumentSnapshotListener(
      { reference: getDocumentReference() },
      showSnapshot,
    );
    return { callbackId };
  },
  clearPersistence: () => FirebaseFirestore.clearPersistence(),
  deleteDocument: () =>
    FirebaseFirestore.deleteDocument({ reference: getDocumentReference() }),
  disableNetwork: () => FirebaseFirestore.disableNetwork(),
  disablePersistence: () => FirebaseFirestore.disablePersistence(),
  enablePersistence: () => FirebaseFirestore.enablePersistence(),
  enableNetwork: () => FirebaseFirestore.enableNetwork(),
  getCollection: () =>
    FirebaseFirestore.getCollection({ reference: collectionReference }),
  getCollectionGroup: () =>
    FirebaseFirestore.getCollectionGroup({ reference: collectionReference }),
  getCountFromServer: () =>
    FirebaseFirestore.getCountFromServer({ reference: collectionReference }),
  getDocument: () =>
    FirebaseFirestore.getDocument({ reference: getDocumentReference() }),
  removeAllListeners: () => FirebaseFirestore.removeAllListeners(),
  removeSnapshotListener: () =>
    FirebaseFirestore.removeSnapshotListener({ callbackId }),
  setDocument: () =>
    FirebaseFirestore.setDocument({
      reference: getDocumentReference(),
      data: sampleData,
    }),
  terminate: async () => {
    await FirebaseFirestore.terminate();
    // ALWAYS connect to the emulator again. A new instance talks to the real Firestore host.
    await useEmulator();
  },
  updateDocument: () =>
    FirebaseFirestore.updateDocument({
      reference: getDocumentReference(),
      data: { born: 1913 },
    }),
  useEmulator,
  writeBatch: () =>
    FirebaseFirestore.writeBatch({
      operations: [
        {
          type: 'set',
          reference: 'users/grace',
          data: { first: 'Grace', last: 'Hopper', born: 1906 },
        },
        { type: 'delete', reference: 'users/ada' },
      ],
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
  showOutput(useEmulator);
});
