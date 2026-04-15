/*
 * Copyright 2014-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package ktorbuild

import org.gradle.api.Project

enum class KtorBuildMode(internal val description: String) {
    Default("Default"),

    /**
     * The mode used to reduce memory consumption on IDE sync and speed up building (see KTOR-8505).
     * Should be used only for local development.
     */
    Light("Native targets are excluded from the project model");

    internal companion object {
        fun parse(value: String): KtorBuildMode {
            val mode = entries.find { it.name.equals(value, ignoreCase = true) }
            requireNotNull(mode) { "Unknown build mode: $value. Expected one of: ${entries.joinToString()}" }
            return mode
        }
    }
}

internal val KtorBuildMode.nativeTargetsDisabled: Boolean
    get() = this == KtorBuildMode.Light

internal fun Project.printBuildModeNotice(mode: KtorBuildMode) {
    if (mode == KtorBuildMode.Default) return
    logger.lifecycle("Build mode: ${mode.name} (${mode.description})")
}
