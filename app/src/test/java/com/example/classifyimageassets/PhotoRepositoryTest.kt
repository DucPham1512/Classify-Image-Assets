package com.example.classifyimageassets

import com.example.classifyimageassets.data.datasource.PhotoDataSource
import com.example.classifyimageassets.data.datasource.PhotoSessionDataSource
import com.example.classifyimageassets.data.datasource.PhotosetDataSource
import com.example.classifyimageassets.data.repository.PhotoRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class PhotoRepositoryTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private lateinit var repository: PhotoRepositoryImpl
    private lateinit var baseDir: File

    @Before
    fun setup() {
        baseDir = tempFolder.newFolder("test_photos")
        val sessionDS = PhotoSessionDataSource(baseDir)
        val photosetDS = PhotosetDataSource(baseDir)
        val photoDS = PhotoDataSource(baseDir)
        repository = PhotoRepositoryImpl(sessionDS, photosetDS, photoDS)
    }

    @Test
    fun `test create session and list sessions`() = runBlocking {
        repository.createSession("Summer Trip")
        repository.createSession("Winter Trip")

        val sessions = repository.listSessions()
        assertEquals(2, sessions.size)
        assertTrue(sessions.any { it.name == "Summer Trip" })
        assertTrue(sessions.any { it.name == "Winter Trip" })
    }

    @Test
    fun `test create photoset within session`() = runBlocking {
        val sessionName = "Vacation"
        repository.createSession(sessionName)
        repository.createPhotoset(sessionName, "Day 1")

        val photosets = repository.listPhotosets(sessionName)
        assertEquals(1, photosets.size)
        assertEquals("Day 1", photosets[0].name)
    }

    @Test
    fun `test add and list photos`() = runBlocking {
        val session = "Work"
        val photoset = "Scanned"
        repository.createSession(session)
        repository.createPhotoset(session, photoset)

        val dummyImage = "dummy image content".toByteArray()
        repository.addPhoto(session, photoset, dummyImage)
        repository.addPhoto(session, photoset, dummyImage)

        val photos = repository.listPhotos(session, photoset)
        assertEquals(2, photos.size)
        assertTrue(photos[0].path.endsWith(".jpg"))
    }
}
