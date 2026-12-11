// swift-tools-version: 6.1
import PackageDescription

let package = Package(
    name: "CapacitorFirebaseAnalytics",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapacitorFirebaseAnalytics",
            targets: ["FirebaseAnalyticsPlugin"])
    ],
    traits: [
        .default(enabledTraits: ["Analytics"]),
        .trait(
            name: "Analytics",
            description: "Includes IDFA collection support."
        ),
        .trait(
            name: "AnalyticsWithoutAdIdSupport",
            description: "Disables IDFA collection."
        )
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/firebase/firebase-ios-sdk.git", .upToNextMajor(from: "13.3.0"))
    ],
    targets: [
        .target(
            name: "FirebaseAnalyticsPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FirebaseAnalytics", package: "firebase-ios-sdk",
                         condition: .when(traits: ["Analytics"])),
                .product(name: "FirebaseAnalyticsCore", package: "firebase-ios-sdk",
                         condition: .when(traits: ["AnalyticsWithoutAdIdSupport"])),
                .product(name: "FirebaseCore", package: "firebase-ios-sdk")
            ],
            path: "ios/Sources/FirebaseAnalyticsPlugin")
    ],
    swiftLanguageModes: [.v5]
)
