import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth

class OAuthProviderHandler: NSObject {
    var pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
    }

    func signIn(call: CAPPluginCall, providerId: String) {
        let provider = OAuthProvider(providerID: providerId)
        self.applySignInOptions(call: call, provider: provider)
        DispatchQueue.main.async {
            self.startSignInFlow(call, provider: provider)
        }
    }

    func link(call: CAPPluginCall, providerId: String) {
        guard Auth.auth().currentUser != nil else {
            pluginImplementation.handleFailedLink(call, message: nil, error: CustomError.noUserSignedIn)
            return
        }
        let provider = OAuthProvider(providerID: providerId)
        self.applySignInOptions(call: call, provider: provider)
        DispatchQueue.main.async {
            self.startLinkFlow(call, provider: provider)
        }
    }

    private func applySignInOptions(call: CAPPluginCall, provider: OAuthProvider) {
        let customParameters = call.getArray("customParameters", JSObject.self) ?? []
        for (_, customParameter) in customParameters.enumerated() {
            guard let key = customParameter["key"] as? String else {
                continue
            }
            guard let value = customParameter["value"] as? String else {
                continue
            }
            if provider.customParameters == nil {
                provider.customParameters = [:]
            }
            provider.customParameters?[key] = value
        }

        let scopes = call.getArray("scopes", String.self) ?? []
        provider.scopes = scopes
    }

    private func startSignInFlow(_ call: CAPPluginCall, provider: OAuthProvider) {
        provider.getCredentialWith(nil) { credential, error in
            // ALWAYS keep the provider alive until this completion runs. The SDK holds it only weakly at first and never calls back when it is gone.
            withExtendedLifetime(provider) {}
            if let error = error {
                self.pluginImplementation.handleFailedSignIn(call, message: nil, error: error)
                return
            }
            if let credential = credential {
                // This credential has no tokens an app could use, so `skipNativeAuth` does not apply.
                self.pluginImplementation.signInOnNativeLayer(call, credential: credential, idToken: nil, nonce: nil,
                                                              accessToken: nil, displayName: nil, authorizationCode: nil, serverAuthCode: nil)
            }
        }
    }

    private func startLinkFlow(_ call: CAPPluginCall, provider: OAuthProvider) {
        provider.getCredentialWith(nil) { credential, error in
            // ALWAYS keep the provider alive until this completion runs. The SDK holds it only weakly at first and never calls back when it is gone.
            withExtendedLifetime(provider) {}
            if let error = error {
                self.pluginImplementation.handleFailedLink(call, message: nil, error: error)
                return
            }
            if let credential = credential {
                self.pluginImplementation.handleSuccessfulLink(call, credential: credential, idToken: nil, nonce: nil,
                                                               accessToken: nil, serverAuthCode: nil, displayName: nil, authorizationCode: nil)
            }
        }
    }
}
