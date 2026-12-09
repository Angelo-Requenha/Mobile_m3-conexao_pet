import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(projects.shared)
    implementation(compose.desktop.currentOs)
    implementation(libs.kotlinx.coroutines.swing)
}

compose.desktop {
    application {
        mainClass = "br.univali.conexaopet.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "ConexaoPET"
            packageVersion = "1.0.0"
        }
    }
}

// Gera as capturas de tela usadas no relatório: ./gradlew :desktopApp:capturarTelas
tasks.register<JavaExec>("capturarTelas") {
    group = "relatorio"
    description = "Desenha cada tela do app em PNG (pasta build/capturas)."
    mainClass.set("br.univali.conexaopet.CapturasKt")
    classpath = sourceSets["main"].runtimeClasspath
    args(layout.buildDirectory.dir("capturas").get().asFile.absolutePath)
}
