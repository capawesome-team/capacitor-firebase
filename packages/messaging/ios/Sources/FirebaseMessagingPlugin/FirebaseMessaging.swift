import Foundation
import Capacitor
import UserNotifications

import FirebaseMessaging
import FirebaseCore

@objc public class FirebaseMessaging: NSObject, NotificationHandlerProtocol {
    public var isFirebaseConfigured: Bool {
        return FirebaseApp.app() != nil
    }
    /// The completion handlers of the remote notifications that the app has not completed yet, by notification ID.
    private static var completionHandlers: [String: (UIBackgroundFetchResult) -> Void] = [:]
    /// iOS ends the app if the completion handler of a remote notification is not called within 30 seconds.
    private static let completionHandlerTimeoutSeconds = 25
    private let config: FirebaseMessagingConfig
    private let plugin: FirebaseMessagingPlugin

    init(plugin: FirebaseMessagingPlugin, config: FirebaseMessagingConfig) {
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
                CAPLog.print("[FirebaseMessaging] Firebase was not configured: GoogleService-Info.plist is missing from the app bundle.")
                return
            }
            FirebaseApp.configure()
        }
        UIApplication.shared.registerForRemoteNotifications()
        Messaging.messaging().delegate = self
        self.plugin.bridge?.notificationRouter.pushNotificationHandler = self
    }

    @objc public func checkPermissions(completion: @escaping (_ result: PermissionStatusResult?, _ error: Error?) -> Void) {
        UNUserNotificationCenter.current().getNotificationSettings { settings in
            let receive: String

            switch settings.authorizationStatus {
            case .authorized, .ephemeral, .provisional:
                receive = "granted"
            case .denied:
                receive = "denied"
            case .notDetermined:
                receive = "prompt"
            @unknown default:
                receive = "prompt"
            }

            let result = PermissionStatusResult(receive: receive)
            completion(result, nil)
        }
    }

    @objc public func completeNotification(_ options: CompleteNotificationOptions, completion: @escaping (_ error: Error?) -> Void) {
        // ALWAYS switch to the main thread here. The completion handlers are only read and changed there.
        DispatchQueue.main.async {
            Self.callCompletionHandler(notificationId: options.id)
            completion(nil)
        }
    }

    @objc public func deleteToken(completion: @escaping (_ error: Error?) -> Void) {
        Messaging.messaging().deleteToken(completion: { error in
            if let error = error {
                completion(error)
                return
            }
            completion(nil)
        })
    }

    @objc public func getDeliveredNotifications(completion: @escaping (_ result: GetDeliveredNotificationsResult?, _ error: Error?) -> Void) {
        UNUserNotificationCenter.current().getDeliveredNotifications { notifications in
            let result = GetDeliveredNotificationsResult(notifications: notifications)
            completion(result, nil)
        }
    }

    @objc public func getToken(completion: @escaping (_ result: GetTokenResult?, _ error: Error?) -> Void) {
        Messaging.messaging().isAutoInitEnabled = true
        Messaging.messaging().token(completion: { token, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = GetTokenResult(token: token)
            completion(result, nil)
        })
    }

    public func handleRemoteNotificationReceived(_ userInfo: [AnyHashable: Any]) {
        guard isFirebaseConfigured else {
            return
        }
        Messaging.messaging().appDidReceiveMessage(userInfo)
        self.plugin.notifyNotificationReceivedListeners(NotificationReceivedEvent(userInfo: userInfo))
    }

    @objc public func isAvailable(completion: @escaping (_ result: IsAvailableResult?, _ error: Error?) -> Void) {
        let result = IsAvailableResult(isAvailable: true)
        completion(result, nil)
    }

    @objc public func isSupported(completion: @escaping (_ result: IsSupportedResult?, _ error: Error?) -> Void) {
        let result = IsSupportedResult(isSupported: true)
        completion(result, nil)
    }

    @objc public func register(completion: @escaping (_ error: Error?) -> Void) {
        Messaging.messaging().register(completion: { error in
            if let error = error {
                completion(error)
                return
            }
            completion(nil)
        })
    }

    @objc public func removeAllDeliveredNotifications(completion: @escaping (_ error: Error?) -> Void) {
        UNUserNotificationCenter.current().removeAllDeliveredNotifications()
        completion(nil)
    }

    @objc public func removeDeliveredNotifications(_ options: RemoveDeliveredNotificationsOptions, completion: @escaping (_ error: Error?) -> Void) {
        UNUserNotificationCenter.current().removeDeliveredNotifications(withIdentifiers: options.ids)
        completion(nil)
    }

    @objc public func requestPermissions(completion: @escaping (_ result: PermissionStatusResult?, _ error: Error?) -> Void) {
        var options = UNAuthorizationOptions()
        options.insert(.alert)
        options.insert(.badge)
        options.insert(.sound)
        if self.config.presentationOptions.contains("criticalAlert") {
            options.insert(.criticalAlert)
        }
        UNUserNotificationCenter.current().requestAuthorization(options: options) { granted, error in
            if let error = error {
                completion(nil, error)
                return
            }
            let result = PermissionStatusResult(receive: granted ? "granted" : "denied")
            completion(result, nil)
        }
    }

    public func setApnsToken(_ token: Data) {
        guard isFirebaseConfigured else {
            return
        }
        Messaging.messaging().apnsToken = token
    }

    @objc public func subscribeToTopic(_ options: SubscribeToTopicOptions, completion: @escaping (_ error: Error?) -> Void) {
        Messaging.messaging().subscribe(toTopic: options.topic) { error in
            if let error = error {
                completion(error)
                return
            }
            completion(nil)
        }
    }

    @objc public func unregister(completion: @escaping (_ error: Error?) -> Void) {
        Messaging.messaging().unregister(completion: { error in
            if let error = error {
                completion(error)
                return
            }
            completion(nil)
        })
    }

    @objc public func unsubscribeFromTopic(_ options: UnsubscribeFromTopicOptions, completion: @escaping (_ error: Error?) -> Void) {
        Messaging.messaging().unsubscribe(fromTopic: options.topic, completion: { error in
            if let error = error {
                completion(error)
                return
            }
            completion(nil)
        })
    }

    /// Calls `completionHandler` once: when the app completes the notification, or after the timeout.
    static func addCompletionHandler(_ completionHandler: @escaping (UIBackgroundFetchResult) -> Void, userInfo: [AnyHashable: Any]) {
        // A notification without a message ID gets an ID that no app knows, so only the timeout calls its handler.
        let notificationId = FirebaseMessagingHelper.getMessageId(userInfo: userInfo) ?? UUID().uuidString
        // A second notification with the same ID must not replace a handler that was never called.
        // The timeout of the first one may then call the second handler early.
        callCompletionHandler(notificationId: notificationId)
        completionHandlers[notificationId] = completionHandler
        DispatchQueue.main.asyncAfter(deadline: .now() + .seconds(completionHandlerTimeoutSeconds)) {
            callCompletionHandler(notificationId: notificationId)
        }
    }

    private static func callCompletionHandler(notificationId: String) {
        guard let completionHandler = completionHandlers.removeValue(forKey: notificationId) else {
            return
        }
        completionHandler(.newData)
    }

    private func handleNotificationActionPerformed(response: UNNotificationResponse) {
        let userInfo = response.notification.request.content.userInfo
        Messaging.messaging().appDidReceiveMessage(userInfo)
        self.plugin.notifyNotificationActionPerformedListeners(NotificationActionPerformedEvent(response: response))
    }

    private func handleNotificationReceived(notification: UNNotification) {
        let userInfo = notification.request.content.userInfo
        Messaging.messaging().appDidReceiveMessage(userInfo)
        self.plugin.notifyNotificationReceivedListeners(NotificationReceivedEvent(notification: notification))
    }
}

extension FirebaseMessaging: MessagingDelegate {

    public func didReceive(response: UNNotificationResponse) {
        self.handleNotificationActionPerformed(response: response)
    }

    public func messaging(_ messaging: Messaging, didReceiveRegistration installationId: String?) {
        guard let installationId = installationId else {
            return
        }
        self.plugin.notifyRegisteredListeners(RegisteredEvent(installationId: installationId))
    }

    public func messaging(_ messaging: Messaging, didReceiveRegistrationToken fcmToken: String?) {
        guard let fcmToken = fcmToken else {
            return
        }
        self.plugin.notifyTokenReceivedListeners(TokenReceivedEvent(token: fcmToken))
    }

    public func messaging(_ messaging: Messaging, didUnregister installationId: String) {
        self.plugin.notifyUnregisteredListeners(UnregisteredEvent(installationId: installationId))
    }

    public func willPresent(notification: UNNotification) -> UNNotificationPresentationOptions {
        self.handleNotificationReceived(notification: notification)

        var presentationOptions = UNNotificationPresentationOptions.init()
        self.config.presentationOptions.forEach { option in
            switch option {
            case "alert":
                presentationOptions.insert(.banner)
                presentationOptions.insert(.list)
            case "badge":
                presentationOptions.insert(.badge)
            case "sound":
                presentationOptions.insert(.sound)
            case "criticalAlert":
                // Has no presentation option. Only requestPermissions reads it.
                break
            default:
                print("Unrecognized presentation option: \(option)")
            }
        }

        return presentationOptions
    }
}
