import Foundation
import Capacitor
import FirebaseCore

public class FirebaseMessagingHelper {
    public static func createNotificationResult(notification: UNNotification) -> JSObject {
        var result = JSObject()
        result["body"] = notification.request.content.body
        result["data"] = JSTypes.coerceDictionaryToJSObject(notification.request.content.userInfo) ?? [:]
        result["id"] = notification.request.identifier
        result["subtitle"] = notification.request.content.subtitle
        result["title"] = notification.request.content.title
        return result
    }

    public static func createNotificationResult(userInfo: [AnyHashable: Any]) -> JSObject {
        var result = JSObject()
        result["data"] = JSTypes.coerceDictionaryToJSObject(userInfo) ?? [:]
        result["id"] = getMessageId(userInfo: userInfo)
        return result
    }

    public static func getMessageId(userInfo: [AnyHashable: Any]) -> String? {
        return userInfo["gcm.message_id"] as? String
    }
}
