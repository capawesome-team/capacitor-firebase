import Foundation
import FirebaseCore
import FirebaseAppCheck

class CustomAppCheckProviderFactory: NSObject, AppCheckProviderFactory {
    var providerType: CustomAppCheckProviderType? {
        get { lock.withLock { providerTypeStorage } }
        set { lock.withLock { providerTypeStorage = newValue } }
    }
    static let shared = CustomAppCheckProviderFactory()
    private var appNamesWithProvider: Set<String> = []
    private let lock = NSLock()
    private var providerTypeStorage: CustomAppCheckProviderType?

    func createProvider(with app: FirebaseApp) -> AppCheckProvider? {
        lock.withLock {
            appNamesWithProvider.insert(app.name)
            return CustomAppCheckProvider(app: app, factory: self)
        }
    }

    func hasCreatedProvider(for app: FirebaseApp) -> Bool {
        lock.withLock { appNamesWithProvider.contains(app.name) }
    }
}
