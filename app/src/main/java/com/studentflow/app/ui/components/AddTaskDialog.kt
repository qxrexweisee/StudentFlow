
package com.studentflow.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val DialogPrimary = Color(0xFF6655D9)
private val DialogDarkText = Color(0xFF24243A)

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
                text = "Новое задание",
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
                    color = DialogPrimary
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
