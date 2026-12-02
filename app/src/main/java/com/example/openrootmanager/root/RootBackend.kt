package com.example.openrootmanager.root

import java.io.File

interface RootBackend {
    val name: String

    suspend fun isAvailable(): Boolean
    suspend fun requestRoot(): Boolean
    suspend fun listAuthorizedApps(): List<RootApp>
    suspend fun setAppEnabled(packageName: String, enabled: Boolean)
    suspend fun installModule(zip: File): Result<Unit>
    suspend fun removeModule(moduleId: String): Result<Unit>
}

data class RootApp(
    val packageName: String,
    val appName: String,
    val uid: Int,
    val enabled: Boolean
)
