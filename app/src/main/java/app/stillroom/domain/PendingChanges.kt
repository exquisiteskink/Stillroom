package app.stillroom.domain

import kotlinx.coroutines.flow.StateFlow

data class PendingChange(
    val clientOperationId: String,
    val method: String,
    val path: String,
    val state: String,
    val detail: String?,
    val serverStateRead: Boolean,
)

/** What the user verified after checking an uncertain operation in Grocy. */
enum class PendingResolution { ConfirmApplied, Retry, Dismiss }

interface PendingChangesRepository {
    val state: StateFlow<AccountState>
    suspend fun pendingChanges(): List<PendingChange>
    suspend fun reconcileMutation(id: String)
    suspend fun resolveMutation(id: String, resolution: PendingResolution)
}

class ManagePendingChanges(private val repository: PendingChangesRepository) {
    val accounts = repository.state
    suspend fun list() = repository.pendingChanges()
    suspend fun reconcile(id: String) = repository.reconcileMutation(id)
    suspend fun resolve(id: String, resolution: PendingResolution) = repository.resolveMutation(id, resolution)
}
