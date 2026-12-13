const ionic = require('@ionic/eslint-config/recommended');

module.exports = [
  {
    ignores: ['**/build/**', '**/dist/**', '**/example/**', '**/example-*/**'],
  },
  ...ionic,
  { rules: { 'preserve-caught-error': 'off' } },
];
