import Foundation
import Capacitor
import FirebaseCore

@objc public class FirebaseApp: NSObject {
    override public init() {
        super.init()
        // The App Check plugin must set its provider factory before Firebase is configured.
        let installProviderFactory = NSSelectorFromString("installProviderFactory")
        if let appCheckPlugin = NSClassFromString("FirebaseAppCheckPlugin") as? NSObject.Type, appCheckPlugin.responds(to: installProviderFactory) {
            appCheckPlugin.perform(installProviderFactory)
        }
        if FirebaseCore.FirebaseApp.app() == nil {
            guard FirebaseOptions.defaultOptions() != nil else {
                CAPLog.print("[FirebaseApp] Firebase was not configured: GoogleService-Info.plist is missing from the app bundle.")
                return
            }
            FirebaseCore.FirebaseApp.configure()
        }
    }

    @objc public func getApps(completion: @escaping (_ result: GetAppsResult?, _ error: Error?) -> Void) {
        let apps = Array((FirebaseCore.FirebaseApp.allApps ?? [:]).values)
        completion(GetAppsResult(apps: apps), nil)
    }

    @objc public func getName(completion: @escaping (_ result: GetNameResult?, _ error: Error?) -> Void) throws {
        let name = try getFirebaseAppInstance().name
        completion(GetNameResult(name: name), nil)
    }

    @objc public func getOptions(completion: @escaping (_ result: GetOptionsResult?, _ error: Error?) -> Void) throws {
        let options = try getFirebaseAppInstance().options
        completion(GetOptionsResult(options: options), nil)
    }

    @objc public func initializeApp(_ options: InitializeAppOptions, completion: @escaping (_ error: Error?) -> Void) {
        // NEVER remove this check. The SDK raises an Objective-C exception for an existing name, which Swift cannot catch.
        if FirebaseCore.FirebaseApp.allApps?[options.name] != nil {
            completion(CustomError.appAlreadyExists)
            return
        }
        FirebaseCore.FirebaseApp.configure(name: options.name, options: options.options)
        completion(nil)
    }

    private func getFirebaseAppInstance() throws -> FirebaseCore.FirebaseApp {
        guard let app = FirebaseCore.FirebaseApp.app() else {
            throw CustomError.defaultAppNotFound
        }
        return app
    }
}
