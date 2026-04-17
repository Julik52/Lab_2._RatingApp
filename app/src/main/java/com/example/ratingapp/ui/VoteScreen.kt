package com.example.ratingapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ratingapp.viewmodel.VoteViewModel

@Composable
fun VoteScreen(viewModel: VoteViewModel) {
    val options by viewModel.sortedOptions.collectAsState()
    val leader by viewModel.leader.collectAsState()
    var newOptionText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(
            text = "Голосування",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1F6F5F)
        )

        if (leader != null) {
            Text(
                text = "Лідер: ${leader!!.name} (${leader!!.votes} голосів)",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF1F6F5F)
            )
        } else {
            Text(
                text = "Голосування ще не розпочато",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = newOptionText,
                onValueChange = { newOptionText = it },
                modifier = Modifier.weight(1f),
                label = { Text("Додати варіант...") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF2FA084),
                    focusedLabelColor = Color(0xFF2FA084),
                    cursorColor = Color(0xFF1F6F5F)
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    viewModel.addOption(newOptionText)
                    newOptionText = ""
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1F6F5F)
                )
            ) {
                Text("+ Додати")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(
                items = options,
                key = { it.id }
            ) { option ->
                VoteCard(
                    option = option,
                    isLeader = leader?.id == option.id,
                    onVote = { viewModel.vote(it) }
                )
            }
        }
    }
}