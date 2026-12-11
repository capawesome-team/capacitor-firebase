import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth
import AuthenticationServices
import GameKit

class GameCenterAuthProviderHandler: NSObject {
    private var pendingCompletion: ((_ result: SignInResult?, _ error: Error?) -> Void)?
    private var pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        super.init()
    }

    func signIn(completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void) {
        DispatchQueue.main.async {
            self.takePendingCompletion()?(nil, CustomError.signInReplaced)
            self.pendingCompletion = completion
            self.startSignInWithGameCenterFlow()
        }
    }

    private func startSignInWithGameCenterFlow() {
        GKLocalPlayer.local.authenticateHandler = { viewController, error in
            // ALWAYS on the main queue, where `pendingCompletion` is read and written.
            DispatchQueue.main.async {
                if let viewController = viewController {
                    self.pluginImplementation.getPlugin().bridge?.viewController?.present(viewController, animated: true, completion: nil)
                    return
                }
                if let error = error {
                    let convertedError = (error as? GKError)?.code == .cancelled ? CustomError.signInCanceled : error
                    self.takePendingCompletion()?(nil, convertedError)
                    return
                }
                GameCenterAuthProvider.getCredential { (credential, error) in
                    // ALWAYS on the main queue again. The SDK calls this from a GameKit callback.
                    DispatchQueue.main.async {
                        if let error = error {
                            self.takePendingCompletion()?(nil, error)
                            return
                        }
                        guard let credential = credential else {
                            self.takePendingCompletion()?(nil, CustomError.getCredentialFailed)
                            return
                        }
                        self.takePendingCompletion()?(SignInResult(credential: credential), nil)
                    }
                }
            }
        }
    }

    private func takePendingCompletion() -> ((_ result: SignInResult?, _ error: Error?) -> Void)? {
        let completion = pendingCompletion
        pendingCompletion = nil
        return completion
    }
}
