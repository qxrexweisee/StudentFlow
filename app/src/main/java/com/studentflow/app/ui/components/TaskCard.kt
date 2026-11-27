
package com.studentflow.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.studentflow.app.data.database.TaskEntity
import com.studentflow.app.ui.theme.DarkText
import com.studentflow.app.ui.theme.Primary
import com.studentflow.app.ui.theme.SecondaryText
import androidx.compose.material3.IconButton

@Composable
fun TaskCard(
    task: TaskEntity,
    onChecked: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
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
                Text(
                    text = task.emoji,
                    fontSize = 23.sp
                )
            }

            Spacer(modifier = Modifier.width(13.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onEdit() }
            ) {

                Text(
                    text = task.title,
                    color = if (task.completed)
                        SecondaryText else DarkText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = task.subject,
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = when (task.priority) {
                        "HIGH" -> "🔴 Высокий приоритет"
                        "LOW" -> "🟢 Низкий приоритет"
                        else -> "🟡 Средний приоритет"
                    },
                    color = when (task.priority) {
                        "HIGH" -> Color(0xFFD64545)
                        "LOW" -> Color(0xFF299B58)
                        else -> Color(0xFFD99A22)
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (task.completed)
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

            IconButton(
                onClick = {
                    onEdit()
                }
            ) {
                Text(
                    text = "✏️",
                    fontSize = 20.sp
                )
            }

            Text(
                text = "×",
                color = SecondaryText,
                fontSize = 21.sp,
                modifier = Modifier
                    .clickable { onDelete() }
                    .padding(start = 4.dp)
            )
        }
    }
}
