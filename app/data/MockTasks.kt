package com.example.studenthelper.data

import com.example.studenthelper.model.Task
import com.example.studenthelper.model.TaskStatus

object MockTasks {

    val subjectsList = listOf(
        "Без предмета",
        "Математический анализ",
        "Физика",
        "История искусств",
        "Английский язык",
        "Программирование",
        "Другое"
    )

    // Набор из 5 тестовых задач (для демонстрации пустого списка замени на emptyList())
    val tasks: List<Task> = listOf(
        Task(
            id = 1,
            title = "Решить интегралы",
            subject = "Математический анализ",
            dueDate = "29 ноября 2026",
            dueTime = "18:00",
            status = TaskStatus.IN_PROGRESS
        ),
        Task(
            id = 2,
            title = "Лабораторная № 3",
            subject = "Физика",
            dueDate = "Сегодня",
            dueTime = "16:00",
            status = TaskStatus.IN_PROGRESS
        ),
        Task(
            id = 3,
            title = "Эссе о модернизме",
            subject = "История искусств",
            dueDate = "2 декабря 2026",
            dueTime = "23:59",
            status = TaskStatus.IN_PROGRESS
        ),
        Task(
            id = 4,
            title = "Подготовить консольный калькулятор на Kotlin",
            subject = "Программирование",
            dueDate = "5 декабря 2026",
            dueTime = null,
            status = TaskStatus.IN_PROGRESS
        ),
        Task(
            id = 5,
            title = "Прочитать главу 6",
            subject = "Английский язык",
            dueDate = "28 ноября 2026",
            dueTime = "12:00",
            status = TaskStatus.COMPLETED
        )
    )
}
