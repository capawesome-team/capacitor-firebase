const { onCall } = require('firebase-functions/https');

exports.echo = onCall(request => request.data);
