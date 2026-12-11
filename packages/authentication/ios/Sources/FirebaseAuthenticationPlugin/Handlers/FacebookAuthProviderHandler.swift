import Foundation
import CryptoKit
import Capacitor
import FirebaseAuth
#if RGCFA_INCLUDE_FACEBOOK
import FBSDKLoginKit
#endif

class FacebookAuthProviderHandler: NSObject {
    private var pluginImplementation: FirebaseAuthentication
    #if RGCFA_INCLUDE_FACEBOOK
    private var loginManager: LoginManager
    #endif

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        #if RGCFA_INCLUDE_FACEBOOK
        loginManager = LoginManager()
        #endif
        super.init()
    }

    func signIn(_ options: SignInWithFacebookOptions, completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void) {
        DispatchQueue.main.async {
            #if RGCFA_INCLUDE_FACEBOOK
            let viewController = self.pluginImplementation.getPlugin().bridge?.viewController
            let permissions = ["email", "public_profile"] + options.scopes

            if options.useLimitedLogin {
                let nonce = self.randomNonceString()
                let configuration = LoginConfiguration(
                    permissions: permissions,
                    tracking: .limited,
                    nonce: self.sha256(nonce)
                )
                self.loginManager.logIn(viewController: viewController, configuration: configuration) { result in
                    switch result {
                    case .cancelled:
                        completion(nil, CustomError.signInCanceled)
                    case .failed(let error):
                        completion(nil, error)
                    case .success:
                        guard let idTokenString = AuthenticationToken.current?.tokenString else {
                            completion(nil, CustomError.facebookTokenMissing)
                            return
                        }

                        let credential = OAuthProvider.credential(providerID: .facebook, idToken: idTokenString, rawNonce: nonce)
                        let signInResult = SignInResult(credential: credential)
                        signInResult.idToken = idTokenString
                        signInResult.nonce = nonce
                        completion(signInResult, nil)
                    }
                }
            } else {
                self.loginManager.logIn(permissions: permissions, from: viewController) { result, error in
                    if let error = error {
                        completion(nil, error)
                        return
                    }

                    if result?.isCancelled == true {
                        completion(nil, CustomError.signInCanceled)
                        return
                    }
                    guard let accessToken = result?.token else {
                        completion(nil, CustomError.facebookTokenMissing)
                        return
                    }

                    let accessTokenString = accessToken.tokenString
                    let credential = FacebookAuthProvider.credential(withAccessToken: accessTokenString)
                    let signInResult = SignInResult(credential: credential)
                    signInResult.accessToken = accessTokenString
                    completion(signInResult, nil)
                }
            }
            #else
            completion(nil, CustomError.facebookSdkNotIncluded)
            #endif
        }
    }

    func signOut() {
        #if RGCFA_INCLUDE_FACEBOOK
        loginManager.logOut()
        #endif
    }

    private func randomNonceString(length: Int = 32) -> String {
        precondition(length > 0)
        var randomBytes = [UInt8](repeating: 0, count: length)
        let errorCode = SecRandomCopyBytes(kSecRandomDefault, randomBytes.count, &randomBytes)
        if errorCode != errSecSuccess {
            fatalError(
                "Unable to generate nonce. SecRandomCopyBytes failed with OSStatus \(errorCode)"
            )
        }

        let charset: [Character] =
            Array("0123456789ABCDEFGHIJKLMNOPQRSTUVXYZabcdefghijklmnopqrstuvwxyz-._")

        let nonce = randomBytes.map { byte in
            charset[Int(byte) % charset.count]
        }

        return String(nonce)
    }

    @available(iOS 13, *)
    private func sha256(_ input: String) -> String {
        let inputData = Data(input.utf8)
        let hashedData = SHA256.hash(data: inputData)
        let hashString = hashedData.compactMap {
            String(format: "%02x", $0)
        }.joined()

        return hashString
    }
}
