package com.example.todolistwithroom.data.worker

//@HiltWorker
//class SyncWorker @AssistedInject constructor(
//    @Assisted context: Context,
//    @Assisted params: WorkerParameters,
//    private val repository: TaskRepository
//) : CoroutineWorker(context, params) {
//
//    override suspend fun doWork(): Result {
//        repository.syncPendingTasks()
//        return Result.success()
//    }
//}


//Puedes lanzar el Worker desde el ViewModel, desde el Application, o desde un BroadcastReceiver cuando hay conexión:

//val request = PeriodicWorkRequestBuilder<SyncWorker>(15, TimeUnit.MINUTES)
//    .setConstraints(
//        Constraints.Builder()
//            .setRequiredNetworkType(NetworkType.CONNECTED)
//            .build()
//    )
//    .build()
//
//WorkManager.getInstance(context).enqueueUniquePeriodicWork(
//"SyncWorker",
//ExistingPeriodicWorkPolicy.KEEP,
//request
//)
