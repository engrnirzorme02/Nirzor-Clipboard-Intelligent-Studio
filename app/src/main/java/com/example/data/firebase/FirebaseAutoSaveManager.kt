package com.example.data.firebase

import android.content.Context
import com.example.data.repository.ClipRepository
import com.example.data.repository.NoteRepository
import com.example.domain.model.ClipItem
import com.example.domain.model.VaultNote
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class CloudSyncState {
  DISABLED,
  DISCONNECTED_LOCAL_FIRST,
  SYNCING,
  SYNCED,
  ERROR
}

data class FirebaseSyncStatus(
  val isAutoSaveEnabled: Boolean = false,
  val state: CloudSyncState = CloudSyncState.DISABLED,
  val lastSyncedTimestamp: Long? = null,
  val syncedClipsCount: Int = 0,
  val syncedNotesCount: Int = 0,
  val pendingQueueCount: Int = 0,
  val statusMessage: String = "Cloud sync disabled",
  val isCloudAvailable: Boolean = false
)

/**
 * Local-only compatibility boundary.
 *
 * This build intentionally performs no network or cloud synchronization. The
 * existing UI contract remains available for a later, separately reviewed,
 * explicitly opted-in cloud implementation.
 */
class FirebaseAutoSaveManager(
  @Suppress("UNUSED_PARAMETER") context: Context,
  @Suppress("UNUSED_PARAMETER") clipRepository: ClipRepository,
  @Suppress("UNUSED_PARAMETER") noteRepository: NoteRepository,
  @Suppress("UNUSED_PARAMETER") scope: CoroutineScope
) {
  private val _syncStatus = MutableStateFlow(
    FirebaseSyncStatus(
      isAutoSaveEnabled = false,
      state = CloudSyncState.DISABLED,
      statusMessage = "Cloud sync disabled (local-only)",
      isCloudAvailable = false
    )
  )
  val syncStatus: StateFlow<FirebaseSyncStatus> = _syncStatus.asStateFlow()

  fun toggleAutoSave(enabled: Boolean) {
    _syncStatus.value = _syncStatus.value.copy(
      isAutoSaveEnabled = false,
      state = CloudSyncState.DISABLED,
      statusMessage = if (enabled) {
        "Cloud sync unavailable; this build remains local-only"
      } else {
        "Cloud sync disabled"
      }
    )
  }

  fun autoSaveClip(clip: ClipItem) = Unit
  fun autoSaveNote(note: VaultNote) = Unit
  fun deleteClipFromCloud(clipId: String) = Unit
  fun deleteNoteFromCloud(noteId: String) = Unit

  suspend fun syncAllToFirebase(): Pair<Int, Int> = 0 to 0
  suspend fun pullFromFirebase(): Pair<Int, Int> = 0 to 0
}
