package org.example

import org.gradle.api.Plugin
import org.gradle.api.Project

class RootProjectPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        System.err.println("RootProjectPlugin applied on [${target.path}]")
    }
}
