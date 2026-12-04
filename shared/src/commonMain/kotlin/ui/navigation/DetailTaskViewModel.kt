package ui.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import model.Task

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val task: Task) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailTaskViewModel(repository: TaskRepository, id: String) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = repository.tasks
        .map { daftar ->
            val task = daftar.firstOrNull { it.id == id }
            if (task == null) DetailUiState.TidakDitemukan else DetailUiState.Ada(task)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)
}
