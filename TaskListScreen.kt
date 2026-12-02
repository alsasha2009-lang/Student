package com.example.studenthelper.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studenthelper.model.Task
import com.example.studenthelper.model.TaskStatus
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TaskListScreen(
    tasks: List<Task>,
    onTaskClick: (Int) -> Unit,
    onAddClick: () -> Unit
) {
    var currentMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            currentMillis = System.currentTimeMillis()
            delay(10_000L)
        }
    }

    val ruLocale = remember { Locale.forLanguageTag("ru") }
    val dateFormatter = remember { SimpleDateFormat("EEEE, d MMMM", ruLocale) }
    val formattedDate = remember(currentMillis) {
        dateFormatter.format(Date(currentMillis)).replaceFirstChar { it.titlecase(ruLocale) }
    }

    Scaffold(
        containerColor = Color(0xFFF6F8FC),
        floatingActionButton = {
            if (tasks.isNotEmpty()) {
                FloatingActionButton(
                    onClick = onAddClick,
                    shape = CircleShape,
                    containerColor = Color(0xFF3366FF),
                    contentColor = Color.White
                ) {
                    Text("+", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = formattedDate, fontSize = 13.sp, color = Color(0xFF7B8794))
            Text(
                text = "Мои задачи",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2933)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFEBF1FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Один шаг за другим",
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF2B59FF),
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Все учебные планы в одном месте",
                        color = Color(0xFF52606D),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (tasks.isEmpty()) {
                EmptyTasksState(
                    message = "Список пуст",
                    onAddClick = onAddClick
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(tasks, key = { it.id }) { task ->
                        TaskCard(
                            task = task,
                            onClick = { onTaskClick(task.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TaskCard(task: Task, onClick: () -> Unit) {
    val isCompleted = task.status == TaskStatus.COMPLETED
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = task.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isCompleted) Color(0xFF9AA5B1) else Color(0xFF1F2933),
                textDecoration = if (isCompleted) TextDecoration.LineThrough else null,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = task.subject ?: "Без предмета",
                fontSize = 13.sp,
                color = Color(0xFF7B8794)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val dateTimeText = if (!task.dueTime.isNullOrBlank()) {
                    "${task.dueDate} • ${task.dueTime}"
                } else {
                    task.dueDate
                }
                Text(text = dateTimeText, fontSize = 12.sp, color = Color(0xFF7B8794))

                val badgeBg = if (isCompleted) Color(0xFFE3F9E5) else Color(0xFFEBF1FF)
                val badgeText = if (isCompleted) Color(0xFF1F7A33) else Color(0xFF2B59FF)
                Box(
                    modifier = Modifier
                        .background(badgeBg, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = task.status.label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = badgeText
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyTasksState(message: String, onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            fontSize = 16.sp,
            color = Color(0xFF52606D),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3366FF)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Добавить задачу")
        }
    }
}
