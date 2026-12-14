import Foundation
import Capacitor

@objc public class SetCurrentScreenOptions: NSObject {
    let screenClass: String?
    let screenName: String?

    init(_ call: CAPPluginCall, viewController: UIViewController?) {
        self.screenName = SetCurrentScreenOptions.getScreenNameFromCall(call)
        self.screenClass = SetCurrentScreenOptions.getScreenClassFromCall(call, viewController: viewController)
    }

    private static func getScreenClassFromCall(_ call: CAPPluginCall, viewController: UIViewController?) -> String? {
        if let screenClassOverride = call.getString("screenClassOverride") {
            return screenClassOverride
        }
        // The SDK would take the class of the SwiftUI hosting controller, which is longer than the SDK allows.
        guard let viewController = viewController else {
            return nil
        }
        return String(describing: type(of: viewController))
    }

    private static func getScreenNameFromCall(_ call: CAPPluginCall) -> String? {
        return call.getString("screenName")
    }
}
