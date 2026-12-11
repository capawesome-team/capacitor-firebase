import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth
#if RGCFA_INCLUDE_GOOGLE
import GoogleSignIn
#endif

class GoogleAuthProviderHandler: NSObject {
    var pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        super.init()
    }

    func signIn(_ options: SignInWithOAuthOptions, completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void) {
        DispatchQueue.main.async {
            #if RGCFA_INCLUDE_GOOGLE
            guard let clientId = FirebaseApp.app()?.options.clientID else {
                completion(nil, CustomError.clientIdMissing)
                return
            }
            let config = GIDConfiguration(clientID: clientId, serverClientID: clientId)
            GIDSignIn.sharedInstance.configuration = config
            guard let controller = self.pluginImplementation.getPlugin().bridge?.viewController else {
                completion(nil, CustomError.viewControllerMissing)
                return
            }

            GIDSignIn.sharedInstance.signIn(withPresenting: controller, hint: nil, additionalScopes: options.scopes) { result, error in
                if let error = error {
                    let convertedError = (error as? GIDSignInError)?.code == .canceled ? CustomError.signInCanceled : error
                    completion(nil, convertedError)
                    return
                }

                guard let user = result?.user,
                      let idToken = user.idToken?.tokenString
                else {
                    completion(nil, CustomError.googleIdTokenMissing)
                    return
                }
                let accessToken = user.accessToken.tokenString
                let credential = GoogleAuthProvider.credential(withIDToken: idToken, accessToken: accessToken)
                let signInResult = SignInResult(credential: credential)
                signInResult.idToken = idToken
                signInResult.accessToken = accessToken
                signInResult.serverAuthCode = result?.serverAuthCode
                completion(signInResult, nil)
            }
            #else
            completion(nil, CustomError.googleSdkNotIncluded)
            #endif
        }
    }

    func signOut() {
        #if RGCFA_INCLUDE_GOOGLE
        GIDSignIn.sharedInstance.signOut()
        #endif
    }

    func configureAppCheck() {
        #if RGCFA_INCLUDE_GOOGLE
        guard Bundle.main.object(forInfoDictionaryKey: "GIDClientID") != nil else {
            CAPLog.print("[FirebaseAuthentication] App Check for Google Sign-In requires the `GIDClientID` key in the Info.plist.")
            return
        }
        #if targetEnvironment(simulator)
        if let apiKey = FirebaseApp.app()?.options.apiKey {
            GIDSignIn.sharedInstance.configureDebugProvider(withAPIKey: apiKey, completion: nil)
        }
        #endif
        // On a simulator, this prepares the debug provider that was set above.
        GIDSignIn.sharedInstance.configure { error in
            guard let error = error else { return }
            CAPLog.print("[FirebaseAuthentication] Failed to configure App Check for Google Sign-In: \(error.localizedDescription)")
        }
        #endif
    }
}
