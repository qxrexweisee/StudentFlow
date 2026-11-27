
package com.studentflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import com.studentflow.app.data.database.TaskEntity
import com.studentflow.app.data.repository.TaskRepository
import kotlinx.coroutines.launch

private val Background = Color(0xFFF7F7FC)
private val Primary = Color(0xFF6655D9)
private val DarkText = Color(0xFF24243A)
private val SecondaryText = Color(0xFF89899D)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            StudentFlowDatabase::class.java,
            "studentflow_database"
        ).build()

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

    val tasks by repository.allTasks.collectAsState(
        initial = emptyList()
    )

    var selectedTab by remember {
        mutableStateOf("Главная")
    }

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    // Начальные задачи добавляются только при первом запуске
    LaunchedEffect(repository) {
        if (repository.getTaskCount() == 0) {
            repository.insertTasks(
                listOf(
                    TaskEntity(
                        title = "Лабораторная работа №3",
                        subject = "Программирование",
                        deadline = "Сегодня, 18:00",
                        emoji = "💻",
                        colorHex = "#ECE8FF",
                        completed = true
                    ),
                    TaskEntity(
                        title = "Подготовить презентацию",
                        subject = "Английский язык",
                        deadline = "Завтра, 12:00",
                        emoji = "📚",
                        colorHex = "#E1F2FF",
                        completed = true
                    ),
                    TaskEntity(
                        title = "Прочитать главу 5",
                        subject = "Математика",
                        deadline = "30 ноября",
                        emoji = "📐",
                        colorHex = "#FFEBD9",
                        completed = false
                    )
                )
            )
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
                            scope.launch {
                                repository.deleteTask(task)
                            }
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
                            scope.launch {
                                repository.deleteTask(task)
                            }
                        }
                    )
                }

                "Календарь" -> {
                    PlaceholderScreen(
                        title = "Календарь",
                        description = "Здесь появится календарь учебных дедлайнов."
                    )
                }

                else -> {
                    PlaceholderScreen(
                        title = "Профиль",
                        description = "Здесь появятся настройки профиля."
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
            onAdd = { title, subject, deadline ->

                scope.launch {
                    repository.insertTask(
                        TaskEntity(
                            title = title,
                            subject = subject,
                            deadline = deadline,
                            emoji = "📝",
                            colorHex = "#ECE8FF"
                        )
                    )

                    showAddDialog = false
                }
            }
        )
    }
}

@Composable
fun HomeScreen(
    tasks: List<TaskEntity>,
    completedCount: Int,
    onTasksClick: () -> Unit,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit
) {

    val totalCount = tasks.size

    val progress = if (totalCount > 0) {
        completedCount.toFloat() / totalCount
    } else {
        0f
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp)
    ) {

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {
                Text(
                    "STUDENTFLOW",
                    color = Primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Text(
                    "Привет, студент! 👋",
                    color = DarkText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Давай продуктивно проведём день",
                    color = SecondaryText,
                    fontSize = 13.sp
                )
            }

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        Color(0xFFE9E5FF),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("🎓", fontSize = 25.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Primary
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    "ТВОЙ ПРОГРЕСС",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    verticalAlignment = Alignment.Bottom
                ) {

                    Text(
                        "$completedCount",
                        color = Color.White,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        " / $totalCount задач выполнено",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(
                            bottom = 7.dp,
                            start = 6.dp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.25f)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Продолжай в том же духе! ✨",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "Мои задачи",
                color = DarkText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Все задачи →",
                color = Primary,
                fontSize = 13.sp,
                modifier = Modifier.clickable {
                    onTasksClick()
                }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {

            items(
                items = tasks,
                key = { it.id }
            ) { task ->

                TaskCard(
                    task = task,
                    onChecked = {
                        onTaskChecked(task, it)
                    },
                    onDelete = {
                        onDelete(task)
                    }
                )
            }
        }
    }
}

@Composable
fun TasksScreen(
    tasks: List<TaskEntity>,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit
) {

    val completedCount = tasks.count {
        it.completed
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp)
    ) {

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            "Мои задачи",
            color = DarkText,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Все твои учебные задания в одном месте",
            color = SecondaryText,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFECE8FF)
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(
                        "Выполнено",
                        color = SecondaryText,
                        fontSize = 12.sp
                    )

                    Text(
                        "$completedCount из ${tasks.size}",
                        color = Primary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text("✅", fontSize = 30.sp)
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            "СПИСОК ЗАДАНИЙ",
            color = SecondaryText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (tasks.isEmpty()) {
            Text(
                "Пока нет задач. Нажми +, чтобы добавить первую!",
                color = SecondaryText,
                modifier = Modifier.padding(vertical = 24.dp)
            )
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(
                items = tasks,
                key = { it.id }
            ) { task ->

                TaskCard(
                    task = task,
                    onChecked = {
                        onTaskChecked(task, it)
                    },
                    onDelete = {
                        onDelete(task)
                    }
                )
            }
        }
    }
}

@Composable
fun TaskCard(
    task: TaskEntity,
    onChecked: (Boolean) -> Unit,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        Color(
                            android.graphics.Color.parseColor(
                                task.colorHex
                            )
                        ),
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(task.emoji, fontSize = 23.sp)
            }

            Spacer(modifier = Modifier.width(13.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    task.title,
                    color = if (task.completed)
                        SecondaryText else DarkText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    task.subject,
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    if (task.completed)
                        "Выполнено"
                    else
                        "◷  ${task.deadline}",
                    color = Primary,
                    fontSize = 11.sp
                )
            }

            Checkbox(
                checked = task.completed,
                onCheckedChange = onChecked,
                colors = CheckboxDefaults.colors(
                    checkedColor = Primary
                )
            )

            Text(
                "×",
                color = SecondaryText,
                fontSize = 21.sp,
                modifier = Modifier
                    .clickable {
                        onDelete()
                    }
                    .padding(start = 4.dp)
            )
        }
    }
}

@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String) -> Unit
) {

    var title by remember {
        mutableStateOf("")
    }

    var subject by remember {
        mutableStateOf("")
    }

    var deadline by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                "Новое задание",
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = {
                        Text("Название задания")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = {
                        Text("Учебный предмет")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = deadline,
                    onValueChange = { deadline = it },
                    label = {
                        Text("Срок сдачи")
                    },
                    placeholder = {
                        Text("Например: 30 ноября, 18:00")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },

        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() &&
                        subject.isNotBlank(),
                onClick = {
                    onAdd(
                        title.trim(),
                        subject.trim(),
                        deadline.trim().ifBlank {
                            "Без срока"
                        }
                    )
                }
            ) {
                Text(
                    "Добавить",
                    color = Primary
                )
            }
        },

        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Отмена")
            }
        },

        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun PlaceholderScreen(
    title: String,
    description: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            title,
            color = DarkText,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            description,
            color = SecondaryText,
            fontSize = 14.sp
        )
    }
}

@Composable
fun BottomNavigation(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {

    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 13.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            NavigationItem(
                "⌂",
                "Главная",
                selectedTab,
                onTabSelected
            )

            NavigationItem(
                "▤",
                "Задачи",
                selectedTab,
                onTabSelected
            )

            NavigationItem(
                "▦",
                "Календарь",
                selectedTab,
                onTabSelected
            )

            NavigationItem(
                "●",
                "Профиль",
                selectedTab,
                onTabSelected
            )
        }
    }
}

@Composable
fun NavigationItem(
    icon: String,
    label: String,
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {

    val selected = selectedTab == label

    Column(
        modifier = Modifier
            .clickable {
                onTabSelected(label)
            }
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            icon,
            color = if (selected) Primary else SecondaryText,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            label,
            color = if (selected) Primary else SecondaryText,
            fontSize = 10.sp,
            fontWeight = if (selected)
                FontWeight.Bold
            else
                FontWeight.Normal
        )
    }
}
