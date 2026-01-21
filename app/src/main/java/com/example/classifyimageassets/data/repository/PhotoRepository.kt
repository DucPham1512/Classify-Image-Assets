package com.example.classifyimageassets.data.repository

import com.example.classifyimageassets.data.model.Photo
import com.example.classifyimageassets.data.model.PhotoSession
import com.example.classifyimageassets.data.model.Photoset

interface PhotoRepository {
    suspend fun createSession(name: String): PhotoSession
    suspend fun listSessions(): List<PhotoSession>

    suspend fun createPhotoset(sessionName: String, name: String): Photoset
    suspend fun listPhotosets(sessionName: String): List<Photoset>

    suspend fun addPhoto(sessionName: String, photosetName: String, bytes: ByteArray): Photo
    suspend fun listPhotos(sessionName: String, photosetName: String): List<Photo>
}
