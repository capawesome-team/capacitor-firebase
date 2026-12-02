import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth

class PhoneAuthProviderHandler: NSObject {
    private let pluginImplementation: FirebaseAuthentication
    private var signInOnConfirm = true
    private var skipNativeAuthOnConfirm = false

    init(_ pluginImplementation: FirebaseAuthentication) {
        self.pluginImplementation = pluginImplementation
        super.init()
    }

    func confirmVerificationCode(
        _ options: ConfirmVerificationCodeOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        let credential = PhoneAuthProvider.provider().credential(
            withVerificationID: options.verificationId,
            verificationCode: options.verificationCode
        )
        if self.signInOnConfirm {
            pluginImplementation.signInWithCredential(SignInOptions(skipNativeAuth: skipNativeAuthOnConfirm), credential: credential, completion: completion)
        } else {
            pluginImplementation.linkWithCredential(credential: credential, completion: completion)
        }
    }

    func link(_ options: LinkWithPhoneNumberOptions) {
        signInOnConfirm = false
        verifyPhoneNumber(options)
    }

    func signIn(_ options: SignInWithPhoneNumberOptions) {
        signInOnConfirm = true
        skipNativeAuthOnConfirm = options.getSkipNativeAuth()
        verifyPhoneNumber(options)
    }

    private func notifyPhoneVerificationFailedListeners(_ error: Error) {
        CAPLog.print("[", pluginImplementation.getPlugin().tag, "] ", error)
        pluginImplementation.getPlugin().notifyPhoneVerificationFailedListeners(PhoneVerificationFailedEvent(error: error))
    }

    private func verifyPhoneNumber(_ options: SignInWithPhoneNumberOptions) {
        PhoneAuthProvider.provider()
            .verifyPhoneNumber(options.phoneNumber, uiDelegate: nil) { verificationID, error in
                if let error = error {
                    self.notifyPhoneVerificationFailedListeners(error)
                } else {
                    self.pluginImplementation.getPlugin().notifyPhoneCodeSentListeners(PhoneCodeSentEvent(verificationId: verificationID ?? ""))
                }
            }
    }

}
