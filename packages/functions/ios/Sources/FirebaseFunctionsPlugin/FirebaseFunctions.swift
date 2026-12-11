import Foundation
import Capacitor
import FirebaseCore
import FirebaseFunctions

@objc public class FirebaseFunctions: NSObject {
    private let plugin: FirebaseFunctionsPlugin

    init(plugin: FirebaseFunctionsPlugin) {
        self.plugin = plugin
        super.init()
        // The App Check plugin must set its provider factory before Firebase is configured.
        let installProviderFactory = NSSelectorFromString("installProviderFactory")
        if let appCheckPlugin = NSClassFromString("FirebaseAppCheckPlugin") as? NSObject.Type, appCheckPlugin.responds(to: installProviderFactory) {
            appCheckPlugin.perform(installProviderFactory)
        }
        if FirebaseApp.app() == nil {
            guard FirebaseOptions.defaultOptions() != nil else {
                CAPLog.print("[FirebaseFunctions] Firebase was not configured: GoogleService-Info.plist is missing from the app bundle.")
                return
            }
            FirebaseApp.configure()
        }
    }

    @objc public func callByName(_ options: CallByNameOptions, completion: @escaping (Result?, Error?) -> Void) {
        let name = options.name
        let data = options.data
        let timeout = options.timeout

        let functions = getFunctions(options.region)
        let callable = functions.httpsCallable(name)
        if let timeout = timeout {
            callable.timeoutInterval = TimeInterval(timeout) / 1000.0
        }
        callable.call(data) { (result, error) in
            if let error = error {
                completion(nil, error)
            } else {
                let result = CallResult(data: result?.data)
                completion(result, nil)
            }
        }
    }

    @objc public func callByUrl(_ options: CallByUrlOptions, completion: @escaping (Result?, Error?) -> Void) {
        let url = options.url
        let data = options.data
        let timeout = options.timeout

        let functions = getFunctions(nil)
        let callable = functions.httpsCallable(url)
        if let timeout = timeout {
            callable.timeoutInterval = TimeInterval(timeout) / 1000.0
        }
        callable.call(data) { (result, error) in
            if let error = error {
                completion(nil, error)
            } else {
                let result = CallResult(data: result?.data)
                completion(result, nil)
            }
        }
    }

    @objc public func useEmulator(_ options: UseEmulatorOptions, completion: @escaping (Error?) -> Void) {
        let host = options.host
        let port = options.port
        let regionOrCustomDomain = options.regionOrCustomDomain

        let functions = getFunctions(regionOrCustomDomain)
        functions.useEmulator(withHost: host, port: port)
        completion(nil)
    }

    private func getFunctions(_ regionOrCustomDomain: String?) -> Functions {
        guard let value = regionOrCustomDomain else {
            return Functions.functions()
        }
        if value.hasPrefix("http://") || value.hasPrefix("https://") {
            return Functions.functions(customDomain: value)
        }
        return Functions.functions(region: value)
    }
}
