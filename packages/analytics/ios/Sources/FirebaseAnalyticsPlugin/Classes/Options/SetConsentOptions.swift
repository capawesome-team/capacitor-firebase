import Foundation
import Capacitor
import FirebaseAnalytics

@objc public class SetConsentOptions: NSObject {
    let consentSettings: [ConsentType: ConsentStatus]

    init(_ call: CAPPluginCall) throws {
        self.consentSettings = try SetConsentOptions.getConsentSettingsFromCall(call)
    }

    private static func getConsentSettingsFromCall(_ call: CAPPluginCall) throws -> [ConsentType: ConsentStatus] {
        let consentTypesByOptionName: [String: ConsentType?] = [
            "adPersonalization": ConsentType.adPersonalization,
            "adStorage": ConsentType.adStorage,
            "adUserData": ConsentType.adUserData,
            "analyticsStorage": ConsentType.analyticsStorage,
            // The iOS SDK has no such consent types. They are checked, but not passed on.
            "functionalityStorage": nil,
            "personalizationStorage": nil,
            "securityStorage": nil
        ]
        guard consentTypesByOptionName.keys.contains(where: { call.getValue($0) != nil }) else {
            throw CustomError.consentTypeMissing
        }
        var consentSettings = [ConsentType: ConsentStatus]()
        for (key, consentType) in consentTypesByOptionName where call.getValue(key) != nil {
            guard let consentStatus = FirebaseAnalyticsHelper.mapStringToConsentStatus(call.getString(key)) else {
                throw CustomError.consentStatusInvalid
            }
            if let consentType = consentType {
                consentSettings[consentType] = consentStatus
            }
        }
        return consentSettings
    }
}
