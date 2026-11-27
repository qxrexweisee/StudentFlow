
package com.studentflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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

private val CalendarBackground = Color(0xFFF7F7FC)
private val CalendarPrimary = Color(0xFF6655D9)
private val CalendarDark = Color(0xFF24243A)
private val CalendarSecondary = Color(0xFF89899D)

@Composable
fun CalendarScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalendarBackground)
            .padding(22.dp)
    ) {

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Мой календарь",
            color = CalendarDark,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Планируй учёбу и следи за дедлайнами",
            color = CalendarSecondary,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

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

                Text(
                    text = "📅",
                    fontSize = 48.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Календарь дедлайнов",
                    color = CalendarDark,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Здесь будут отображаться учебные задания, даты сдачи и предстоящие события.",
                    color = CalendarSecondary,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "СКОРО",
                    color = CalendarPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    modifier = Modifier
                        .background(
                            Color(0xFFECE8FF),
                            RoundedCornerShape(50.dp)
                        )
                        .padding(
                            horizontal = 20.dp,
                            vertical = 9.dp
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Что появится в календаре",
            color = CalendarDark,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        CalendarFeature("🗓️", "Просмотр заданий по датам")

        Spacer(modifier = Modifier.height(12.dp))

        CalendarFeature("⏰", "Контроль сроков сдачи")

        Spacer(modifier = Modifier.height(12.dp))

        CalendarFeature("📚", "Учебные события и занятия")
    }
}

@Composable
private fun CalendarFeature(
    emoji: String,
    title: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(15.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = emoji,
            fontSize = 23.sp
        )

        Spacer(modifier = Modifier.width(13.dp))

        Text(
            text = title,
            color = CalendarDark,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
