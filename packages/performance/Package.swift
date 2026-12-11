// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorFirebasePerformance",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapacitorFirebasePerformance",
            targets: ["FirebasePerformancePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/firebase/firebase-ios-sdk.git", .upToNextMajor(from: "13.2.0"))
    ],
    targets: [
        .target(
            name: "FirebasePerformancePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FirebaseCore", package: "firebase-ios-sdk"),
                .product(name: "FirebasePerformance", package: "firebase-ios-sdk")
            ],
            path: "ios/Sources/FirebasePerformancePlugin")
    ]
)
