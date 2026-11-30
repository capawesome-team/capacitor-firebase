import Foundation
import Capacitor

@objc public class UnregisteredEvent: NSObject, Result {
    let installationId: String

    init(installationId: String) {
        self.installationId = installationId
    }

    @objc public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["installationId"] = installationId
        return result as AnyObject
    }
}
