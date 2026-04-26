package com.example.pamutp

data class TodoItem(
    val id: String,
    var title: String,
    var description: String,
    var isCompleted: Boolean
)