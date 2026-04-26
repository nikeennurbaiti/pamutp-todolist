package com.example.pamutp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    todoId: String
) {
    val todo = TodoRepository.getTodoById(todoId)

    if (todo == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Data tidak ditemukan")
        }
        return
    }

    var title by remember(todo.id) { mutableStateOf(todo.title) }
    var description by remember(todo.id) { mutableStateOf(todo.description) }
    var isCompleted by remember(todo.id) { mutableStateOf(todo.isCompleted) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Detail Tugas") })
        },
        floatingActionButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

                FloatingActionButton(
                    onClick = {
                        TodoRepository.deleteTodo(todo.id)
                        navController.popBackStack()
                    },
                    containerColor = MaterialTheme.colorScheme.error
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                }

                FloatingActionButton(
                    onClick = {
                        todo.title = title
                        todo.description = description
                        todo.isCompleted = isCompleted
                        navController.popBackStack()
                    }
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Judul") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Deskripsi") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Selesai")

                Switch(
                    checked = isCompleted,
                    onCheckedChange = { isCompleted = it }
                )
            }
        }
    }
}