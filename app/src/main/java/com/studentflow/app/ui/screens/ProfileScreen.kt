
package com.studentflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

private val ProfileBackground = Color(0xFFF7F7FC)
private val ProfilePrimary = Color(0xFF6655D9)
private val ProfileDark = Color(0xFF24243A)
private val ProfileSecondary = Color(0xFF89899D)

@Composable
fun ProfileScreen(
    tasks: List<TaskEntity>
) {

    val totalTasks = tasks.size
    val completedTasks = tasks.count { it.completed }
    val activeTasks = totalTasks - completedTasks

    val highPriorityTasks = tasks.count {
        it.priority == "HIGH" && !it.completed
    }

    val progress = if (totalTasks > 0) {
        completedTasks.toFloat() / totalTasks
    } else {
        0f
    }

    val progressPercent = (progress * 100).toInt()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileBackground),
        contentPadding = PaddingValues(
            horizontal = 22.dp,
            vertical = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {

            Text(
                text = "Мой профиль",
                color = ProfileDark,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Твоё учебное пространство",
                color = ProfileSecondary,
                fontSize = 13.sp
            )
        }

        item {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .background(
                                Color(0xFFECE8FF),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "🎓",
                            fontSize = 43.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Студент",
                        color = ProfileDark,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Добро пожаловать в StudentFlow!",
                        color = ProfileSecondary,
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "STUDENTFLOW",
                        color = ProfilePrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                }
            }
        }

        item {

            Text(
                text = "Моя статистика",
                color = ProfileDark,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "📚",
                    value = totalTasks.toString(),
                    label = "Всего заданий"
                )

                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "✅",
                    value = completedTasks.toString(),
                    label = "Выполнено"
                )
            }
        }

        item {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "📝",
                    value = activeTasks.toString(),
                    label = "Осталось"
                )

                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "🔴",
                    value = highPriorityTasks.toString(),
                    label = "Срочные"
                )
            }
        }

        item {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = ProfilePrimary
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "МОЙ ПРОГРЕСС",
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
                            text = "$progressPercent%",
                            color = Color.White,
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "заданий выполнено",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(
                                bottom = 7.dp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .background(
                                Color.White.copy(alpha = 0.3f),
                                RoundedCornerShape(10.dp)
                            )
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .fillMaxHeight()
                                .background(
                                    Color.White,
                                    RoundedCornerShape(10.dp)
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (totalTasks == 0) {
                            "Добавь первое задание!"
                        } else {
                            "Продолжай двигаться к своим целям! ✨"
                        },
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }
        }

        item {

            Text(
                text = "О приложении",
                color = ProfileDark,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileOption(
                emoji = "🔔",
                title = "Уведомления",
                subtitle = "Напоминания о дедлайнах"
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileOption(
                emoji = "📅",
                title = "Календарь",
                subtitle = "Учебные события и сроки"
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileOption(
                emoji = "⚙️",
                title = "Настройки",
                subtitle = "Настройки приложения"
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileOption(
                emoji = "ℹ️",
                title = "О приложении",
                subtitle = "StudentFlow — версия 1.0"
            )
        }

        item {

            Text(
                text = "StudentFlow © 2026",
                color = ProfileSecondary,
                fontSize = 11.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    emoji: String,
    value: String,
    label: String
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {

            Text(
                text = emoji,
                fontSize = 23.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                color = ProfilePrimary,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = label,
                color = ProfileSecondary,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun ProfileOption(
    emoji: String,
    title: String,
    subtitle: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = emoji,
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                color = ProfileDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                color = ProfileSecondary,
                fontSize = 11.sp
            )
        }

        Text(
            text = "›",
            color = ProfileSecondary,
            fontSize = 25.sp
        )
    }
}
