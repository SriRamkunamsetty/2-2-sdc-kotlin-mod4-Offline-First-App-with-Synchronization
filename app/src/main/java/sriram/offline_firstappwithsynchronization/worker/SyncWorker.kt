package sriram.offline_firstappwithsynchronization.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import sriram.offline_firstappwithsynchronization.data.local.AppDatabase
import sriram.offline_firstappwithsynchronization.repository.NoteRepository

class SyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val dao = AppDatabase.getDatabase(applicationContext).noteDao()
        val repo = NoteRepository(dao)
        repo.syncNotes()
        return Result.success()
    }
}