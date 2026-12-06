import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth
import AuthenticationServices
import GameKit

class GameCenterAuthProviderHandler: NSObject {
    let errorGetCredentialFailed = "getCredential failed."
    private var pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        super.init()
    }

    func signIn(call: CAPPluginCall) {
        startSignInWithGameCenterFlow(call, isLink: false)
    }

    func link(call: CAPPluginCall) {
        guard Auth.auth().currentUser != nil else {
            pluginImplementation.handleFailedLink(call, message: nil, error: CustomError.noUserSignedIn)
            return
        }
        startSignInWithGameCenterFlow(call, isLink: true)
    }

    func startSignInWithGameCenterFlow(_ call: CAPPluginCall, isLink: Bool) {
        GKLocalPlayer.local.authenticateHandler = { viewController, error in
            if let viewController = viewController {
                DispatchQueue.main.async {
                    self.pluginImplementation.getPlugin().bridge?.viewController?.present(viewController, animated: true, completion: nil)
                }
                return
            }
            if let error = error {
                let convertedError = (error as? GKError)?.code == .cancelled ? CustomError.signInCanceled : error
                if isLink {
                    self.pluginImplementation.handleFailedLink(call, message: nil, error: convertedError)
                } else {
                    self.pluginImplementation.handleFailedSignIn(call, message: nil, error: convertedError)
                }
                return
            }
            GameCenterAuthProvider.getCredential { (credential, error) in
                if error != nil {
                    if isLink {
                        self.pluginImplementation.handleFailedLink(call, message: nil, error: error)
                    } else {
                        self.pluginImplementation.handleFailedSignIn(call, message: nil, error: error)
                    }
                    return
                }
                guard let credential = credential else {
                    if isLink {
                        self.pluginImplementation.handleFailedLink(call, message: self.errorGetCredentialFailed, error: nil)
                    } else {
                        self.pluginImplementation.handleFailedSignIn(call, message: self.errorGetCredentialFailed, error: nil)
                    }
                    return
                }
                if isLink == true {
                    self.pluginImplementation.handleSuccessfulLink(call, credential: credential, idToken: nil, nonce: nil,
                                                                   accessToken: nil, serverAuthCode: nil, displayName: nil, authorizationCode: nil)
                } else {
                    // This credential has no tokens an app could use, so `skipNativeAuth` does not apply.
                    self.pluginImplementation.signInOnNativeLayer(call, credential: credential, idToken: nil, nonce: nil,
                                                                  accessToken: nil, displayName: nil, authorizationCode: nil, serverAuthCode: nil)
                }
            }
        }
    }
}
