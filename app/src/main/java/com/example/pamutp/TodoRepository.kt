package com.example.pamutp

import androidx.compose.runtime.mutableStateListOf

object TodoRepository {

    val todos = mutableStateListOf<TodoItem>()

    fun addTodo(title: String, description: String) {
        todos.add(
            TodoItem(
                id = System.currentTimeMillis().toString(),
                title = title,
                description = description,
                isCompleted = false
            )
        )
    }

    fun deleteTodo(id: String) {
        todos.removeAll { it.id == id }
    }

    fun getTodoById(id: String): TodoItem? {
        return todos.find { it.id == id }
    }
}