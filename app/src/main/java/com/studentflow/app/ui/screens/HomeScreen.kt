
package com.studentflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.studentflow.app.data.database.TaskEntity
import com.studentflow.app.ui.components.TaskCard
import com.studentflow.app.ui.theme.Background
import com.studentflow.app.ui.theme.Primary
import com.studentflow.app.ui.theme.DarkText
import com.studentflow.app.ui.theme.SecondaryText

@Composable
fun HomeScreen(
    tasks: List<TaskEntity>,
    completedCount: Int,
    onTasksClick: () -> Unit,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit,
    onEdit: (TaskEntity) -> Unit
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
            .background(Background)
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
                    },
                    onEdit = {
                        onEdit(task)
                    }

                )
            }
        }
    }
}
