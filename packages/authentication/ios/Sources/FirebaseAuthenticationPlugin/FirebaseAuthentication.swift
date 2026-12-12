import Foundation
import Capacitor
import FirebaseCore
import FirebaseAuth
import AppTrackingTransparency

// swiftlint:disable type_body_length
@objc public class FirebaseAuthentication: NSObject {
    private var appleAuthProviderHandler: AppleAuthProviderHandler?
    private let config: FirebaseAuthenticationConfig
    private var facebookAuthProviderHandler: FacebookAuthProviderHandler?
    private var gameCenterAuthProviderHandler: GameCenterAuthProviderHandler?
    private var googleAuthProviderHandler: GoogleAuthProviderHandler?
    private var oAuthProviderHandler: OAuthProviderHandler?
    private var phoneAuthProviderHandler: PhoneAuthProviderHandler?
    private let plugin: FirebaseAuthenticationPlugin

    init(plugin: FirebaseAuthenticationPlugin, config: FirebaseAuthenticationConfig) {
        self.plugin = plugin
        self.config = config
        super.init()
        // The App Check plugin must set its provider factory before Firebase is configured.
        let installProviderFactory = NSSelectorFromString("installProviderFactory")
        if let appCheckPlugin = NSClassFromString("FirebaseAppCheckPlugin") as? NSObject.Type, appCheckPlugin.responds(to: installProviderFactory) {
            appCheckPlugin.perform(installProviderFactory)
        }
        if FirebaseApp.app() == nil {
            guard FirebaseOptions.defaultOptions() != nil else {
                CAPLog.print("[FirebaseAuthentication] Firebase was not configured: GoogleService-Info.plist is missing from the app bundle.")
                return
            }
            FirebaseApp.configure()
        }
        self.initAuthProviderHandlers(config: config)
        _ = Auth.auth().addStateDidChangeListener {_, _ in
            self.handleAuthStateChange()
        }
        _ = Auth.auth().addIDTokenDidChangeListener {_, _ in
            self.handleIdTokenChange()
        }
        if let authDomain = config.authDomain, !authDomain.isEmpty {
            Auth.auth().customAuthDomain = authDomain
        }
    }

    @objc public func applyActionCode(_ options: ApplyActionCodeOptions, completion: @escaping (Error?) -> Void) throws {
        let oobCode = options.oobCode

        let auth = try getAuthInstance(appName: options.appName)
        return auth.applyActionCode(oobCode, completion: { error in
            completion(error)
        })
    }

    @objc public func checkAppTrackingTransparencyPermission(completion: @escaping (Result?, Error?) -> Void) {
        completion(CheckAppTrackingTransparencyPermissionResult(ATTrackingManager.trackingAuthorizationStatus), nil)
    }

    @objc public func confirmPasswordReset(_ options: ConfirmPasswordResetOptions, completion: @escaping (Error?) -> Void) throws {
        let oobCode = options.oobCode
        let newPassword = options.newPassword

        let auth = try getAuthInstance(appName: options.appName)
        return auth.confirmPasswordReset(withCode: oobCode, newPassword: newPassword, completion: { error in
            completion(error)
        })
    }

    @objc public func confirmVerificationCode(
        _ options: ConfirmVerificationCodeOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let phoneAuthProviderHandler = self.phoneAuthProviderHandler else {
            completion(nil, CustomError.phoneProviderNotEnabled)
            return
        }
        phoneAuthProviderHandler.confirmVerificationCode(options, completion: completion)
    }

    @objc public func createUserWithEmailAndPassword(_ options: CreateUserWithEmailAndPasswordOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let email = options.email
        let password = options.password

        let auth = try getAuthInstance(appName: options.appName)
        return auth.createUser(withEmail: email, password: password) { _, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let user = auth.currentUser
            let result = SignInResult(user: user, credential: nil, additionalUserInfo: nil)
            completion(result, nil)
        }
    }

    @objc public func deleteUser(_ options: DeleteUserOptions, completion: @escaping (Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }
        user.delete { error in
            completion(error)
        }
    }

    @objc public func fetchSignInMethodsForEmail(_ options: FetchSignInMethodsForEmailOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let email = options.email

        let auth = try getAuthInstance(appName: options.appName)
        auth.fetchSignInMethods(forEmail: email) { signInMethods, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = FetchSignInMethodsForEmailResult(signInMethods ?? [])
            completion(result, nil)
        }
    }

    @objc public func getCurrentUser(_ options: GetCurrentUserOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        let user = auth.currentUser
        let result = GetCurrentUserResult(user: user)
        completion(result, nil)
    }

    @objc public func getIdToken(_ options: GetIdTokenOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let forceRefresh = options.forceRefresh

        let auth = try getAuthInstance(appName: options.appName)
        getIdToken(auth, forceRefresh: forceRefresh, completion: completion)
    }

    @objc public func getIdTokenResult(_ options: GetIdTokenResultOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let forceRefresh = options.forceRefresh

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            let error = CustomError.noUserSignedIn
            completion(nil, error)
            return
        }
        user.getIDTokenResult(forcingRefresh: forceRefresh) { tokenResult, error in
            if let error = error {
                CAPLog.print("[", self.plugin.tag, "] ", error)
                completion(nil, error)
                return
            }
            let idTokenResult = GetIdTokenResultResult(tokenResult: tokenResult)
            completion(idTokenResult, nil)
        }
    }

    @objc public func getTenantId(_ options: GetTenantIdOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        let tenantId = auth.tenantID
        let result = GetTenantIdResult(tenantId: tenantId)
        completion(result, nil)
    }

    @objc public func handleUrlOpened(_ url: URL) {
        guard FirebaseApp.app() != nil else {
            return
        }
        // Firebase does not see URLs that reach the SwiftUI `.onOpenURL` of the app.
        _ = Auth.auth().canHandle(url)
    }

    @objc public func isSignInWithEmailLink(_ options: IsSignInWithEmailLinkOptions, completion: @escaping (Result?, Error?) -> Void) {
        let emailLink = options.emailLink

        let isSignInWithEmailLink = Auth.auth().isSignIn(withEmailLink: emailLink)
        let result = IsSignInWithEmailLinkResult(isSignInWithEmailLink: isSignInWithEmailLink)
        completion(result, nil)
    }

    @objc public func linkWithApple(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let appleAuthProviderHandler = self.appleAuthProviderHandler else {
            completion(nil, CustomError.appleProviderNotEnabled)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        appleAuthProviderHandler.signIn(completion: createLinkCompletion(completion))
    }

    @objc public func linkWithEmailAndPassword(_ options: LinkWithEmailAndPasswordOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }

        let email = options.email
        let password = options.password

        let credential = EmailAuthProvider.credential(withEmail: email, password: password)

        user.link(with: credential) { authResult, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = SignInResult(user: authResult?.user, credential: authResult?.credential, additionalUserInfo: authResult?.additionalUserInfo)
            completion(result, nil)
        }
    }

    @objc public func linkWithEmailLink(_ options: LinkWithEmailLinkOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }

        let email = options.email
        let emailLink = options.emailLink

        // The Firebase SDK terminates the app for a link that is no sign-in link.
        guard auth.isSignIn(withEmailLink: emailLink) else {
            completion(nil, CustomError.emailLinkInvalid)
            return
        }

        let credential = EmailAuthProvider.credential(withEmail: email, link: emailLink)

        user.link(with: credential) { authResult, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = SignInResult(user: authResult?.user, credential: authResult?.credential, additionalUserInfo: authResult?.additionalUserInfo)
            completion(result, nil)
        }
    }

    @objc public func linkWithFacebook(
        _ options: SignInWithFacebookOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let facebookAuthProviderHandler = self.facebookAuthProviderHandler else {
            completion(nil, CustomError.facebookProviderNotEnabled)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        facebookAuthProviderHandler.signIn(options, completion: createLinkCompletion(completion))
    }

    @objc public func linkWithGameCenter(
        _ options: SignInOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let gameCenterAuthProviderHandler = self.gameCenterAuthProviderHandler else {
            completion(nil, CustomError.gameCenterProviderNotEnabled)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        gameCenterAuthProviderHandler.signIn(completion: createLinkCompletion(completion))
    }

    @objc public func linkWithGithub(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        linkWithOAuthProvider(ProviderId.gitHub, options: options, completion: completion)
    }

    @objc public func linkWithGoogle(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let googleAuthProviderHandler = self.googleAuthProviderHandler else {
            completion(nil, CustomError.googleProviderNotEnabled)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        googleAuthProviderHandler.signIn(options, completion: createLinkCompletion(completion))
    }

    @objc public func linkWithMicrosoft(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        linkWithOAuthProvider(ProviderId.microsoft, options: options, completion: completion)
    }

    @objc public func linkWithOpenIdConnect(
        _ options: SignInWithOpenIdConnectOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        linkWithOAuthProvider(options.providerId, options: options, completion: completion)
    }

    @objc public func linkWithPhoneNumber(_ options: LinkWithPhoneNumberOptions, completion: @escaping (_ error: Error?) -> Void) {
        guard let phoneAuthProviderHandler = self.phoneAuthProviderHandler else {
            completion(CustomError.phoneProviderNotEnabled)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(CustomError.noUserSignedIn)
            return
        }
        phoneAuthProviderHandler.link(options)
        completion(nil)
    }

    @objc public func linkWithTwitter(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        linkWithOAuthProvider(ProviderId.twitter, options: options, completion: completion)
    }

    @objc public func linkWithYahoo(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        linkWithOAuthProvider(ProviderId.yahoo, options: options, completion: completion)
    }

    @objc public func reload(_ options: ReloadOptions, completion: @escaping (Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }
        user.reload { error in
            completion(error)
        }
    }

    @objc public func requestAppTrackingTransparencyPermission(completion: @escaping (Result?, Error?) -> Void) {
        guard Bundle.main.object(forInfoDictionaryKey: "NSUserTrackingUsageDescription") != nil else {
            completion(nil, CustomError.trackingUsageDescriptionMissing)
            return
        }
        ATTrackingManager.requestTrackingAuthorization { result in
            completion(CheckAppTrackingTransparencyPermissionResult(result), nil)
        }
    }

    @objc public func revokeAccessToken(_ options: RevokeAccessTokenOptions, completion: @escaping (Error?) -> Void) throws {
        let token = options.token

        let auth = try getAuthInstance(appName: options.appName)
        // Without a signed-in user, the Firebase SDK never calls the completion handler.
        guard auth.currentUser != nil else {
            completion(CustomError.noUserSignedIn)
            return
        }
        auth.revokeToken(withAuthorizationCode: token) { error in
            completion(error)
        }
    }

    @objc public func sendEmailVerification(_ options: SendEmailVerificationOptions, completion: @escaping (Error?) -> Void) throws {
        let actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.actionCodeSettings)

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }

        let completion: (Error?) -> Void = { error in
            completion(error)
        }
        if let actionCodeSettings = actionCodeSettings {
            user.sendEmailVerification(with: actionCodeSettings, completion: completion)
        } else {
            user.sendEmailVerification(completion: completion)
        }
    }

    @objc public func sendPasswordResetEmail(_ options: SendPasswordResetEmailOptions, completion: @escaping (Error?) -> Void) throws {
        let email = options.email
        let actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.actionCodeSettings)

        let completion: (Error?) -> Void = { error in
            completion(error)
        }
        let auth = try getAuthInstance(appName: options.appName)
        if let actionCodeSettings = actionCodeSettings {
            auth.sendPasswordReset(withEmail: email, actionCodeSettings: actionCodeSettings, completion: completion)
        } else {
            auth.sendPasswordReset(withEmail: email, completion: completion)
        }
    }

    @objc public func sendSignInLinkToEmail(_ options: SendSignInLinkToEmailOptions, completion: @escaping (Error?) -> Void) throws {
        let email = options.email
        guard let actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.actionCodeSettings) else {
            completion(CustomError.actionCodeSettingsMissing)
            return
        }

        let auth = try getAuthInstance(appName: options.appName)
        // The Firebase SDK terminates the app if the link is not handled in the app.
        guard actionCodeSettings.handleCodeInApp else {
            completion(CustomError.handleCodeInAppRequired)
            return
        }
        return auth.sendSignInLink(toEmail: email, actionCodeSettings: actionCodeSettings) { error in
            completion(error)
        }
    }

    @objc public func setLanguageCode(_ options: SetLanguageCodeOptions, completion: @escaping (Error?) -> Void) throws {
        let languageCode = options.languageCode

        let auth = try getAuthInstance(appName: options.appName)
        auth.languageCode = languageCode
        completion(nil)
    }

    @objc public func setTenantId(_ options: SetTenantIdOptions, completion: @escaping (Error?) -> Void) throws {
        let tenantId = options.tenantId

        let auth = try getAuthInstance(appName: options.appName)
        auth.tenantID = tenantId
        completion(nil)
    }

    @objc public func signInAnonymously(_ options: SignInAnonymouslyOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let skipNativeAuth = options.getSkipNativeAuth()
        if skipNativeAuth == true {
            completion(nil, CustomError.signInAnonymouslySkipNativeAuth)
            return
        }
        let auth = try getAuthInstance(appName: options.appName)
        auth.signInAnonymously { authResult, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = SignInResult(user: authResult?.user, credential: authResult?.credential, additionalUserInfo: authResult?.additionalUserInfo)
            completion(result, nil)
        }
    }

    @objc public func signInWithApple(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let appleAuthProviderHandler = self.appleAuthProviderHandler else {
            completion(nil, CustomError.appleProviderNotEnabled)
            return
        }
        appleAuthProviderHandler.signIn(completion: createCompleteSignInCompletion(options, completion: completion))
    }

    @objc public func signInWithCustomToken(_ options: SignInWithCustomTokenOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let skipNativeAuth = options.getSkipNativeAuth()
        if skipNativeAuth == true {
            completion(nil, CustomError.customTokenSkipNativeAuth)
            return
        }

        let token = options.token

        let auth = try getAuthInstance(appName: options.appName)
        auth.signIn(withCustomToken: token) { _, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let user = auth.currentUser
            let result = SignInResult(user: user, credential: nil, additionalUserInfo: nil)
            completion(result, nil)
        }
    }

    @objc public func signInWithEmailAndPassword(_ options: SignInWithEmailAndPasswordOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let skipNativeAuth = options.getSkipNativeAuth()
        if skipNativeAuth == true {
            completion(nil, CustomError.emailSignInSkipNativeAuth)
            return
        }

        let email = options.email
        let password = options.password

        let auth = try getAuthInstance(appName: options.appName)
        auth.signIn(withEmail: email, password: password) { _, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let user = auth.currentUser
            let result = SignInResult(user: user, credential: nil, additionalUserInfo: nil)
            completion(result, nil)
        }
    }

    @objc public func signInWithEmailLink(_ options: SignInWithEmailLinkOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let skipNativeAuth = options.getSkipNativeAuth()
        if skipNativeAuth == true {
            completion(nil, CustomError.emailLinkSignInSkipNativeAuth)
            return
        }

        let email = options.email
        let emailLink = options.emailLink

        let auth = try getAuthInstance(appName: options.appName)
        // The Firebase SDK terminates the app for a link that is no sign-in link.
        guard auth.isSignIn(withEmailLink: emailLink) else {
            completion(nil, CustomError.emailLinkInvalid)
            return
        }
        auth.signIn(withEmail: email, link: emailLink) { authResult, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = SignInResult(user: authResult?.user, credential: authResult?.credential, additionalUserInfo: authResult?.additionalUserInfo)
            completion(result, nil)
        }
    }

    @objc public func signInWithFacebook(
        _ options: SignInWithFacebookOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let facebookAuthProviderHandler = self.facebookAuthProviderHandler else {
            completion(nil, CustomError.facebookProviderNotEnabled)
            return
        }
        facebookAuthProviderHandler.signIn(options, completion: createCompleteSignInCompletion(options, completion: completion))
    }

    @objc public func signInWithGameCenter(
        _ options: SignInOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let gameCenterAuthProviderHandler = self.gameCenterAuthProviderHandler else {
            completion(nil, CustomError.gameCenterProviderNotEnabled)
            return
        }
        // This credential has no tokens an app could use, so `skipNativeAuth` does not apply.
        gameCenterAuthProviderHandler.signIn(completion: createSignInCompletion(completion))
    }

    @objc public func signInWithGithub(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        signInWithOAuthProvider(ProviderId.gitHub, options: options, completion: completion)
    }

    @objc public func signInWithGoogle(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let googleAuthProviderHandler = self.googleAuthProviderHandler else {
            completion(nil, CustomError.googleProviderNotEnabled)
            return
        }
        googleAuthProviderHandler.signIn(options, completion: createCompleteSignInCompletion(options, completion: completion))
    }

    @objc public func signInWithMicrosoft(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        signInWithOAuthProvider(ProviderId.microsoft, options: options, completion: completion)
    }

    @objc public func signInWithOpenIdConnect(
        _ options: SignInWithOpenIdConnectOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        signInWithOAuthProvider(options.providerId, options: options, completion: completion)
    }

    @objc public func signInWithPhoneNumber(_ options: SignInWithPhoneNumberOptions, completion: @escaping (_ error: Error?) -> Void) {
        guard let phoneAuthProviderHandler = self.phoneAuthProviderHandler else {
            completion(CustomError.phoneProviderNotEnabled)
            return
        }
        phoneAuthProviderHandler.signIn(options)
        completion(nil)
    }

    @objc public func signInWithTwitter(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        signInWithOAuthProvider(ProviderId.twitter, options: options, completion: completion)
    }

    @objc public func signInWithYahoo(
        _ options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        signInWithOAuthProvider(ProviderId.yahoo, options: options, completion: completion)
    }

    @objc public func signOut(_ options: SignOutOptions, completion: @escaping (Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        do {
            try auth.signOut()
            // The providers only ever sign in to the default app.
            if options.appName == nil {
                googleAuthProviderHandler?.signOut()
                facebookAuthProviderHandler?.signOut()
            }
            completion(nil)
        } catch {
            completion(error)
        }
    }

    @objc public func unlink(_ options: UnlinkOptions, completion: @escaping (Result?, Error?) -> Void) throws {
        let providerId = options.providerId

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        user.unlink(fromProvider: providerId) { user, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = UnlinkResult(user: user)
            completion(result, nil)
        }
    }

    @objc public func updateEmail(_ options: UpdateEmailOptions, completion: @escaping (Error?) -> Void) throws {
        let newEmail = options.newEmail

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }
        user.updateEmail(to: newEmail) { error in
            completion(error)
        }
    }

    @objc public func updatePassword(_ options: UpdatePasswordOptions, completion: @escaping (Error?) -> Void) throws {
        let newPassword = options.newPassword

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }
        user.updatePassword(to: newPassword) { error in
            completion(error)
        }
    }

    @objc public func updateProfile(_ options: UpdateProfileOptions, completion: @escaping (Error?) -> Void) throws {
        let displayName = options.displayName
        let photoUrl = options.photoUrl

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }
        let changeRequest = user.createProfileChangeRequest()

        if displayName != nil {
            changeRequest.displayName = displayName
        }
        if photoUrl != nil {
            changeRequest.photoURL = URL(string: photoUrl!)
        }

        changeRequest.commitChanges { error in
            completion(error)
        }
    }

    @objc public func useAppLanguage(_ options: UseAppLanguageOptions, completion: @escaping (Error?) -> Void) throws {
        let auth = try getAuthInstance(appName: options.appName)
        auth.useAppLanguage()
        completion(nil)
    }

    @objc public func useEmulator(_ options: UseEmulatorOptions, completion: @escaping (Error?) -> Void) throws {
        let host = options.host
        let port = options.port

        let auth = try getAuthInstance(appName: options.appName)
        auth.useEmulator(withHost: host, port: port)
        completion(nil)
    }

    @objc public func verifyBeforeUpdateEmail(_ options: VerifyBeforeUpdateEmailOptions, completion: @escaping (Error?) -> Void) throws {
        let newEmail = options.newEmail
        let actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.actionCodeSettings)

        let auth = try getAuthInstance(appName: options.appName)
        guard let user = auth.currentUser else {
            completion(CustomError.noUserSignedIn)
            return
        }

        let completion: (Error?) -> Void = { error in
            completion(error)
        }

        if let actionCodeSettings = actionCodeSettings {
            user.sendEmailVerification(beforeUpdatingEmail: newEmail, actionCodeSettings: actionCodeSettings, completion: completion)
        } else {
            user.sendEmailVerification(beforeUpdatingEmail: newEmail, completion: completion)
        }
    }

    func completeSignIn(
        _ options: SignInOptions,
        result: SignInResult,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        if options.getSkipNativeAuth() {
            completion(result, nil)
            return
        }
        signIn(with: result, completion: completion)
    }

    func getPlugin() -> FirebaseAuthenticationPlugin {
        return self.plugin
    }

    func link(
        with result: SignInResult,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let user = Auth.auth().currentUser else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        guard let credential = result.credential else {
            completion(nil, CustomError.getCredentialFailed)
            return
        }
        user.link(with: credential) { (authResult, error) in
            if let error = error {
                completion(nil, error)
                return
            }
            if let authResult = authResult {
                result.setAuthResult(authResult)
            }
            completion(result, nil)
        }
    }

    func signIn(
        with result: SignInResult,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let credential = result.credential else {
            completion(nil, CustomError.getCredentialFailed)
            return
        }
        Auth.auth().signIn(with: credential) { (authResult, error) in
            if let error = error {
                completion(nil, error)
                return
            }
            if let authResult = authResult {
                result.setAuthResult(authResult)
            }
            completion(result, nil)
        }
    }

    private func createCompleteSignInCompletion(
        _ options: SignInOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) -> (_ result: SignInResult?, _ error: Error?) -> Void {
        return { result, error in
            guard let result = result else {
                completion(nil, error)
                return
            }
            self.completeSignIn(options, result: result, completion: completion)
        }
    }

    private func createLinkCompletion(
        _ completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) -> (_ result: SignInResult?, _ error: Error?) -> Void {
        return { result, error in
            guard let result = result else {
                completion(nil, error)
                return
            }
            self.link(with: result, completion: completion)
        }
    }

    private func createSignInCompletion(
        _ completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) -> (_ result: SignInResult?, _ error: Error?) -> Void {
        return { result, error in
            guard let result = result else {
                completion(nil, error)
                return
            }
            self.signIn(with: result, completion: completion)
        }
    }

    private func getAuthInstance(appName: String?) throws -> Auth {
        if let appName = appName {
            guard let app = FirebaseApp.app(name: appName) else {
                throw CustomError.appNotFound
            }
            return Auth.auth(app: app)
        }
        return Auth.auth()
    }

    private func getIdToken(_ auth: Auth, forceRefresh: Bool, completion: @escaping (GetIdTokenResult?, Error?) -> Void) {
        guard let user = auth.currentUser else {
            let error = CustomError.noUserSignedIn
            completion(nil, error)
            return
        }
        user.getIDTokenResult(forcingRefresh: forceRefresh, completion: { result, error in
            if let error = error {
                CAPLog.print("[", self.plugin.tag, "] ", error)
                completion(nil, error)
                return
            }
            let result = GetIdTokenResult(token: result?.token ?? "")
            completion(result, nil)
        })
    }

    private func handleAuthStateChange() {
        let user = Auth.auth().currentUser
        plugin.notifyAuthStateChangeListeners(AuthStateChangeEvent(user: user))
    }

    private func handleIdTokenChange() {
        getIdToken(Auth.auth(), forceRefresh: false, completion: { result, error in
            if let error = error {
                CAPLog.print("[", self.plugin.tag, "] ", error)
                return
            }
            if let result = result {
                self.plugin.notifyIdTokenChangeListeners(IdTokenChangeEvent(token: result.token))
            }
        })
    }

    private func initAuthProviderHandlers(config: FirebaseAuthenticationConfig) {
        if config.providers.contains(ProviderId.apple) {
            self.appleAuthProviderHandler = AppleAuthProviderHandler(self)
        }
        if config.providers.contains(ProviderId.gameCenter) {
            self.gameCenterAuthProviderHandler = GameCenterAuthProviderHandler(self)
        }
        if config.providers.contains(ProviderId.facebook) {
            self.facebookAuthProviderHandler = FacebookAuthProviderHandler(self)
        }
        if config.providers.contains(ProviderId.google) {
            self.googleAuthProviderHandler = GoogleAuthProviderHandler(self)
            if config.useAppCheckForGoogleSignIn {
                self.googleAuthProviderHandler?.configureAppCheck()
            }
        }
        if config.providers.contains(ProviderId.phone) {
            self.phoneAuthProviderHandler = PhoneAuthProviderHandler(self, config: config)
        }
        self.oAuthProviderHandler = OAuthProviderHandler()
    }

    private func linkWithOAuthProvider(
        _ providerId: String,
        options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        // ALWAYS before the user check. `Auth.auth()` crashes when Firebase is not configured.
        guard let oAuthProviderHandler = self.oAuthProviderHandler else {
            completion(nil, CustomError.firebaseNotConfigured)
            return
        }
        guard Auth.auth().currentUser != nil else {
            completion(nil, CustomError.noUserSignedIn)
            return
        }
        oAuthProviderHandler.signIn(providerId, options: options, completion: createLinkCompletion(completion))
    }

    private func signInWithOAuthProvider(
        _ providerId: String,
        options: SignInWithOAuthOptions,
        completion: @escaping (_ result: SignInResult?, _ error: Error?) -> Void
    ) {
        guard let oAuthProviderHandler = self.oAuthProviderHandler else {
            completion(nil, CustomError.firebaseNotConfigured)
            return
        }
        // This credential has no tokens an app could use, so `skipNativeAuth` does not apply.
        oAuthProviderHandler.signIn(providerId, options: options, completion: createSignInCompletion(completion))
    }
}
