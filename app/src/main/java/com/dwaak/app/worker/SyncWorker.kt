package com.dwaak.app.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.dwaak.app.data.repository.SyncRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val syncRepository: SyncRepository
) : CoroutineWorker(context, params) {

    companion object {
        const val WORK_NAME = "sync_work"
    }

    override suspend fun doWork(): Result {
        return try {
            val drugsResult = syncRepository.syncDrugs()
            val prescriptionsResult = syncRepository.syncPrescriptions()

            if (drugsResult.isSuccess || prescriptionsResult.isSuccess) {
                Result.success()
            } else {
                Result.retry()
            }
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
