# Firebase JavaScript SDK

The plugins use the native Firebase SDKs on Android and iOS. Only the Web implementation of a plugin uses the [Firebase JavaScript SDK](https://firebase.google.com/docs/web/setup), which is the `firebase` package.

## Apps that run on the Web

Install the `firebase` package next to the plugins:

```bash
npm install firebase
```

## Apps that only run on Android and iOS

You do not need the `firebase` package. The Web implementation of a plugin is never loaded on Android and iOS.

Your bundler still looks for the package when it builds your app. Without the package, the build fails because the bundler cannot find `firebase/app` or another module of the package. Tell your bundler to skip the package as shown below.

**Attention**: With this setting, the plugins do not work when your app runs in a browser. Install the `firebase` package if you also test your app in a browser.

### Angular

Add the following to the `options` of the `build` target in your `angular.json` file:

```json
"externalDependencies": ["firebase"]
```

This option requires the `application` builder.

### Vite

Add the following to your `vite.config.ts` file:

```ts
import { defineConfig } from 'vite';

export default defineConfig({
  build: {
    rolldownOptions: {
      external: [/^firebase(\/|$)/],
    },
  },
});
```

Use `rollupOptions` instead of `rolldownOptions` with Vite 7.

### webpack

Add the following to your webpack configuration:

```js
module.exports = {
  resolve: {
    alias: {
      firebase: false,
    },
  },
};
```

### esbuild

Add the following to your build options:

```js
external: ['firebase'],
```
