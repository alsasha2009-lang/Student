package com.example.studenthelper

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studenthelper.data.MockTasks
import com.example.studenthelper.ui.screens.CreateTaskScreen
import com.example.studenthelper.ui.screens.TaskDetailScreen
import com.example.studenthelper.ui.screens.TaskListScreen
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val locale = Locale.forLanguageTag("ru")
        Locale.setDefault(locale)
        val config = Configuration(newBase.resources.configuration)
        config.setLocale(locale)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                val tasks = MockTasks.tasks

                NavHost(
                    navController = navController,
                    startDestination = "task_list"
                ) {
                    composable("task_list") {
                        TaskListScreen(
                            tasks = tasks,
                            onTaskClick = { taskId ->
                                navController.navigate("task_detail/$taskId")
                            },
                            onAddClick = {
                                navController.navigate("create_task")
                            }
                        )
                    }

                    composable("create_task") {
                        CreateTaskScreen(
                            onSaveClick = { navController.popBackStack() },
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = "task_detail/{taskId}",
                        arguments = listOf(navArgument("taskId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val taskId = backStackEntry.arguments?.getInt("taskId")
                        val selectedTask = tasks.find { it.id == taskId }

                        TaskDetailScreen(
                            task = selectedTask,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
