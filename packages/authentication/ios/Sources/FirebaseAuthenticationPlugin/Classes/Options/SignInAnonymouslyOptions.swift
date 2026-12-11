import Foundation
import Capacitor

@objc public class SignInAnonymouslyOptions: SignInOptions {
    let appName: String?

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.appName = SignInAnonymouslyOptions.getAppNameFromCall(call)
        try super.init(call, config: config)
    }

    private static func getAppNameFromCall(_ call: CAPPluginCall) -> String? {
        return call.getString("appName")
    }
}
