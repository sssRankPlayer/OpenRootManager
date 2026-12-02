package com.example.openrootmanager.root

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object SuClient {
    data class Result(
        val granted: Boolean,
        val output: String,
        val exitCode: Int
    )

    suspend fun checkAccess(): Result = withContext(Dispatchers.IO) {
        runCatching {
            val process = ProcessBuilder("su", "-c", "id")
                .redirectErrorStream(true)
                .start()

            val output = process.inputStream.bufferedReader().readText()
            val code = process.waitFor()

            Result(
                granted = code == 0 && output.contains("uid=0"),
                output = output.trim(),
                exitCode = code
            )
        }.getOrElse {
            Result(false, it.message ?: "su is unavailable", -1)
        }
    }
}
