import Foundation
import Capacitor

@objc public class SignInWithFacebookOptions: SignInWithOAuthOptions {
    let useLimitedLogin: Bool

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.useLimitedLogin = SignInWithFacebookOptions.getUseLimitedLoginFromCall(call)
        try super.init(call, config: config)
    }

    private static func getUseLimitedLoginFromCall(_ call: CAPPluginCall) -> Bool {
        return call.getBool("useLimitedLogin", false)
    }
}
