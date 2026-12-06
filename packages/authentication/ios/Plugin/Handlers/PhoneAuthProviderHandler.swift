import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth

class PhoneAuthProviderHandler: NSObject {
    private let config: FirebaseAuthenticationConfig
    /// The options of the call that started each verification. Only read and written on the main queue.
    private var phoneNumberOptionsByVerificationId: [String: SignInWithPhoneNumberOptions] = [:]
    private let pluginImplementation: FirebaseAuthentication

    init(_ pluginImplementation: FirebaseAuthentication, config: FirebaseAuthenticationConfig) {
        self.pluginImplementation = pluginImplementation
        self.config = config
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
        // ALWAYS on the main queue, where the SDK callback writes `phoneNumberOptionsByVerificationId`.
        DispatchQueue.main.async {
            let phoneNumberOptions = self.phoneNumberOptionsByVerificationId[options.verificationId]
            if phoneNumberOptions is LinkWithPhoneNumberOptions {
                self.pluginImplementation.link(with: SignInResult(credential: credential), completion: completion)
            } else {
                // An unknown verification, for example after an app restart, signs in with the `skipNativeAuth` configuration option.
                let signInOptions = phoneNumberOptions ?? SignInOptions(skipNativeAuth: self.config.skipNativeAuth)
                self.pluginImplementation.completeSignIn(signInOptions, result: SignInResult(credential: credential), completion: completion)
            }
        }
    }

    func link(_ options: LinkWithPhoneNumberOptions) {
        verifyPhoneNumber(options)
    }

    func signIn(_ options: SignInWithPhoneNumberOptions) {
        verifyPhoneNumber(options)
    }

    private func notifyPhoneVerificationFailedListeners(_ error: Error) {
        let convertedError = FirebaseAuthenticationHelper.convertCanceledError(error)
        CAPLog.print("[", pluginImplementation.getPlugin().tag, "] ", convertedError)
        pluginImplementation.getPlugin().notifyPhoneVerificationFailedListeners(PhoneVerificationFailedEvent(error: convertedError))
    }

    private func verifyPhoneNumber(_ options: SignInWithPhoneNumberOptions) {
        PhoneAuthProvider.provider()
            .verifyPhoneNumber(options.phoneNumber, uiDelegate: nil) { verificationId, error in
                if let error = error {
                    self.notifyPhoneVerificationFailedListeners(error)
                } else {
                    let verificationId = verificationId ?? ""
                    self.phoneNumberOptionsByVerificationId[verificationId] = options
                    self.pluginImplementation.getPlugin().notifyPhoneCodeSentListeners(PhoneCodeSentEvent(verificationId: verificationId))
                }
            }
    }

}
