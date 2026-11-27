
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
import java.util.Calendar
import java.util.Locale

private val DialogPrimary = Color(0xFF6655D9)
private val DialogDarkText = Color(0xFF24243A)

@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String, String?, String) -> Unit
) {

    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf<String?>(null) }
    var displayedDate by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("MEDIUM") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                "Новое задание",
                fontWeight = FontWeight.Bold,
                color = DialogDarkText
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
                        if (displayedDate.isBlank())
                            "📅 Выбрать дату сдачи"
                        else
                            "📅 $displayedDate",
                        color = DialogPrimary
                    )
                }

                Text(
                    "Приоритет задания",
                    fontWeight = FontWeight.SemiBold,
                    color = DialogDarkText
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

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
                        displayedDate.ifBlank { "Без срока" },
                        selectedDate,
                        priority
                    )
                }
            ) {
                Text("Добавить", color = DialogPrimary)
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
