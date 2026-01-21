package com.example.classifyimageassets.data.datasource

import java.io.File
import java.util.UUID

class PhotoDataSource(
    private val baseDir: File
) {
    fun savePhoto(bytes: ByteArray, photoSessionName: String, photosetName: String): String {
        val sessionDir = File(baseDir, photoSessionName)
        val photosetDir = File(sessionDir, photosetName)

        if (!photosetDir.exists()) photosetDir.mkdirs()

        // Added UUID to prevent millisecond collisions
        val filename = "${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(4)}.jpg"
        val file = File(photosetDir, filename)
        file.writeBytes(bytes)

        return file.absolutePath
    }

    fun listPhotoPaths(photoSessionName: String, photosetName: String): List<String> {
        val sessionDir = File(baseDir, photoSessionName)
        val photosetDir = File(sessionDir, photosetName)

        if (!photosetDir.exists()) return emptyList()

        // Filter for files only
        return photosetDir.listFiles { file -> file.isFile }
            ?.map { it.absolutePath } ?: emptyList()
    }
}
