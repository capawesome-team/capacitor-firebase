import Foundation
import FirebaseAuth
import Capacitor

@objc public class SignInResult: NSObject, Result {
    var accessToken: String?
    private(set) var additionalUserInfo: AdditionalUserInfo?
    var authorizationCode: String?
    private(set) var credential: AuthCredential?
    var displayName: String?
    var idToken: String?
    var nonce: String?
    var serverAuthCode: String?
    private(set) var user: User?

    init(credential: AuthCredential) {
        self.credential = credential
    }

    init(user: User?, credential: AuthCredential?, additionalUserInfo: AdditionalUserInfo?) {
        self.user = user
        self.credential = credential
        self.additionalUserInfo = additionalUserInfo
    }

    func setAuthResult(_ authResult: AuthDataResult) {
        self.user = authResult.user
        self.credential = authResult.credential
        self.additionalUserInfo = authResult.additionalUserInfo
    }

    @objc public func toJSObject() -> AnyObject {
        return FirebaseAuthenticationHelper.createSignInResult(credential: credential, user: user, idToken: idToken, nonce: nonce,
                                                               accessToken: accessToken, serverAuthCode: serverAuthCode,
                                                               additionalUserInfo: additionalUserInfo, displayName: displayName,
                                                               authorizationCode: authorizationCode) as AnyObject
    }
}
