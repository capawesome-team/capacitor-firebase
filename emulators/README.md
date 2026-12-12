# Firebase Emulators

This folder holds the setup of the [Firebase Local Emulator Suite](https://firebase.google.com/docs/emulator-suite) for the example apps in `packages/*/example`.

The example apps use a made-up Firebase project with the ID `demo-capacitor-firebase`. A project ID that starts with `demo-` only exists on your machine. You need no Firebase account, and no data leaves your machine.

## Requirements

- Node.js 24
- Java

## Start the emulators

Install the dependencies of the test function once:

```bash
cd emulators/functions
npm install
```

Then start the emulators from the `emulators` folder:

```bash
cd emulators
npx firebase-tools@15.38.1 emulators:start --project demo-capacitor-firebase
```

| Emulator       | Port |
| -------------- | ---- |
| Authentication | 9099 |
| Firestore      | 8080 |
| Functions      | 5001 |
| Storage        | 9199 |
| Emulator UI    | 4000 |

Open `http://localhost:4000` to see the data in the Emulator UI.

## Use the emulators from an example app

An example app connects to its emulator when the page loads. The host depends on where the app runs:

- Android emulator: `10.0.2.2`
- iOS simulator and browser: `localhost`

## What is in this folder

- `firebase.json`: the emulators and their ports.
- `firestore.rules` and `storage.rules`: rules that allow every read and write. Never use them in a real project.
- `functions`: one callable function with the name `echo`. It returns the data it gets.
