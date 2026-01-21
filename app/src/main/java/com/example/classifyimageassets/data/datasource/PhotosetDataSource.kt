package com.example.classifyimageassets.data.datasource

import java.io.File

class PhotosetDataSource (private val baseDir: File) {
    fun newPhotoset(photoSessionName: String, name: String){

        val sessionDir = File(baseDir, photoSessionName)

        val dir = File(sessionDir, name)
        if (!dir.exists()) dir.mkdirs()
    }

    fun listPhotosetPaths(photoSessionName: String): List<String> {

        val dir = File(baseDir, photoSessionName)
        if (!dir.exists()) return emptyList()

        return dir.listFiles()?.map { it.absolutePath } ?: emptyList()
    }
}