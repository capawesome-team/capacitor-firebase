import Foundation
import FirebaseCore
import FirebaseAuth

class OAuthProviderHandler: NSObject {
    func signIn(_ providerId: String, options: SignInWithOAuthOptions, completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void) {
        DispatchQueue.main.async {
            let provider = OAuthProvider(providerID: providerId)
            provider.customParameters = options.customParameters
            provider.scopes = options.scopes
            provider.getCredentialWith(nil) { credential, error in
                // ALWAYS keep the provider alive until this completion runs.
                // The SDK holds it only weakly at first and never calls back when it is gone.
                withExtendedLifetime(provider) {}
                if let error = error {
                    completion(nil, error)
                    return
                }
                guard let credential = credential else {
                    completion(nil, CustomError.getCredentialFailed)
                    return
                }
                completion(SignInResult(credential: credential), nil)
            }
        }
    }
}
