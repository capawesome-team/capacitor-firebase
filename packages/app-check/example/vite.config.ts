import { defineConfig } from 'vite';

export default defineConfig({
  root: './src',
  build: {
    outDir: '../dist',
    minify: false,
    emptyOutDir: true,
  },
  resolve: {
    // The plugin is linked from the parent folder and would bundle a second copy of the Firebase SDK.
    dedupe: ['firebase'],
  },
});
