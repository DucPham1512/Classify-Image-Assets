package com.example.classifyimageassets.data.datasource

import java.io.File

class PhotoSessionDataSource(private val baseDir: File) {
    fun newPhotoSession(name: String) {

        val dir = File(baseDir, name)
        if (!dir.exists()) dir.mkdirs()
    }

    fun listPhotoSessionPaths(): List<String>{

        return baseDir.listFiles()?.map { it.absolutePath } ?: emptyList()
    }
}