package com.example.chats_uan.ui.chats

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.chats_uan.R

data class ChatItem(
    val user: String,
    val message: String,
    val date: String,
    val imageRes: Int
)

val sampleChats = listOf(
    ChatItem("Marisol UAN", "What kind of strategy is better?", "11/16/19", R.drawable.ic_user1),
    ChatItem("Karen UAN", "🎤 Mensaje de voz", "11/15/19", R.drawable.ic_user2),

)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column {
            // Encabezado
            TopAppBar(
                title = { Text("Chats") }
            )

            // Lista de chats
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(sampleChats) { chat ->
                    ChatRow(chat)
                }
            }
        }
    }
}

@Composable
fun ChatRow(chat: ChatItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Aquí podrías navegar al detalle */ }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = chat.imageRes),
            contentDescription = "Foto usuario",
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = chat.user, style = MaterialTheme.typography.titleMedium)
            Text(text = chat.message, style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = chat.date, style = MaterialTheme.typography.bodySmall)
    }
}
