import Foundation

enum CustomError: Error {
    case actionCodeSettingsMissing
    case appleCredentialInvalid
    case appleIdentityTokenInvalid
    case appleIdentityTokenMissing
    case appleProviderNotEnabled
    case appNotFound
    case clientIdMissing
    case customTokenSkipNativeAuth
    case emailLinkInvalid
    case emailLinkMissing
    case emailLinkSignInSkipNativeAuth
    case emailMissing
    case emailSignInSkipNativeAuth
    case facebookProviderNotEnabled
    case facebookSdkNotIncluded
    case facebookTokenMissing
    case firebaseNotConfigured
    case gameCenterProviderNotEnabled
    case getCredentialFailed
    case googleIdTokenMissing
    case googleProviderNotEnabled
    case googleSdkNotIncluded
    case handleCodeInAppRequired
    case hostMissing
    case newEmailMissing
    case newPasswordMissing
    case noUserSignedIn
    case oobCodeMissing
    case passwordMissing
    case phoneNumberMissing
    case phoneProviderNotEnabled
    case providerIdMissing
    case signInAnonymouslySkipNativeAuth
    case signInCanceled
    case signInReplaced
    case tenantIdMissing
    case tokenMissing
    case trackingUsageDescriptionMissing
    case verificationCodeMissing
    case verificationIdMissing
    case viewControllerMissing

    var code: String? {
        switch self {
        case .actionCodeSettingsMissing, .appleCredentialInvalid, .appleIdentityTokenInvalid, .appleIdentityTokenMissing, .appleProviderNotEnabled,
             .appNotFound, .clientIdMissing, .customTokenSkipNativeAuth, .emailLinkInvalid, .emailLinkMissing, .emailLinkSignInSkipNativeAuth,
             .emailMissing, .emailSignInSkipNativeAuth, .facebookProviderNotEnabled, .facebookSdkNotIncluded, .facebookTokenMissing,
             .firebaseNotConfigured, .gameCenterProviderNotEnabled, .getCredentialFailed, .googleIdTokenMissing, .googleProviderNotEnabled,
             .googleSdkNotIncluded, .handleCodeInAppRequired, .hostMissing, .newEmailMissing, .newPasswordMissing, .noUserSignedIn, .oobCodeMissing,
             .passwordMissing, .phoneNumberMissing, .phoneProviderNotEnabled, .providerIdMissing, .signInAnonymouslySkipNativeAuth,
             .signInReplaced, .tenantIdMissing, .tokenMissing, .trackingUsageDescriptionMissing, .verificationCodeMissing, .verificationIdMissing,
             .viewControllerMissing:
            return nil
        case .signInCanceled:
            return "SIGN_IN_CANCELED"
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .actionCodeSettingsMissing:
            return NSLocalizedString("actionCodeSettings must be provided.", comment: "actionCodeSettingsMissing")
        case .appleCredentialInvalid:
            return NSLocalizedString("The authorization credential is not an Apple ID credential.", comment: "appleCredentialInvalid")
        case .appleIdentityTokenInvalid:
            return NSLocalizedString("Unable to serialize the identity token.", comment: "appleIdentityTokenInvalid")
        case .appleIdentityTokenMissing:
            return NSLocalizedString("Unable to fetch the identity token.", comment: "appleIdentityTokenMissing")
        case .appleProviderNotEnabled:
            return NSLocalizedString(
                "Apple sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration.",
                comment: "appleProviderNotEnabled"
            )
        case .appNotFound:
            return NSLocalizedString("No app with the given appName has been initialized.", comment: "appNotFound")
        case .clientIdMissing:
            return NSLocalizedString(
                "clientID is missing. Make sure your GoogleService-Info.plist contains a CLIENT_ID.",
                comment: "clientIdMissing"
            )
        case .customTokenSkipNativeAuth:
            return NSLocalizedString(
                "signInWithCustomToken cannot be used in combination with skipNativeAuth.",
                comment: "customTokenSkipNativeAuth"
            )
        case .emailLinkInvalid:
            return NSLocalizedString("The email link is not a valid sign-in link.", comment: "emailLinkInvalid")
        case .emailLinkMissing:
            return NSLocalizedString("emailLink must be provided.", comment: "emailLinkMissing")
        case .emailLinkSignInSkipNativeAuth:
            return NSLocalizedString(
                "signInWithEmailLink cannot be used in combination with skipNativeAuth.",
                comment: "emailLinkSignInSkipNativeAuth"
            )
        case .emailMissing:
            return NSLocalizedString("email must be provided.", comment: "emailMissing")
        case .emailSignInSkipNativeAuth:
            return NSLocalizedString(
                "createUserWithEmailAndPassword and signInWithEmailAndPassword cannot be used in combination with skipNativeAuth.",
                comment: "emailSignInSkipNativeAuth"
            )
        case .facebookProviderNotEnabled:
            return NSLocalizedString(
                "Facebook sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration.",
                comment: "facebookProviderNotEnabled"
            )
        case .facebookSdkNotIncluded:
            return NSLocalizedString(
                "The Facebook SDK is not included in this build. Add the required Swift package trait.",
                comment: "facebookSdkNotIncluded"
            )
        case .facebookTokenMissing:
            return NSLocalizedString("Facebook did not return a token.", comment: "facebookTokenMissing")
        case .firebaseNotConfigured:
            return NSLocalizedString("Firebase is not configured.", comment: "firebaseNotConfigured")
        case .gameCenterProviderNotEnabled:
            return NSLocalizedString(
                "Game Center sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration.",
                comment: "gameCenterProviderNotEnabled"
            )
        case .getCredentialFailed:
            return NSLocalizedString("getCredential failed.", comment: "getCredentialFailed")
        case .googleIdTokenMissing:
            return NSLocalizedString("Google Sign-In result does not contain an ID token.", comment: "googleIdTokenMissing")
        case .googleProviderNotEnabled:
            return NSLocalizedString(
                "Google sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration.",
                comment: "googleProviderNotEnabled"
            )
        case .googleSdkNotIncluded:
            return NSLocalizedString(
                "The Google Sign-In SDK is not included in this build. Add the required Swift package trait.",
                comment: "googleSdkNotIncluded"
            )
        case .handleCodeInAppRequired:
            return NSLocalizedString("actionCodeSettings.handleCodeInApp must be true.", comment: "handleCodeInAppRequired")
        case .hostMissing:
            return NSLocalizedString("host must be provided.", comment: "hostMissing")
        case .newEmailMissing:
            return NSLocalizedString("newEmail must be provided.", comment: "newEmailMissing")
        case .newPasswordMissing:
            return NSLocalizedString("newPassword must be provided.", comment: "newPasswordMissing")
        case .noUserSignedIn:
            return NSLocalizedString("No user is signed in.", comment: "noUserSignedIn")
        case .oobCodeMissing:
            return NSLocalizedString("oobCode must be provided.", comment: "oobCodeMissing")
        case .passwordMissing:
            return NSLocalizedString("password must be provided.", comment: "passwordMissing")
        case .phoneNumberMissing:
            return NSLocalizedString("phoneNumber must be provided.", comment: "phoneNumberMissing")
        case .phoneProviderNotEnabled:
            return NSLocalizedString(
                "Phone sign-in provider is not enabled. Make sure to add the provider to the 'providers' list in the Capacitor configuration.",
                comment: "phoneProviderNotEnabled"
            )
        case .providerIdMissing:
            return NSLocalizedString("providerId must be provided.", comment: "providerIdMissing")
        case .signInAnonymouslySkipNativeAuth:
            return NSLocalizedString(
                "signInAnonymously cannot be used in combination with skipNativeAuth.",
                comment: "signInAnonymouslySkipNativeAuth"
            )
        case .signInCanceled:
            return NSLocalizedString("The user canceled the sign-in flow.", comment: "signInCanceled")
        case .signInReplaced:
            return NSLocalizedString("The sign-in flow was replaced by a newer call.", comment: "signInReplaced")
        case .tenantIdMissing:
            return NSLocalizedString("tenantId must be provided.", comment: "tenantIdMissing")
        case .tokenMissing:
            return NSLocalizedString("token must be provided.", comment: "tokenMissing")
        case .trackingUsageDescriptionMissing:
            return NSLocalizedString(
                "NSUserTrackingUsageDescription must be set in the Info.plist file.",
                comment: "trackingUsageDescriptionMissing"
            )
        case .verificationCodeMissing:
            return NSLocalizedString("verificationCode must be provided.", comment: "verificationCodeMissing")
        case .verificationIdMissing:
            return NSLocalizedString("verificationId must be provided.", comment: "verificationIdMissing")
        case .viewControllerMissing:
            return NSLocalizedString("No view controller available to present the sign-in flow.", comment: "viewControllerMissing")
        }
    }
}
