import Foundation
import Capacitor

@objc public class PhoneVerificationFailedEvent: NSObject, Result {
    let error: Error

    init(error: Error) {
        self.error = error
    }

    public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["message"] = error.localizedDescription
        result["code"] = FirebaseAuthenticationHelper.createErrorCode(error: error)
        return result as AnyObject
    }
}
