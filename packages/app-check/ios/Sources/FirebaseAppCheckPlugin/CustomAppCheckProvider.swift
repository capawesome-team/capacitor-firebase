import Foundation
import FirebaseCore
import FirebaseAppCheck

class CustomAppCheckProvider: NSObject, AppCheckProvider {
    private let app: FirebaseApp
    private let factory: CustomAppCheckProviderFactory
    private let lock = NSLock()
    private var realProvider: (type: CustomAppCheckProviderType, provider: AppCheckProvider)?

    init(app: FirebaseApp, factory: CustomAppCheckProviderFactory) {
        self.app = app
        self.factory = factory
        super.init()
    }

    func getLimitedUseToken(completion handler: @escaping (AppCheckToken?, Error?) -> Void) {
        do {
            let realProvider = try getRealProvider()
            guard let getLimitedUseToken = realProvider.getLimitedUseToken else {
                realProvider.getToken(completion: handler)
                return
            }
            getLimitedUseToken(handler)
        } catch {
            handler(nil, error)
        }
    }

    func getToken(completion handler: @escaping (AppCheckToken?, Error?) -> Void) {
        do {
            try getRealProvider().getToken(completion: handler)
        } catch {
            handler(nil, error)
        }
    }

    private func createRealProvider(type: CustomAppCheckProviderType) -> AppCheckProvider? {
        switch type {
        case .appAttest:
            return AppAttestProvider(app: app)
        case .debug:
            return AppCheckDebugProvider(app: app)
        }
    }

    private func getRealProvider() throws -> AppCheckProvider {
        try lock.withLock {
            guard let providerType = factory.providerType else {
                throw CustomError.notInitialized
            }
            if let realProvider = realProvider, realProvider.type == providerType {
                return realProvider.provider
            }
            guard let createdProvider = createRealProvider(type: providerType) else {
                throw AppCheckErrorCode(.invalidConfiguration)
            }
            realProvider = (type: providerType, provider: createdProvider)
            return createdProvider
        }
    }
}
