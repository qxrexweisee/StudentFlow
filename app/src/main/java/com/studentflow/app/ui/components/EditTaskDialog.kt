
package com.studentflow.app.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.studentflow.app.data.database.TaskEntity
import java.util.Calendar
import java.util.Locale

@Composable
fun EditTaskDialog(
    task: TaskEntity,
    onDismiss: () -> Unit,
    onSave: (TaskEntity) -> Unit
) {

    val context = LocalContext.current

    var title by remember(task.id) {
        mutableStateOf(task.title)
    }

    var subject by remember(task.id) {
        mutableStateOf(task.subject)
    }

    var selectedDate by remember(task.id) {
        mutableStateOf(task.deadlineDate)
    }

    var displayedDate by remember(task.id) {
        mutableStateOf(
            task.deadlineDate?.let {
                try {
                    val parts = it.split("-")
                    "${parts[2]}.${parts[1]}.${parts[0]}"
                } catch (e: Exception) {
                    task.deadline
                }
            } ?: task.deadline
        )
    }

    var priority by remember(task.id) {
        mutableStateOf(task.priority)
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                "Редактировать задание",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF24243A)
            )
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Название задания") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Учебный предмет") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedButton(
                    onClick = {
                        val calendar = Calendar.getInstance()

                        selectedDate?.let {
                            try {
                                val parts = it.split("-")
                                calendar.set(
                                    parts[0].toInt(),
                                    parts[1].toInt() - 1,
                                    parts[2].toInt()
                                )
                            } catch (_: Exception) {
                            }
                        }

                        DatePickerDialog(
                            context,
                            { _, year, month, day ->

                                selectedDate = String.format(
                                    Locale.ROOT,
                                    "%04d-%02d-%02d",
                                    year,
                                    month + 1,
                                    day
                                )

                                displayedDate = String.format(
                                    Locale.ROOT,
                                    "%02d.%02d.%04d",
                                    day,
                                    month + 1,
                                    year
                                )
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "📅 $displayedDate",
                        color = Color(0xFF6655D9)
                    )
                }

                Text(
                    "Приоритет задания",
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF24243A)
                )

                FilterChip(
                    selected = priority == "HIGH",
                    onClick = { priority = "HIGH" },
                    label = { Text("🔴 Высокий") },
                    modifier = Modifier.fillMaxWidth()
                )

                FilterChip(
                    selected = priority == "MEDIUM",
                    onClick = { priority = "MEDIUM" },
                    label = { Text("🟡 Средний") },
                    modifier = Modifier.fillMaxWidth()
                )

                FilterChip(
                    selected = priority == "LOW",
                    onClick = { priority = "LOW" },
                    label = { Text("🟢 Низкий") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },

        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() &&
                        subject.isNotBlank(),

                onClick = {
                    onSave(
                        task.copy(
                            title = title.trim(),
                            subject = subject.trim(),
                            deadline = displayedDate,
                            deadlineDate = selectedDate,
                            priority = priority
                        )
                    )
                }
            ) {
                Text(
                    "Сохранить",
                    color = Color(0xFF6655D9)
                )
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },

        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp)
    )
}
