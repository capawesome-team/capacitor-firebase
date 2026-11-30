import Foundation
import Capacitor

@objc public class PhoneCodeSentEvent: NSObject, Result {
    let verificationId: String

    init(verificationId: String) {
        self.verificationId = verificationId
    }

    public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["verificationId"] = verificationId
        return result as AnyObject
    }
}
