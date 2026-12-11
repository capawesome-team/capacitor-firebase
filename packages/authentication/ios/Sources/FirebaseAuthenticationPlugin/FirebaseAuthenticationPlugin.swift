import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
// swiftlint:disable type_body_length file_length
@objc(FirebaseAuthenticationPlugin)
public class FirebaseAuthenticationPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "FirebaseAuthenticationPlugin"
    public let jsName = "FirebaseAuthentication"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "applyActionCode", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "confirmPasswordReset", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "confirmVerificationCode", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "createUserWithEmailAndPassword", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "deleteUser", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "fetchSignInMethodsForEmail", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getCurrentUser", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getIdToken", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getIdTokenResult", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getPendingAuthResult", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getRedirectResult", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getTenantId", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "isSignInWithEmailLink", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithApple", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithEmailAndPassword", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithEmailLink", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithFacebook", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithGameCenter", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithGithub", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithGoogle", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithMicrosoft", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithOpenIdConnect", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithPhoneNumber", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithPlayGames", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithTwitter", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "linkWithYahoo", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "reload", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "revokeAccessToken", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "sendEmailVerification", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "sendPasswordResetEmail", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "sendSignInLinkToEmail", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "setLanguageCode", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "setPersistence", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "setTenantId", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInAnonymously", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithApple", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithCustomToken", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithEmailAndPassword", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithEmailLink", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithFacebook", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithGameCenter", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithGithub", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithGoogle", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithMicrosoft", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithPlayGames", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithTwitter", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithYahoo", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithOpenIdConnect", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signInWithPhoneNumber", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "signOut", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "unlink", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "updateEmail", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "updatePassword", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "updateProfile", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "useAppLanguage", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "useEmulator", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "verifyBeforeUpdateEmail", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "requestAppTrackingTransparencyPermission", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "checkAppTrackingTransparencyPermission", returnType: CAPPluginReturnPromise)
    ]
    public let tag = "FirebaseAuthentication"
    static let eventAuthStateChange = "authStateChange"
    static let eventIdTokenChange = "idTokenChange"
    static let eventPhoneCodeSent = "phoneCodeSent"
    static let eventPhoneVerificationFailed = "phoneVerificationFailed"
    private var config = FirebaseAuthenticationConfig()
    private var implementation: FirebaseAuthentication?

    deinit {
        NotificationCenter.default.removeObserver(self)
    }

    override public func load() {
        self.config = firebaseAuthenticationConfig()
        self.implementation = FirebaseAuthentication(plugin: self, config: config)
        NotificationCenter.default.addObserver(self, selector: #selector(self.didOpenUrl(notification:)), name: .capacitorOpenURL, object: nil)
    }

    @objc public func notifyAuthStateChangeListeners(_ event: AuthStateChangeEvent) {
        self.notifyListeners(Self.eventAuthStateChange, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyIdTokenChangeListeners(_ event: IdTokenChangeEvent) {
        self.notifyListeners(Self.eventIdTokenChange, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyPhoneCodeSentListeners(_ event: PhoneCodeSentEvent) {
        self.notifyListeners(Self.eventPhoneCodeSent, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyPhoneVerificationFailedListeners(_ event: PhoneVerificationFailedEvent) {
        self.notifyListeners(Self.eventPhoneVerificationFailed, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc func applyActionCode(_ call: CAPPluginCall) {
        do {
            let options = try ApplyActionCodeOptions(call)

            try implementation?.applyActionCode(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func checkAppTrackingTransparencyPermission(_ call: CAPPluginCall) {
        implementation?.checkAppTrackingTransparencyPermission(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func confirmPasswordReset(_ call: CAPPluginCall) {
        do {
            let options = try ConfirmPasswordResetOptions(call)

            try implementation?.confirmPasswordReset(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func confirmVerificationCode(_ call: CAPPluginCall) {
        do {
            let options = try ConfirmVerificationCodeOptions(call)

            implementation?.confirmVerificationCode(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func createUserWithEmailAndPassword(_ call: CAPPluginCall) {
        do {
            let options = try CreateUserWithEmailAndPasswordOptions(call, config: config)

            try implementation?.createUserWithEmailAndPassword(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func deleteUser(_ call: CAPPluginCall) {
        do {
            let options = DeleteUserOptions(call)

            try implementation?.deleteUser(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func fetchSignInMethodsForEmail(_ call: CAPPluginCall) {
        do {
            let options = try FetchSignInMethodsForEmailOptions(call)

            try implementation?.fetchSignInMethodsForEmail(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func getCurrentUser(_ call: CAPPluginCall) {
        do {
            let options = GetCurrentUserOptions(call)

            try implementation?.getCurrentUser(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func getIdToken(_ call: CAPPluginCall) {
        do {
            let options = GetIdTokenOptions(call)

            try implementation?.getIdToken(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func getIdTokenResult(_ call: CAPPluginCall) {
        do {
            let options = GetIdTokenResultOptions(call)

            try implementation?.getIdTokenResult(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func getPendingAuthResult(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func getRedirectResult(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func getTenantId(_ call: CAPPluginCall) {
        do {
            let options = GetTenantIdOptions(call)

            try implementation?.getTenantId(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func isSignInWithEmailLink(_ call: CAPPluginCall) {
        do {
            let options = try IsSignInWithEmailLinkOptions(call)

            implementation?.isSignInWithEmailLink(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithApple(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithApple(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithEmailAndPassword(_ call: CAPPluginCall) {
        do {
            let options = LinkWithEmailAndPasswordOptions(call)

            try implementation?.linkWithEmailAndPassword(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithEmailLink(_ call: CAPPluginCall) {
        do {
            let options = LinkWithEmailLinkOptions(call)

            try implementation?.linkWithEmailLink(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithFacebook(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithFacebookOptions(call, config: config)

            implementation?.linkWithFacebook(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithGameCenter(_ call: CAPPluginCall) {
        do {
            let options = try SignInOptions(call, config: config)

            implementation?.linkWithGameCenter(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithGithub(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithGithub(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithGoogle(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithGoogle(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithMicrosoft(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithMicrosoft(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithOpenIdConnect(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOpenIdConnectOptions(call, config: config)

            implementation?.linkWithOpenIdConnect(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithPhoneNumber(_ call: CAPPluginCall) {
        do {
            let options = try LinkWithPhoneNumberOptions(call, config: config)

            implementation?.linkWithPhoneNumber(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithPlayGames(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func linkWithTwitter(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithTwitter(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func linkWithYahoo(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.linkWithYahoo(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func reload(_ call: CAPPluginCall) {
        do {
            let options = ReloadOptions(call)

            try implementation?.reload(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func requestAppTrackingTransparencyPermission(_ call: CAPPluginCall) {
        implementation?.requestAppTrackingTransparencyPermission(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func revokeAccessToken(_ call: CAPPluginCall) {
        do {
            let options = try RevokeAccessTokenOptions(call)

            try implementation?.revokeAccessToken(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func sendEmailVerification(_ call: CAPPluginCall) {
        do {
            let options = SendEmailVerificationOptions(call)

            try implementation?.sendEmailVerification(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func sendPasswordResetEmail(_ call: CAPPluginCall) {
        do {
            let options = try SendPasswordResetEmailOptions(call)

            try implementation?.sendPasswordResetEmail(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func sendSignInLinkToEmail(_ call: CAPPluginCall) {
        do {
            let options = try SendSignInLinkToEmailOptions(call)

            try implementation?.sendSignInLinkToEmail(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func setLanguageCode(_ call: CAPPluginCall) {
        do {
            let options = SetLanguageCodeOptions(call)

            try implementation?.setLanguageCode(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func setPersistence(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func setTenantId(_ call: CAPPluginCall) {
        do {
            let options = try SetTenantIdOptions(call)

            try implementation?.setTenantId(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInAnonymously(_ call: CAPPluginCall) {
        do {
            let options = try SignInAnonymouslyOptions(call, config: config)

            try implementation?.signInAnonymously(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithApple(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithApple(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithCustomToken(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithCustomTokenOptions(call, config: config)

            try implementation?.signInWithCustomToken(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithEmailAndPassword(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithEmailAndPasswordOptions(call, config: config)

            try implementation?.signInWithEmailAndPassword(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithEmailLink(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithEmailLinkOptions(call, config: config)

            try implementation?.signInWithEmailLink(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithFacebook(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithFacebookOptions(call, config: config)

            implementation?.signInWithFacebook(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithGameCenter(_ call: CAPPluginCall) {
        do {
            let options = try SignInOptions(call, config: config)

            implementation?.signInWithGameCenter(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithGithub(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithGithub(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithGoogle(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithGoogle(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithMicrosoft(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithMicrosoft(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithOpenIdConnect(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOpenIdConnectOptions(call, config: config)

            implementation?.signInWithOpenIdConnect(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithPhoneNumber(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithPhoneNumberOptions(call, config: config)

            implementation?.signInWithPhoneNumber(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithPlayGames(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func signInWithTwitter(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithTwitter(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signInWithYahoo(_ call: CAPPluginCall) {
        do {
            let options = try SignInWithOAuthOptions(call, config: config)

            implementation?.signInWithYahoo(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func signOut(_ call: CAPPluginCall) {
        do {
            let options = SignOutOptions(call)

            try implementation?.signOut(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func unlink(_ call: CAPPluginCall) {
        do {
            let options = try UnlinkOptions(call)

            try implementation?.unlink(options, completion: { result, error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, result)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func updateEmail(_ call: CAPPluginCall) {
        do {
            let options = try UpdateEmailOptions(call)

            try implementation?.updateEmail(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func updatePassword(_ call: CAPPluginCall) {
        do {
            let options = try UpdatePasswordOptions(call)

            try implementation?.updatePassword(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func updateProfile(_ call: CAPPluginCall) {
        do {
            let options = UpdateProfileOptions(call)

            try implementation?.updateProfile(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func useAppLanguage(_ call: CAPPluginCall) {
        do {
            let options = UseAppLanguageOptions(call)

            try implementation?.useAppLanguage(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func useEmulator(_ call: CAPPluginCall) {
        do {
            let options = try UseEmulatorOptions(call)

            try implementation?.useEmulator(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc func verifyBeforeUpdateEmail(_ call: CAPPluginCall) {
        do {
            let options = try VerifyBeforeUpdateEmailOptions(call)

            try implementation?.verifyBeforeUpdateEmail(options, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call)
                }
            })
        } catch {
            rejectCall(call, error)
        }
    }

    @objc private func didOpenUrl(notification: NSNotification) {
        guard let object = notification.object as? [String: Any], let url = object["url"] as? URL else {
            return
        }
        implementation?.handleUrlOpened(url)
    }

    private func firebaseAuthenticationConfig() -> FirebaseAuthenticationConfig {
        var config = FirebaseAuthenticationConfig()

        config.skipNativeAuth = getConfig().getBoolean("skipNativeAuth", config.skipNativeAuth)
        if let providers = getConfig().getArray("providers") as? [String] {
            config.providers = providers
        }
        config.authDomain = getConfig().getString("authDomain")
        config.useAppCheckForGoogleSignIn = getConfig().getBoolean("useAppCheckForGoogleSignIn", config.useAppCheckForGoogleSignIn)

        return config
    }

    private func rejectCall(_ call: CAPPluginCall, _ error: Error) {
        let convertedError = FirebaseAuthenticationHelper.convertCanceledError(error)
        CAPLog.print("[", self.tag, "] ", convertedError)
        call.reject(convertedError.localizedDescription, FirebaseAuthenticationHelper.createErrorCode(error: convertedError))
    }

    private func rejectCallAsUnimplemented(_ call: CAPPluginCall) {
        call.unimplemented("This method is not implemented on this platform.")
    }

    private func resolveCall(_ call: CAPPluginCall) {
        call.resolve()
    }

    private func resolveCall(_ call: CAPPluginCall, _ result: Result?) {
        if let result = result?.toJSObject() as? JSObject {
            call.resolve(result)
        } else {
            call.resolve()
        }
    }
}
