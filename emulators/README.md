# Firebase Emulators

This folder holds the setup of the [Firebase Local Emulator Suite](https://firebase.google.com/docs/emulator-suite) for the example apps in `packages/*/example`.

The example apps use a made-up Firebase project with the ID `demo-capacitor-firebase` and a made-up API key. You need no Firebase account.

The example apps of Authentication, Firestore, Functions and Storage talk to the emulators on your machine. The other example apps have no emulator. Their Firebase SDKs still send requests to Google servers, some of them when the app starts. These requests carry the made-up key and project ID and data about the device, and Google refuses most of them.

## Requirements

- Node.js 24
- Java 21 or newer

## Start the emulators

Install the dependencies of the test function once. Run this in the `emulators/functions` folder:

```bash
npm install
```

Then start the emulators. Run this in the `emulators` folder:

```bash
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

The example apps of Authentication, Firestore, Functions and Storage connect to their emulator when the page loads. The host depends on where the app runs:

- Android emulator: `10.0.2.2`
- iOS simulator and browser: `localhost`

The emulators only listen on your own machine, so a real device cannot reach them.

On Android 17 and newer, the app also needs the permission for the local network. Grant it once after the app is installed:

```bash
adb shell pm grant com.example.plugin android.permission.ACCESS_LOCAL_NETWORK
```

## What is in this folder

- `firebase.json`: the emulators and their ports.
- `firestore.rules` and `storage.rules`: rules that allow every read and write. Never use them in a real project.
- `functions`: one callable function with the name `echo`. It returns the data it gets.
