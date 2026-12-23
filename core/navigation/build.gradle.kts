plugins {
    alias(libs.plugins.fitflow.android.library)
    alias(libs.plugins.fitflow.android.compose)
}

android {
    namespace = "com.app.training.core.navigation"
}

dependencies {
    api(libs.androidx.navigation3.runtime)
    api(libs.androidx.navigation3.ui)
    implementation(libs.koin.core)
    implementation(libs.koin.androidx.compose)
}
