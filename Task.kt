package com.example.studenthelper.model

enum class TaskStatus(val label: String) {
    IN_PROGRESS("Не выполнена"),
    COMPLETED("Выполнена")
}

data class Task(
    val id: Int,
    val title: String,
    val subject: String?,
    val dueDate: String,
    val dueTime: String?,
    val status: TaskStatus
)
