// swift-tools-version: 6.1
import PackageDescription

let package = Package(
    name: "CapacitorFirebaseAuthentication",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapacitorFirebaseAuthentication",
            targets: ["FirebaseAuthenticationPlugin"])
    ],
    traits: [
        .trait(
            name: "Google",
            description: "Includes the Google Sign-In SDK."
        ),
        .trait(
            name: "Facebook",
            description: "Includes the Facebook SDK."
        )
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/firebase/firebase-ios-sdk.git", .upToNextMajor(from: "13.3.0")),
        .package(url: "https://github.com/google/GoogleSignIn-iOS", from: "10.1.0"),
        // NEVER allow 18.1.0 to 19.0.1. Their frameworks can stop an app from starting after an App Store update (facebook-ios-sdk issue 3997).
        .package(url: "https://github.com/facebook/facebook-ios-sdk.git", "18.0.0"..<"18.1.0")
    ],
    targets: [
        .target(
            name: "FirebaseAuthenticationPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FirebaseAuth", package: "firebase-ios-sdk"),
                .product(name: "FirebaseCore", package: "firebase-ios-sdk"),
                .product(name: "GoogleSignIn", package: "GoogleSignIn-iOS",
                         condition: .when(traits: ["Google"])),
                .product(name: "FacebookCore", package: "facebook-ios-sdk",
                         condition: .when(traits: ["Facebook"])),
                .product(name: "FacebookLogin", package: "facebook-ios-sdk",
                         condition: .when(traits: ["Facebook"]))
            ],
            path: "ios/Sources/FirebaseAuthenticationPlugin",
            swiftSettings: [
                .define("RGCFA_INCLUDE_GOOGLE", .when(traits: ["Google"])),
                .define("RGCFA_INCLUDE_FACEBOOK", .when(traits: ["Facebook"]))
            ])
    ],
    swiftLanguageModes: [.v5]
)
