import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth
#if RGCFA_INCLUDE_GOOGLE
import GoogleSignIn
#endif

class GoogleAuthProviderHandler: NSObject {
    let errorClientIdMissing = "clientID is missing. Make sure your GoogleService-Info.plist contains a CLIENT_ID."
    let errorIdTokenMissing = "Google Sign-In result does not contain an ID token."
    let errorSdkNotIncluded = "The Google Sign-In SDK is not included in this build. Add the required Swift package trait."
    let errorViewControllerMissing = "No view controller available to present the sign-in flow."
    var pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        super.init()
    }

    func signIn(call: CAPPluginCall) {
        startSignInWithGoogleFlow(call, isLink: false)
    }

    func link(call: CAPPluginCall) {
        guard Auth.auth().currentUser != nil else {
            pluginImplementation.handleFailedLink(call, message: pluginImplementation.getPlugin().errorNoUserSignedIn, error: nil)
            return
        }
        startSignInWithGoogleFlow(call, isLink: true)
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

    private func handleFailed(_ call: CAPPluginCall, isLink: Bool, message: String?, error: Error?) {
        if isLink {
            pluginImplementation.handleFailedLink(call, message: message, error: error)
        } else {
            pluginImplementation.handleFailedSignIn(call, message: message, error: error)
        }
    }

    private func startSignInWithGoogleFlow(_ call: CAPPluginCall, isLink: Bool) {
        #if RGCFA_INCLUDE_GOOGLE
        guard let clientId = FirebaseApp.app()?.options.clientID else {
            handleFailed(call, isLink: isLink, message: errorClientIdMissing, error: nil)
            return
        }
        let config = GIDConfiguration(clientID: clientId, serverClientID: clientId)
        GIDSignIn.sharedInstance.configuration = config
        guard let controller = self.pluginImplementation.getPlugin().bridge?.viewController else {
            handleFailed(call, isLink: isLink, message: errorViewControllerMissing, error: nil)
            return
        }
        let scopes = call.getArray("scopes", String.self) ?? []

        DispatchQueue.main.async {
            GIDSignIn.sharedInstance.signIn(withPresenting: controller, hint: nil, additionalScopes: scopes) { result, error in
                if let error = error {
                    let convertedError = (error as? GIDSignInError)?.code == .canceled ? CustomError.signInCanceled : error
                    self.handleFailed(call, isLink: isLink, message: nil, error: convertedError)
                    return
                }

                guard let user = result?.user,
                      let idToken = user.idToken?.tokenString
                else {
                    self.handleFailed(call, isLink: isLink, message: self.errorIdTokenMissing, error: nil)
                    return
                }
                let accessToken = user.accessToken.tokenString
                let serverAuthCode = result?.serverAuthCode
                let credential = GoogleAuthProvider.credential(withIDToken: idToken, accessToken: accessToken)
                if isLink == true {
                    self.pluginImplementation.handleSuccessfulLink(call, credential: credential, idToken: idToken, nonce: nil,
                                                                   accessToken: accessToken, serverAuthCode: serverAuthCode, displayName: nil, authorizationCode: nil)
                } else {
                    self.pluginImplementation.handleSuccessfulSignIn(call, credential: credential, idToken: idToken, nonce: nil,
                                                                     accessToken: accessToken, displayName: nil, authorizationCode: nil, serverAuthCode: serverAuthCode)
                }
            }
        }
        #else
        handleFailed(call, isLink: isLink, message: errorSdkNotIncluded, error: nil)
        #endif
    }
}
