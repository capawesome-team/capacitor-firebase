import Foundation
import Capacitor
import FirebaseFirestore

@objc public class EnablePersistenceOptions: NSObject {
    private static let minimumCacheSizeBytes = 1048576

    let appName: String?
    let cacheSizeBytes: NSNumber?

    init(_ call: CAPPluginCall) throws {
        self.cacheSizeBytes = try EnablePersistenceOptions.getCacheSizeBytesFromCall(call)
        self.appName = EnablePersistenceOptions.getAppNameFromCall(call)
    }

    private static func getAppNameFromCall(_ call: CAPPluginCall) -> String? {
        return call.getString("appName")
    }

    private static func getCacheSizeBytesFromCall(_ call: CAPPluginCall) throws -> NSNumber? {
        guard let cacheSizeBytes = call.getInt("cacheSizeBytes") else {
            return nil
        }
        if Int64(cacheSizeBytes) != FirestoreCacheSizeUnlimited && cacheSizeBytes < minimumCacheSizeBytes {
            throw CustomError.cacheSizeBytesInvalid
        }
        return cacheSizeBytes as NSNumber
    }
}
