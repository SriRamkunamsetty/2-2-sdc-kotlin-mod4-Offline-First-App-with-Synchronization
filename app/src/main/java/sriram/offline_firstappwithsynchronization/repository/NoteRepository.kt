package sriram.offline_firstappwithsynchronization.repository

import sriram.offline_firstappwithsynchronization.data.local.NoteDao
import sriram.offline_firstappwithsynchronization.data.local.NoteEntity
import sriram.offline_firstappwithsynchronization.data.remote.NoteDto
import sriram.offline_firstappwithsynchronization.data.remote.RetrofitInstance

class NoteRepository(private val dao: NoteDao) {

    val allNotes = dao.getAllNotes()

    suspend fun insert(note: NoteEntity) {
        dao.insert(note)
    }

    suspend fun syncNotes() {
        val unsyncedNotes = dao.getUnsyncedNotes()

        for (note in unsyncedNotes) {
            val dto = NoteDto(note.id, note.title, note.content)
            val response = RetrofitInstance.api.sendNote(dto)

            if (response.isSuccessful) {
                dao.update(note.copy(isSynced = true))
            }
        }
    }
}