package io.capawesome.capacitorjs.plugins.firebase.authentication.classes;

public class CustomExceptions {

    public static final CustomException ACTION_CODE_SETTINGS_MISSING = new CustomException(null, "actionCodeSettings must be provided.");
    public static final CustomException APPLE_PROVIDER_NOT_ENABLED = new CustomException(
        null,
        "Apple sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration."
    );
    public static final CustomException CONSENT_SCREEN_LAUNCH_FAILED = new CustomException(null, "The consent screen could not be opened.");
    public static final CustomException CREDENTIAL_NOT_GOOGLE_ID_TOKEN = new CustomException(
        null,
        "The credential is not a Google ID token credential."
    );
    public static final CustomException CUSTOM_TOKEN_SKIP_NATIVE_AUTH = new CustomException(
        null,
        "signInWithCustomToken cannot be used in combination with skipNativeAuth."
    );
    public static final CustomException EMAIL_LINK_MISSING = new CustomException(null, "emailLink must be provided.");
    public static final CustomException EMAIL_LINK_SIGN_IN_SKIP_NATIVE_AUTH = new CustomException(
        null,
        "signInWithEmailLink cannot be used in combination with skipNativeAuth."
    );
    public static final CustomException EMAIL_MISSING = new CustomException(null, "email must be provided.");
    public static final CustomException EMAIL_SIGN_IN_SKIP_NATIVE_AUTH = new CustomException(
        null,
        "createUserWithEmailAndPassword and signInWithEmailAndPassword cannot be used in combination with skipNativeAuth."
    );
    public static final CustomException FACEBOOK_PROVIDER_NOT_ENABLED = new CustomException(
        null,
        "Facebook sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration."
    );
    public static final CustomException GOOGLE_PROVIDER_NOT_ENABLED = new CustomException(
        null,
        "Google sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration."
    );
    public static final CustomException HOST_MISSING = new CustomException(null, "host must be provided.");
    public static final CustomException NEW_EMAIL_MISSING = new CustomException(null, "newEmail must be provided.");
    public static final CustomException NEW_PASSWORD_MISSING = new CustomException(null, "newPassword must be provided.");
    public static final CustomException NO_BROWSER_AVAILABLE = new CustomException(
        null,
        "No browser is available to complete the sign-in flow."
    );
    public static final CustomException NO_USER_SIGNED_IN = new CustomException(null, "No user is signed in.");
    public static final CustomException OOB_CODE_MISSING = new CustomException(null, "oobCode must be provided.");
    public static final CustomException PASSWORD_MISSING = new CustomException(null, "password must be provided.");
    public static final CustomException PHONE_NUMBER_MISSING = new CustomException(null, "phoneNumber must be provided.");
    public static final CustomException PHONE_PROVIDER_NOT_ENABLED = new CustomException(
        null,
        "Phone sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration."
    );
    public static final CustomException PHONE_RESEND_TOKEN_MISSING = new CustomException(
        null,
        "signInWithPhoneNumber must be called once before using the resendCode option."
    );
    public static final CustomException PLAY_GAMES_PROVIDER_NOT_ENABLED = new CustomException(
        null,
        "Play Games sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration."
    );
    public static final CustomException PROVIDER_ID_MISSING = new CustomException(null, "providerId must be provided.");
    public static final CustomException SIGN_IN_ANONYMOUSLY_SKIP_NATIVE_AUTH = new CustomException(
        null,
        "signInAnonymously cannot be used in combination with skipNativeAuth."
    );
    public static final CustomException SIGN_IN_CANCELED = new CustomException("SIGN_IN_CANCELED", "The user canceled the sign-in flow.");
    public static final CustomException SIGN_IN_REPLACED = new CustomException(null, "The sign-in flow was replaced by a newer call.");
    public static final CustomException TENANT_ID_MISSING = new CustomException(null, "tenantId must be provided.");
    public static final CustomException TOKEN_MISSING = new CustomException(null, "token must be provided.");
    public static final CustomException VERIFICATION_CODE_MISSING = new CustomException(null, "verificationCode must be provided.");
    public static final CustomException VERIFICATION_ID_MISSING = new CustomException(null, "verificationId must be provided.");
}
