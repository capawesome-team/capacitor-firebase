export default {
  input: 'dist/esm/index.js',
  output: [
    {
      file: 'dist/plugin.js',
      format: 'iife',
      name: 'capacitorFirebaseAuthentication',
      globals: {
        '@capacitor/core': 'capacitorExports',
        'firebase/app': 'firebaseAppExports',
        'firebase/auth': 'firebaseAuthExports',
      },
      sourcemap: true,
      inlineDynamicImports: true,
    },
    {
      dir: 'dist',
      entryFileNames: 'plugin.cjs.js',
      chunkFileNames: 'plugin-[name].cjs.js',
      format: 'cjs',
      sourcemap: true,
    },
  ],
  external: ['@capacitor/core', 'firebase/app', 'firebase/auth'],
};
