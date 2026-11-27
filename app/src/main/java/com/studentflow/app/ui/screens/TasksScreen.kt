
package com.studentflow.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

@Composable
fun TasksScreen(
    tasks: List<TaskEntity>,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit,
    onEdit: (TaskEntity) -> Unit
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

                Text(
                    "✅",
                    fontSize = 30.sp
                )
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
                    },
                    onEdit = {
                        onEdit(task)
                    }
                )

            }
        }
    }
}
