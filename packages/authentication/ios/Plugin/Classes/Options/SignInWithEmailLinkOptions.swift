import Foundation
import Capacitor

@objc public class SignInWithEmailLinkOptions: SignInOptions {
    let appName: String?
    let email: String
    let emailLink: String

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.email = SignInWithEmailLinkOptions.getEmailFromCall(call)
        self.emailLink = SignInWithEmailLinkOptions.getEmailLinkFromCall(call)
        self.appName = SignInWithEmailLinkOptions.getAppNameFromCall(call)
        try super.init(call, config: config)
    }

    private static func getAppNameFromCall(_ call: CAPPluginCall) -> String? {
        return call.getString("appName")
    }

    private static func getEmailFromCall(_ call: CAPPluginCall) -> String {
        return call.getString("email", "")
    }

    private static func getEmailLinkFromCall(_ call: CAPPluginCall) -> String {
        return call.getString("emailLink", "")
    }
}
