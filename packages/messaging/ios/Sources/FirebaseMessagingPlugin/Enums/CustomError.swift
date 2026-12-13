import Foundation

enum CustomError: Error {
    case firebaseNotConfigured
    case idMissing
    case notificationsInvalid
    case notificationsMissing
    case topicMissing

    var code: String? {
        switch self {
        case .firebaseNotConfigured,
             .idMissing,
             .notificationsInvalid,
             .notificationsMissing,
             .topicMissing:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .firebaseNotConfigured:
            return NSLocalizedString(
                "Firebase is not configured: GoogleService-Info.plist is missing from the app bundle.",
                comment: "firebaseNotConfigured"
            )
        case .idMissing:
            return NSLocalizedString("id must be provided.", comment: "idMissing")
        case .notificationsInvalid:
            return NSLocalizedString("The provided notifications are invalid.", comment: "notificationsInvalid")
        case .notificationsMissing:
            return NSLocalizedString("notifications must be provided.", comment: "notificationsMissing")
        case .topicMissing:
            return NSLocalizedString("topic must be provided.", comment: "topicMissing")
        }
    }
}
