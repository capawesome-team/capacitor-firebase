import Foundation
import Capacitor

@objc public class SignInWithOAuthOptions: SignInOptions {
    let customParameters: [String: String]
    let scopes: [String]

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.customParameters = SignInWithOAuthOptions.getCustomParametersFromCall(call)
        self.scopes = SignInWithOAuthOptions.getScopesFromCall(call)
        try super.init(call, config: config)
    }

    private static func getCustomParametersFromCall(_ call: CAPPluginCall) -> [String: String] {
        var customParameters: [String: String] = [:]
        for customParameter in call.getArray("customParameters", JSObject.self) ?? [] {
            guard let key = customParameter["key"] as? String, let value = customParameter["value"] as? String else {
                continue
            }
            customParameters[key] = value
        }
        return customParameters
    }

    private static func getScopesFromCall(_ call: CAPPluginCall) -> [String] {
        return call.getArray("scopes", String.self) ?? []
    }
}
