package sriram.offline_firstappwithsynchronization.ui

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch
import sriram.offline_firstappwithsynchronization.data.local.AppDatabase
import sriram.offline_firstappwithsynchronization.data.local.NoteEntity
import sriram.offline_firstappwithsynchronization.repository.NoteRepository

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val notes: LiveData<List<NoteEntity>>

    init {
        val dao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        notes = repository.allNotes
    }

    fun insert(note: NoteEntity) = viewModelScope.launch {
        repository.insert(note)
    }

    fun sync() = viewModelScope.launch {
        repository.syncNotes()
    }
}