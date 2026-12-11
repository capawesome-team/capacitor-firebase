import Foundation
import Capacitor

@objc public class ConfirmVerificationCodeOptions: NSObject {
    let verificationCode: String
    let verificationId: String

    init(_ call: CAPPluginCall) throws {
        self.verificationId = try ConfirmVerificationCodeOptions.getVerificationIdFromCall(call)
        self.verificationCode = try ConfirmVerificationCodeOptions.getVerificationCodeFromCall(call)
    }

    private static func getVerificationCodeFromCall(_ call: CAPPluginCall) throws -> String {
        guard let verificationCode = call.getString("verificationCode") else {
            throw CustomError.verificationCodeMissing
        }
        return verificationCode
    }

    private static func getVerificationIdFromCall(_ call: CAPPluginCall) throws -> String {
        guard let verificationId = call.getString("verificationId") else {
            throw CustomError.verificationIdMissing
        }
        return verificationId
    }
}
