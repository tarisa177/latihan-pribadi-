package ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import data.TaskRepository
import tampilan.TaskListScreen

@Composable
fun LayarUtama(
    repository: TaskRepository,
    onTambah: () -> Unit,
    onBukaDetail: (String) -> Unit
) {
    val tasks by repository.tasks.collectAsState()
    TaskListScreen(
        tasks = tasks,
        onTambah = onTambah,
        onBukaDetail = onBukaDetail
    )
}
