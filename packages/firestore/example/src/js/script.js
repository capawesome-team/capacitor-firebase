import { FirebaseFirestore } from '@capacitor-firebase/firestore';
import { Capacitor } from '@capacitor/core';
import { initializeApp } from 'firebase/app';

// All values are fake. The app only talks to the local Firebase emulators.
const firebaseConfig = {
  apiKey: 'AFakeKeyOnlyForTheLocalFirebaseEmulator',
  projectId: 'demo-capacitor-firebase',
  messagingSenderId: '123456789012',
  appId: '1:123456789012:web:0123456789abcdef',
};
// An Android emulator device reaches the host computer at 10.0.2.2.
const emulatorHost =
  Capacitor.getPlatform() === 'android' ? '10.0.2.2' : 'localhost';
const emulatorPort = 8080;
const collectionReference = 'users';
const sampleData = { first: 'Alan', last: 'Turing', born: 1912 };

let callbackId;

const getDocumentReference = () => {
  return document.querySelector('#documentReference').value;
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

const showSnapshot = (event, error) => {
  const text = error
    ? `Snapshot error: ${error.message ?? error}`
    : `Snapshot: ${JSON.stringify(event, null, 2)}`;
  console.log(text);
  document.querySelector('#snapshot').textContent = text;
};

const useEmulator = () => {
  return FirebaseFirestore.useEmulator({
    host: emulatorHost,
    port: emulatorPort,
  });
};

document.addEventListener('DOMContentLoaded', () => {
  if (!Capacitor.isNativePlatform()) {
    initializeApp(firebaseConfig);
  }
  showOutput(useEmulator);

  document.querySelector('#addDocument').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.addDocument({
        reference: collectionReference,
        data: sampleData,
      }),
    );
  });
  document
    .querySelector('#addCollectionGroupSnapshotListener')
    .addEventListener('click', () => {
      showOutput(async () => {
        callbackId = await FirebaseFirestore.addCollectionGroupSnapshotListener(
          { reference: collectionReference },
          showSnapshot,
        );
        return { callbackId };
      });
    });
  document
    .querySelector('#addCollectionSnapshotListener')
    .addEventListener('click', () => {
      showOutput(async () => {
        callbackId = await FirebaseFirestore.addCollectionSnapshotListener(
          { reference: collectionReference },
          showSnapshot,
        );
        return { callbackId };
      });
    });
  document
    .querySelector('#addDocumentSnapshotListener')
    .addEventListener('click', () => {
      showOutput(async () => {
        callbackId = await FirebaseFirestore.addDocumentSnapshotListener(
          { reference: getDocumentReference() },
          showSnapshot,
        );
        return { callbackId };
      });
    });
  document.querySelector('#clearPersistence').addEventListener('click', () => {
    showOutput(() => FirebaseFirestore.clearPersistence());
  });
  document.querySelector('#deleteDocument').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.deleteDocument({ reference: getDocumentReference() }),
    );
  });
  document.querySelector('#disableNetwork').addEventListener('click', () => {
    showOutput(() => FirebaseFirestore.disableNetwork());
  });
  document
    .querySelector('#disablePersistence')
    .addEventListener('click', () => {
      showOutput(() => FirebaseFirestore.disablePersistence());
    });
  document.querySelector('#enablePersistence').addEventListener('click', () => {
    showOutput(() => FirebaseFirestore.enablePersistence());
  });
  document.querySelector('#enableNetwork').addEventListener('click', () => {
    showOutput(() => FirebaseFirestore.enableNetwork());
  });
  document.querySelector('#getCollection').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.getCollection({ reference: collectionReference }),
    );
  });
  document
    .querySelector('#getCollectionGroup')
    .addEventListener('click', () => {
      showOutput(() =>
        FirebaseFirestore.getCollectionGroup({
          reference: collectionReference,
        }),
      );
    });
  document
    .querySelector('#getCountFromServer')
    .addEventListener('click', () => {
      showOutput(() =>
        FirebaseFirestore.getCountFromServer({
          reference: collectionReference,
        }),
      );
    });
  document.querySelector('#getDocument').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.getDocument({ reference: getDocumentReference() }),
    );
  });
  document
    .querySelector('#removeAllListeners')
    .addEventListener('click', () => {
      showOutput(() => FirebaseFirestore.removeAllListeners());
    });
  document
    .querySelector('#removeSnapshotListener')
    .addEventListener('click', () => {
      showOutput(() =>
        FirebaseFirestore.removeSnapshotListener({ callbackId }),
      );
    });
  document.querySelector('#setDocument').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.setDocument({
        reference: getDocumentReference(),
        data: sampleData,
      }),
    );
  });
  document.querySelector('#terminate').addEventListener('click', () => {
    showOutput(async () => {
      await FirebaseFirestore.terminate();
      // ALWAYS connect to the emulator again. A new instance talks to the real Firestore host.
      await useEmulator();
    });
  });
  document.querySelector('#updateDocument').addEventListener('click', () => {
    showOutput(() =>
      FirebaseFirestore.updateDocument({
        reference: getDocumentReference(),
        data: { born: 1913 },
      }),
    );
  });
  document.querySelector('#useEmulator').addEventListener('click', () => {
    showOutput(useEmulator);
  });
  document.querySelector('#writeBatch').addEventListener('click', () => {
    showOutput(() =>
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
    );
  });
});
