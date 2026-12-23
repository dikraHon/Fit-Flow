plugins {
    alias(libs.plugins.fitflow.kotlin.jvm)
}

dependencies {
    implementation(project(":core:common"))
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.koin.core)

    testImplementation(libs.junit)
}
