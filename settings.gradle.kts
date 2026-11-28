rootProject.name = "funnelbase-android"

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
    }
}

// The SDK, published as com.funnel-base:funnelbase-android.
include(":sdk-android")
// The optional Firebase glue: one messaging service over the SDK's push API. Published as
// com.funnel-base:funnelbase-android-fcm.
include(":sdk-android-fcm")
// The demo app consumes the released SDK from Maven Central, or both modules above from source
// with FUNNELBASE_LOCAL_SDK=true (docs/demo-app.md).
include(":demo-android")
