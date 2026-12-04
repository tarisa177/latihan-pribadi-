package ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.Task
import model.TaskStatus

@Composable
fun DetailTugasScreen(state: DetailUiState, onKembali: () -> Unit, onUbah: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = onKembali) { Text("← Kembali ke daftar") }
        when (state) {
            DetailUiState.Memuat -> Text("Memuat detail tugas...")
            DetailUiState.TidakDitemukan -> Text("Tugas tidak ditemukan", style = MaterialTheme.typography.headlineSmall)
            is DetailUiState.Ada -> {
                val task = state.task
                Text("Detail Tugas", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF6F3EA))) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(task.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("Mata kuliah: ${task.course.name}")
                        Text("Deadline: ${task.deadline}")
                        Text("Status: ${labelStatus(task.status)}")
                        task.description?.let { Text("Deskripsi: $it") }
                    }
                }
                Button(onClick = onUbah) { Text("Tambah tugas lain") }
            }
        }
    }
}

private fun labelStatus(status: TaskStatus): String = when (status) {
    TaskStatus.Pending -> "Belum Selesai"
    TaskStatus.InProgress -> "Sedang Dikerjakan"
    TaskStatus.Completed -> "Selesai"
}

@Composable
fun AsistenScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Asisten TemanTugas", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Fitur asisten akan dikembangkan pada modul berikutnya.")
        Text("Untuk sekarang, kamu bisa mencatat tugas melalui tab Beranda.")
    }
}

@Composable
fun ProfilScreen() {
    val anggota = listOf(
        "Rakha Daffa Tama Truski — 124140196",
        "Tarisa Menova — 124140039",
        "Regina Cahyani Putri — 124140063",
        "Raymond Kolose Nathanael Simbolon — 124140186"
    )
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Profil Kelompok", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("TemanTugas", style = MaterialTheme.typography.titleLarge, color = Color(0xFF567568))
        Text("Aplikasi pengingat tugas kuliah untuk mencatat tugas dan deadline pengumpulan.")
        Spacer(Modifier.height(4.dp))
        Text("Anggota Kelompok", fontWeight = FontWeight.Bold)
        anggota.forEach { Text("• $it") }
    }
}
