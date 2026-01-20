¿Dónde ubicar el Worker?
En tu estructura actual, lo ideal sería crear un nuevo paquete dentro de data:

Code
data
└── worker
└── SyncWorker.kt
Este paquete puede contener:

SyncWorker.kt: el Worker que sincroniza tareas pendientes con la API.

WorkerUtils.kt: funciones auxiliares para configurar o lanzar el Worker.

WorkerModule.kt: si usas Hilt, aquí puedes proveer el WorkerFactory.

⚙️ Configuración básica del Worker
1. Clase del Worker

@HiltWorker
class SyncWorker @AssistedInject constructor(
@Assisted context: Context,
@Assisted params: WorkerParameters,
private val repository: TaskRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        repository.syncPendingTasks()
        return Result.success()
    }
}

2. Lanzamiento del Worker
   Puedes lanzar el Worker desde el ViewModel, desde el Application, o desde un BroadcastReceiver cuando hay conexión:

val request = PeriodicWorkRequestBuilder<SyncWorker>(15, TimeUnit.MINUTES)
.setConstraints(
Constraints.Builder()
.setRequiredNetworkType(NetworkType.CONNECTED)
.build()
)
.build()

WorkManager.getInstance(context).enqueueUniquePeriodicWork(
"SyncWorker",
ExistingPeriodicWorkPolicy.KEEP,
request
)

🧩 Si usas Hilt: configuración extra
3. WorkerFactory personalizada

@Singleton
class MyWorkerFactory @Inject constructor(
private val workerFactoryMap: Map<Class<out ListenableWorker>, @JvmSuppressWildcards ChildWorkerFactory>
) : WorkerFactory() {
override fun createWorker(...) = ...
}

4. Módulo para Hilt

@Module
@InstallIn(SingletonComponent::class)
abstract class WorkerModule {
@Binds
abstract fun bindWorkerFactory(factory: MyWorkerFactory): WorkerFactory
}


¿Por qué en data.worker?
El Worker no pertenece al dominio, porque no representa lógica de negocio.

Tampoco va en ui, porque no tiene interacción directa con la interfaz.

Es parte de la infraestructura de datos, como Room, Retrofit, etc.

Por eso, data.worker es el lugar más limpio y coherente.