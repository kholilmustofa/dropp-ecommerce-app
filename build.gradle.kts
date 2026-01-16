// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Gunakan alias() untuk plugin android-application agar mengambil versi dari libs.versions.toml (8.3.2)
    alias(libs.plugins.android.application) apply false
    // Gunakan alias() untuk plugin kotlin-android agar mengambil versi dari libs.versions.toml (2.0.21)
    alias(libs.plugins.kotlin.android) apply false
    // Gunakan alias() untuk plugin kotlin-compose agar mengambil versi dari libs.versions.toml (2.0.0)
    alias(libs.plugins.kotlin.compose) apply false

    // Plugin Google Services belum Anda definisikan di libs.versions.toml, jadi biarkan versi eksplisitnya
    id("com.google.gms.google-services") version "4.4.0" apply false
}