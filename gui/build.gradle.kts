plugins {
    id("stan-kotlin-conventions")

    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
}

compose {
    desktop {
        application {
            mainClass = "dev.schuberth.stan.gui.MainKt"
        }
    }
}

repositories {
    google()
}

dependencies {
    implementation(projects.lib)
    implementation(libs.composeFoundation)
    implementation(libs.composeMaterial)
    implementation(libs.composeUi)
}
