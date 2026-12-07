plugins {
    alias(baseLibs.plugins.conventionPlugin)

    alias(baseLibs.plugins.androidApplication) apply false
    alias(baseLibs.plugins.androidKmpLibrary) apply false
    alias(baseLibs.plugins.androidLint) apply false
    alias(baseLibs.plugins.androidTest) apply false
    alias(baseLibs.plugins.kotlinMultiplatform) apply false
    alias(baseLibs.plugins.composeMultiplatform) apply false
    alias(baseLibs.plugins.composeCompiler) apply false
    alias(baseLibs.plugins.composeHotreload) apply false
    alias(baseLibs.plugins.mavenPublish) apply false
    alias(baseLibs.plugins.versionCatalogUpdate) apply false
    alias(baseLibs.plugins.aboutLibraries) apply false
    alias(baseLibs.plugins.dokka)
}

// Pin patched versions of the npm packages the Kotlin/JS toolchain pulls in transitively.
// These are build-time only (webpack dev server, karma) and never ship in the built
// artifacts, but they surface as Dependabot alerts against the committed `kotlin-js-store`
// lockfile. Regenerate the lockfile after editing: ./gradlew kotlinUpgradeYarnLock
plugins.withType<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin> {
    the<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension>().apply {
        resolution("body-parser", "1.20.9")
        resolution("brace-expansion", "2.1.7")
        resolution("braces", "3.0.3")
        resolution("browserslist", "4.28.7")
        resolution("compression", "1.8.2")
        resolution("cookie", "0.7.2")
        resolution("cross-spawn", "7.1.1")
        resolution("engine.io", "6.6.13")
        resolution("express", "4.20.0")
        resolution("follow-redirects", "1.16.2")
        resolution("http-proxy-middleware", "2.0.12")
        resolution("js-yaml", "4.3.2")
        resolution("launch-editor", "2.14.2")
        resolution("micromatch", "4.0.8")
        resolution("node-forge", "1.4.4")
        resolution("path-to-regexp", "0.1.13")
        resolution("picomatch", "2.3.2")
        resolution("proxy-addr", "2.0.8")
        resolution("qs", "6.16.1")
        resolution("send", "0.19.0")
        resolution("serialize-javascript", "7.1.3")
        resolution("serve-static", "1.16.0")
        resolution("shell-quote", "1.11.0")
        resolution("socket.io-parser", "4.2.7")
        resolution("source-map-js", "1.2.2")
        resolution("terser", "5.51.3")
        resolution("websocket-driver", "0.8.3")
        resolution("ws", "8.23.0")
    }
}
