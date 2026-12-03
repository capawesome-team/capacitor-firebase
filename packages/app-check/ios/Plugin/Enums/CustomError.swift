import Foundation

enum CustomError: Error {
    case enabledMissing
    case getTokenFailed
    case notInitialized
    case providerFactoryNotInstalled

    var code: String? {
        switch self {
        case .enabledMissing,
             .getTokenFailed,
             .notInitialized,
             .providerFactoryNotInstalled:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .enabledMissing:
            return NSLocalizedString("enabled must be provided.", comment: "enabledMissing")
        case .getTokenFailed:
            return NSLocalizedString("Failed to get token.", comment: "getTokenFailed")
        case .notInitialized:
            return NSLocalizedString("App Check has not been initialized.", comment: "notInitialized")
        case .providerFactoryNotInstalled:
            return NSLocalizedString(
                "The App Check provider factory was not installed before Firebase was configured. "
                    + "Call `FirebaseAppCheckPlugin.installProviderFactory()` before `FirebaseApp.configure()`.",
                comment: "providerFactoryNotInstalled"
            )
        }
    }
}
