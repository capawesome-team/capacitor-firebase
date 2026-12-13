import Foundation
import Capacitor

import FirebaseMessaging
import FirebaseCore

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(FirebaseMessagingPlugin)
public class FirebaseMessagingPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "FirebaseMessagingPlugin"
    public let jsName = "FirebaseMessaging"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "checkPermissions", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "completeNotification", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "createChannel", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "deleteChannel", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "deleteToken", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getDeliveredNotifications", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getToken", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "isAvailable", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "isSupported", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "listChannels", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "register", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "removeAllDeliveredNotifications", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "removeDeliveredNotifications", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "requestPermissions", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "subscribeToTopic", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "unregister", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "unsubscribeFromTopic", returnType: CAPPluginReturnPromise)
    ]
    public let tag = "FirebaseMessaging"
    static let eventApnsTokenReceived = "apnsTokenReceived"
    static let eventNotificationActionPerformed = "notificationActionPerformed"
    static let eventNotificationReceived = "notificationReceived"
    static let eventRegistered = "registered"
    static let eventTokenReceived = "tokenReceived"
    static let eventUnregistered = "unregistered"
    private var implementation: FirebaseMessaging?
    private static weak var instance: FirebaseMessagingPlugin?
    private var isFirebaseConfigured: Bool {
        return implementation?.isFirebaseConfigured == true
    }
    private static var pendingRemoteNotifications: [[AnyHashable: Any]] = []

    @objc override public func checkPermissions(_ call: CAPPluginCall) {
        implementation?.checkPermissions(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    deinit {
        NotificationCenter.default.removeObserver(self)
    }

    /// Call from `application(_:didReceiveRemoteNotification:fetchCompletionHandler:)` of the app delegate.
    /// The plugin calls `completionHandler` at the latest after a fixed time. Pass `nil` if the app calls it itself.
    public static func handleRemoteNotificationReceived(_ userInfo: [AnyHashable: Any], completionHandler: ((UIBackgroundFetchResult) -> Void)?) {
        if let completionHandler = completionHandler {
            FirebaseMessaging.addCompletionHandler(completionHandler, userInfo: userInfo)
        }
        // The plugin outlives its bridge, so a plugin without a bridge counts as not loaded.
        guard let instance = instance, instance.bridge != nil else {
            pendingRemoteNotifications.append(userInfo)
            return
        }
        instance.implementation?.handleRemoteNotificationReceived(userInfo)
    }

    override public func load() {
        implementation = FirebaseMessaging(plugin: self, config: firebaseMessagingConfig())
        NotificationCenter.default.addObserver(self, selector: #selector(self.didRegisterForRemoteNotifications(notification:)), name: .capacitorDidRegisterForRemoteNotifications, object: nil)
        Self.instance = self
        for userInfo in Self.pendingRemoteNotifications {
            implementation?.handleRemoteNotificationReceived(userInfo)
        }
        Self.pendingRemoteNotifications.removeAll()
    }

    @objc public func notifyApnsTokenReceivedListeners(_ event: ApnsTokenReceivedEvent) {
        self.notifyListeners(Self.eventApnsTokenReceived, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyNotificationActionPerformedListeners(_ event: NotificationActionPerformedEvent) {
        self.notifyListeners(Self.eventNotificationActionPerformed, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyNotificationReceivedListeners(_ event: NotificationReceivedEvent) {
        self.notifyListeners(Self.eventNotificationReceived, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyRegisteredListeners(_ event: RegisteredEvent) {
        self.notifyListeners(Self.eventRegistered, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyTokenReceivedListeners(_ event: TokenReceivedEvent) {
        self.notifyListeners(Self.eventTokenReceived, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc public func notifyUnregisteredListeners(_ event: UnregisteredEvent) {
        self.notifyListeners(Self.eventUnregistered, data: event.toJSObject() as? [String: Any], retainUntilConsumed: true)
    }

    @objc override public func requestPermissions(_ call: CAPPluginCall) {
        implementation?.requestPermissions(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func completeNotification(_ call: CAPPluginCall) {
        do {
            let options = try CompleteNotificationOptions(call)

            implementation?.completeNotification(options, completion: { error in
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

    @objc func createChannel(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func deleteChannel(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func deleteToken(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCallAsUnavailable(call)
            return
        }

        implementation?.deleteToken(completion: { error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call)
            }
        })
    }

    @objc func getDeliveredNotifications(_ call: CAPPluginCall) {
        implementation?.getDeliveredNotifications(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func getToken(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCallAsUnavailable(call)
            return
        }

        implementation?.getToken(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func isAvailable(_ call: CAPPluginCall) {
        implementation?.isAvailable(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func isSupported(_ call: CAPPluginCall) {
        implementation?.isSupported(completion: { result, error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func listChannels(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func register(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCall(call, CustomError.firebaseNotConfigured)
            return
        }

        implementation?.register(completion: { error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call)
            }
        })
    }

    @objc func removeAllDeliveredNotifications(_ call: CAPPluginCall) {
        implementation?.removeAllDeliveredNotifications(completion: { error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call)
            }
        })
    }

    @objc func removeDeliveredNotifications(_ call: CAPPluginCall) {
        do {
            let options = try RemoveDeliveredNotificationsOptions(call)

            implementation?.removeDeliveredNotifications(options, completion: { error in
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

    @objc func subscribeToTopic(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCallAsUnavailable(call)
            return
        }

        do {
            let options = try SubscribeToTopicOptions(call)

            implementation?.subscribeToTopic(options, completion: { error in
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

    @objc func unregister(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCall(call, CustomError.firebaseNotConfigured)
            return
        }

        implementation?.unregister(completion: { error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call)
            }
        })
    }

    @objc func unsubscribeFromTopic(_ call: CAPPluginCall) {
        guard isFirebaseConfigured else {
            rejectCallAsUnavailable(call)
            return
        }

        do {
            let options = try UnsubscribeFromTopicOptions(call)

            implementation?.unsubscribeFromTopic(options, completion: { error in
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

    @objc private func didRegisterForRemoteNotifications(notification: NSNotification) {
        guard let deviceToken = notification.object as? Data else {
            return
        }
        implementation?.setApnsToken(deviceToken)
        notifyApnsTokenReceivedListeners(ApnsTokenReceivedEvent(deviceToken: deviceToken))
    }

    private func firebaseMessagingConfig() -> FirebaseMessagingConfig {
        var config = FirebaseMessagingConfig()

        if let presentationOptions = getConfig().getArray("presentationOptions") as? [String] {
            config.presentationOptions = presentationOptions
        }

        return config
    }

    private func rejectCall(_ call: CAPPluginCall, _ error: Error) {
        CAPLog.print("[", self.tag, "] ", error)
        if let error = error as? CustomError {
            call.reject(error.localizedDescription, error.code)
        } else {
            call.reject(error.localizedDescription)
        }
    }

    private func rejectCallAsUnavailable(_ call: CAPPluginCall) {
        // ALWAYS keep UNAVAILABLE here. Earlier versions gave it and apps may check for it.
        call.unavailable(CustomError.firebaseNotConfigured.localizedDescription)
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
