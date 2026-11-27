
package com.studentflow.app.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.studentflow.app.data.database.TaskEntity
import com.studentflow.app.ui.components.TaskCard
import com.studentflow.app.ui.theme.Primary
import com.studentflow.app.ui.theme.DarkText
import com.studentflow.app.ui.theme.SecondaryText
import java.util.Locale

@Composable
fun TasksScreen(
    tasks: List<TaskEntity>,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit,
    onEdit: (TaskEntity) -> Unit
) {

    var searchQuery by remember {
        mutableStateOf("")
    }

    var selectedStatus by remember {
        mutableStateOf("Все")
    }

    var selectedSubject by remember {
        mutableStateOf("Все")
    }

    var selectedSort by remember {
        mutableStateOf("По умолчанию")
    }

    var sortMenuExpanded by remember {
        mutableStateOf(false)
    }

    val completedCount = tasks.count {
        it.completed
    }

    val subjects = remember(tasks) {
        listOf("Все") + tasks
            .map { it.subject }
            .distinct()
            .sorted()
    }

    val filteredTasks = tasks
        .filter { task ->
            task.title.contains(
                searchQuery.trim(),
                ignoreCase = true
            ) || task.subject.contains(
                searchQuery.trim(),
                ignoreCase = true
            )
        }
        .filter { task ->
            when (selectedStatus) {
                "Активные" -> !task.completed
                "Выполненные" -> task.completed
                else -> true
            }
        }
        .filter { task ->
            selectedSubject == "Все" ||
                    task.subject == selectedSubject
        }

    val displayedTasks = when (selectedSort) {

        "По приоритету" -> filteredTasks.sortedBy {
            when (it.priority) {
                "HIGH" -> 0
                "MEDIUM" -> 1
                "LOW" -> 2
                else -> 3
            }
        }

        "По дате" -> filteredTasks.sortedWith(
            compareBy<TaskEntity> {
                it.deadlineDate == null
            }.thenBy {
                it.deadlineDate ?: "9999-12-31"
            }
        )

        "По названию" -> filteredTasks.sortedBy {
            it.title.lowercase(Locale.ROOT)
        }

        else -> filteredTasks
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

        Spacer(modifier = Modifier.height(18.dp))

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

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                searchQuery = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Поиск заданий...")
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "СТАТУС ЗАДАНИЙ",
            color = SecondaryText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            listOf(
                "Все",
                "Активные",
                "Выполненные"
            ).forEach { status ->

                FilterChip(
                    selected = selectedStatus == status,
                    onClick = {
                        selectedStatus = status
                    },
                    label = {
                        Text(status)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "УЧЕБНЫЙ ПРЕДМЕТ",
            color = SecondaryText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            subjects.forEach { subject ->

                FilterChip(
                    selected = selectedSubject == subject,
                    onClick = {
                        selectedSubject = subject
                    },
                    label = {
                        Text(subject)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "СПИСОК ЗАДАНИЙ",
                color = SecondaryText,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Box {

                TextButton(
                    onClick = {
                        sortMenuExpanded = true
                    }
                ) {
                    Text(
                        "↕ $selectedSort",
                        color = Primary,
                        fontSize = 12.sp
                    )
                }

                DropdownMenu(
                    expanded = sortMenuExpanded,
                    onDismissRequest = {
                        sortMenuExpanded = false
                    }
                ) {

                    listOf(
                        "По умолчанию",
                        "По приоритету",
                        "По дате",
                        "По названию"
                    ).forEach { option ->

                        DropdownMenuItem(
                            text = {
                                Text(option)
                            },
                            onClick = {
                                selectedSort = option
                                sortMenuExpanded = false
                            }
                        )
                    }
                }
            }
        }

        Text(
            "Найдено: ${displayedTasks.size}",
            color = SecondaryText,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (displayedTasks.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("🔎", fontSize = 34.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Задания не найдены",
                    color = SecondaryText,
                    fontSize = 14.sp
                )
            }

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {

                items(
                    items = displayedTasks,
                    key = { it.id }
                ) { task ->

                    TaskCard(
                        task = task,
                        onChecked = {
                            onTaskChecked(task, it)
                        },
                        onDelete = {
                            onDelete(task)
                        },
                        onEdit = {
                            onEdit(task)
                        }
                    )
                }
            }
        }
    }
}
