/*
 * Copyright 2014-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import ktorbuild.*
import ktorbuild.internal.ktorBuild
import ktorbuild.targets.*

plugins {
    id("ktorbuild.base")
    id("ktorbuild.doctor")
    id("ktorbuild.publish.verifier")
}

printBuildModeNotice(ktorBuild.buildMode.get())

wirePackageJsonAggregationTasks()

configureYarn()
configureNodeJs()
