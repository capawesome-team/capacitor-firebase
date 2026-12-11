import Foundation
import Capacitor

@objc public class SignInWithPhoneNumberOptions: SignInOptions {
    let phoneNumber: String

    override init(_ call: CAPPluginCall, config: FirebaseAuthenticationConfig) throws {
        self.phoneNumber = try SignInWithPhoneNumberOptions.getPhoneNumberFromCall(call)
        try super.init(call, config: config)
    }

    private static func getPhoneNumberFromCall(_ call: CAPPluginCall) throws -> String {
        guard let phoneNumber = call.getString("phoneNumber") else {
            throw CustomError.phoneNumberMissing
        }
        return phoneNumber
    }
}
