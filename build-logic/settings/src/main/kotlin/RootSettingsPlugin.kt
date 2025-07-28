package org.example

import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings

class RootSettingsPlugin: Plugin<Settings> {
    override fun apply(target: Settings) {
        System.err.println("RootSettingsPlugin applied on [${target}]")
    }
}
