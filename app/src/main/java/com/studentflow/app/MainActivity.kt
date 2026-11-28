
package com.studentflow.app

import com.studentflow.app.ui.components.AddTaskDialog
import com.studentflow.app.ui.screens.CalendarScreen
import com.studentflow.app.ui.components.TaskCard
import com.studentflow.app.ui.theme.*
import com.studentflow.app.ui.components.EditTaskDialog
import com.studentflow.app.ui.screens.ProfileScreen
import com.studentflow.app.ui.screens.HomeScreen
import android.os.Bundle
import com.studentflow.app.ui.screens.TasksScreen
import com.studentflow.app.ui.components.BottomNavigation
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import android.Manifest
import android.content.pm.PackageManager
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import android.os.Build
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.studentflow.app.notifications.TaskReminderScheduler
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room.Room
import com.studentflow.app.data.database.StudentFlowDatabase
import com.studentflow.app.data.database.StudentFlowDatabase.Companion.MIGRATION_1_2
import com.studentflow.app.data.database.StudentFlowDatabase.Companion.MIGRATION_2_3
import com.studentflow.app.data.database.TaskEntity
import com.studentflow.app.data.repository.TaskRepository
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            StudentFlowDatabase::class.java,
            "studentflow_database"
        )
            .addMigrations(
                StudentFlowDatabase.MIGRATION_1_2,
                MIGRATION_2_3
            )
            .build()

        setContent {
            MaterialTheme {
                StudentFlowApp(database)
            }
        }
    }
}

@Composable
fun StudentFlowApp(database: StudentFlowDatabase) {


    val repository = remember(database) {
        TaskRepository(database.taskDao())
    }

    val scope = rememberCoroutineScope()

    val context = LocalContext.current

    val notificationPermissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            // Пользователь выбрал, разрешать ли уведомления
        }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permission = Manifest.permission.POST_NOTIFICATIONS

            if (
                ContextCompat.checkSelfPermission(
                    context,
                    permission
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                notificationPermissionLauncher.launch(permission)
            }
        }
    }

    val tasks by repository.allTasks.collectAsState(
        initial = emptyList()
    )

    LaunchedEffect(tasks) {
        TaskReminderScheduler.scheduleAll(
            context,
            tasks
        )
    }

    var selectedTab by remember {
        mutableStateOf("Главная")
    }

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var editingTask by remember {
        mutableStateOf<TaskEntity?>(null)
    }

    // Начальные задачи добавляются только при первом запуске

// Начальные задачи добавляются только один раз
    LaunchedEffect(repository) {

        val preferences = context.getSharedPreferences(
            "studentflow_app",
            Context.MODE_PRIVATE
        )

        val initialTasksCreated = preferences.getBoolean(
            "initial_tasks_created",
            false
        )


        if (!initialTasksCreated) {

            if (repository.getTaskCount() == 0) {

                // Формат даты для базы данных
                val dateFormatter = SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.ROOT
                )

                // Формат даты для отображения в приложении
                val displayFormatter = SimpleDateFormat(
                    "dd.MM.yyyy",
                    Locale.ROOT
                )

                // Расчёт даты относительно сегодняшнего дня
                fun getDemoDate(daysFromToday: Int): Pair<String, String> {
                    val calendar = Calendar.getInstance().apply {
                        add(Calendar.DAY_OF_MONTH, daysFromToday)
                    }

                    return Pair(
                        dateFormatter.format(calendar.time),
                        displayFormatter.format(calendar.time)
                    )
                }

                // Получаем даты демонстрационных заданий
                val today = getDemoDate(0)
                val tomorrow = getDemoDate(1)
                val futureDate = getDemoDate(4)

                // Добавляем демонстрационные задачи
                repository.insertTasks(
                    listOf(
                        TaskEntity(
                            title = "Лабораторная работа №3",
                            subject = "Программирование",
                            deadline = today.second,
                            deadlineDate = today.first,
                            emoji = "💻",
                            colorHex = "#ECE8FF",
                            completed = true
                        ),
                        TaskEntity(
                            title = "Подготовить презентацию",
                            subject = "Английский язык",
                            deadline = tomorrow.second,
                            deadlineDate = tomorrow.first,
                            emoji = "📚",
                            colorHex = "#E1F2FF",
                            completed = true
                        ),
                        TaskEntity(
                            title = "Прочитать главу 5",
                            subject = "Математика",
                            deadline = futureDate.second,
                            deadlineDate = futureDate.first,
                            emoji = "📐",
                            colorHex = "#FFEBD9",
                            completed = false
                        )
                    )
                )
            }

            // Запоминаем, что первоначальная инициализация выполнена
            preferences.edit()
                .putBoolean("initial_tasks_created", true)
                .apply()
        }

    }


    val completedCount = tasks.count {
        it.completed
    }

    Scaffold(
        containerColor = Background,

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showAddDialog = true
                },
                containerColor = Primary,
                contentColor = Color.White
            ) {
                Text("+", fontSize = 28.sp)
            }
        },

        bottomBar = {
            BottomNavigation(
                selectedTab = selectedTab,
                onTabSelected = {
                    selectedTab = it
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (selectedTab) {

                "Главная" -> {
                    HomeScreen(
                        tasks = tasks,
                        completedCount = completedCount,
                        onTasksClick = {
                            selectedTab = "Задачи"
                        },
                        onTaskChecked = { task, checked ->
                            scope.launch {
                                repository.updateTask(
                                    task.copy(completed = checked)
                                )
                            }
                        },
                        onDelete = { task ->
                            TaskReminderScheduler.cancel(context, task.id)

                            scope.launch {
                                repository.deleteTask(task)
                            }
                        },
                        onEdit = { task ->
                            editingTask = task
                        }
                    )
                }

                "Задачи" -> {
                    TasksScreen(
                        tasks = tasks,
                        onTaskChecked = { task, checked ->
                            scope.launch {
                                repository.updateTask(
                                    task.copy(completed = checked)
                                )
                            }
                        },
                        onDelete = { task ->
                            TaskReminderScheduler.cancel(context, task.id)

                            scope.launch {
                                repository.deleteTask(task)
                            }
                        },
                        onEdit = { task ->
                            editingTask = task
                        }
                    )
                }


                "Календарь" -> {
                    CalendarScreen(
                        tasks = tasks,
                        onTaskChecked = { task, checked ->
                            scope.launch {
                                repository.updateTask(
                                    task.copy(completed = checked)
                                )
                            }
                        },
                        onDelete = { task ->
                            TaskReminderScheduler.cancel(context, task.id)

                            scope.launch {
                                repository.deleteTask(task)
                            }
                        },
                        onEdit = { task ->
                            editingTask = task
                        }
                    )
                }


                "Профиль" -> {
                    ProfileScreen(
                        tasks = tasks
                    )
                }
            }
        }
    }



    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = {
                showAddDialog = false
            },
            onAdd = { title, subject, deadline, deadlineDate, priority ->

                scope.launch {
                    repository.insertTask(
                        TaskEntity(
                            title = title,
                            subject = subject,
                            deadline = deadline,
                            deadlineDate = deadlineDate,
                            priority = priority,
                            emoji = "📝",
                            colorHex = "#ECE8FF"
                        )
                    )

                    showAddDialog = false
                }
            }
        )
    }
    editingTask?.let { task ->
        EditTaskDialog(
            task = task,
            onDismiss = {
                editingTask = null
            },
            onSave = { updatedTask ->
                scope.launch {
                    repository.updateTask(updatedTask)
                    editingTask = null
                }
            }
        )
    }


}

