const functions = require('firebase-functions');
const { RtcTokenBuilder, RtcRole } = require('agora-access-token');

const AGORA_APP_ID = '3d5a0aaf8fc9438e8c2dc2395bc2f51e';
const AGORA_APP_CERTIFICATE = '93441e75f5ae4cebba53efbe43707497';

const EXPIRATION_TIME_SECONDS = 3600;
const ROLE = RtcRole.PUBLISHER;

exports.generateAgoraToken = functions.https.onCall(async (data, context) => {
    // 1. Validate input parameters
    if (!context.auth) {
        throw new functions.https.HttpsError('unauthenticated', 'The function must be called by an authenticated user.');
    }

    const { channelName, uid } = data;

    if (!channelName || uid === undefined || uid === null) {
        throw new functions.https.HttpsError('invalid-argument', 'The function requires both channelName and uid.');
    }


    if (!channelName || uid === undefined || uid === null) {
        throw new functions.https.HttpsError('invalid-argument', 'The function requires both channelName and uid.');
    }

    // 2. Set privilege expiration time
    const currentTimestamp = Math.floor(Date.now() / 1000);
    const privilegeExpiredTs = currentTimestamp + EXPIRATION_TIME_SECONDS;

    // 3. Generate the RTC Token
    try {
        const token = RtcTokenBuilder.buildTokenWithUid(
            AGORA_APP_ID,
            AGORA_APP_CERTIFICATE,
            channelName,
            uid,
            ROLE,
            privilegeExpiredTs
        );

        functions.logger.info(`Successfully generated token for channel: ${channelName} and UID: ${uid}`);

        // 4. Return the generated token
        return { token: token };

    } catch (error) {
        functions.logger.error('Token generation failed:', error);
        throw new functions.https.HttpsError('internal', 'Could not generate Agora token.', error.message);
    }
});