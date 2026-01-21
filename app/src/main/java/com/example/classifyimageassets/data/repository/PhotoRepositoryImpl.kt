package com.example.classifyimageassets.data.repository

import com.example.classifyimageassets.data.datasource.PhotoDataSource
import com.example.classifyimageassets.data.datasource.PhotoSessionDataSource
import com.example.classifyimageassets.data.datasource.PhotosetDataSource
import com.example.classifyimageassets.data.model.Photo
import com.example.classifyimageassets.data.model.PhotoSession
import com.example.classifyimageassets.data.model.Photoset
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class PhotoRepositoryImpl(
    private val sessionDataSource: PhotoSessionDataSource,
    private val photosetDataSource: PhotosetDataSource,
    private val photoDataSource: PhotoDataSource
) : PhotoRepository {

    override suspend fun createSession(name: String): PhotoSession = withContext(Dispatchers.IO) {
        sessionDataSource.newPhotoSession(name)
        PhotoSession(name, System.currentTimeMillis())
    }

    override suspend fun listSessions(): List<PhotoSession> = withContext(Dispatchers.IO) {
        sessionDataSource.listPhotoSessionPaths().map { path ->
            val file = File(path)
            PhotoSession(file.name, file.lastModified())
        }
    }

    override suspend fun createPhotoset(sessionName: String, name: String): Photoset = withContext(Dispatchers.IO) {
        photosetDataSource.newPhotoset(sessionName, name)
        Photoset(name, System.currentTimeMillis())
    }

    override suspend fun listPhotosets(sessionName: String): List<Photoset> = withContext(Dispatchers.IO) {
        photosetDataSource.listPhotosetPaths(sessionName).map { path ->
            val file = File(path)
            Photoset(file.name, file.lastModified())
        }
    }

    override suspend fun addPhoto(sessionName: String, photosetName: String, bytes: ByteArray): Photo = withContext(Dispatchers.IO) {
        val path = photoDataSource.savePhoto(bytes, sessionName, photosetName)
        val file = File(path)
        Photo(
            photosetId = photosetName,
            path = path,
            createdAt = file.lastModified()
        )
    }

    override suspend fun listPhotos(sessionName: String, photosetName: String): List<Photo> = withContext(Dispatchers.IO) {
        photoDataSource.listPhotoPaths(sessionName, photosetName).map { path ->
            val file = File(path)
            Photo(
                photosetId = photosetName,
                path = path,
                createdAt = file.lastModified()
            )
        }
    }
}
