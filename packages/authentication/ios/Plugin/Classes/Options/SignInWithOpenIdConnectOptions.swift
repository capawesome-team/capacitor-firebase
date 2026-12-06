import Foundation
import Capacitor

@objc public class SignInWithOpenIdConnectOptions: SignInWithOAuthOptions {
    let providerId: String

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.providerId = try SignInWithOpenIdConnectOptions.getProviderIdFromCall(call)
        try super.init(call, config: config)
    }

    private static func getProviderIdFromCall(_ call: CAPPluginCall) throws -> String {
        guard let providerId = call.getString("providerId") else {
            throw CustomError.providerIdMissing
        }
        return providerId
    }
}
