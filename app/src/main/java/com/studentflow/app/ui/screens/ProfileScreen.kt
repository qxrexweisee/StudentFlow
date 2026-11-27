
package com.studentflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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

private val ProfileBackground = Color(0xFFF7F7FC)
private val ProfilePrimary = Color(0xFF6655D9)
private val ProfileDark = Color(0xFF24243A)
private val ProfileSecondary = Color(0xFF89899D)

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileBackground)
            .padding(horizontal = 22.dp)
    ) {

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Мой профиль",
            color = ProfileDark,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Управляй своим учебным пространством",
            color = ProfileSecondary,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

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
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(
                            Color(0xFFECE8FF),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🎓",
                        fontSize = 45.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Студент",
                    color = ProfileDark,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Добро пожаловать в StudentFlow!",
                    color = ProfileSecondary,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "STUDENTFLOW",
                    color = ProfilePrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        Text(
            text = "Моё пространство",
            color = ProfileDark,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileOption(
            emoji = "📚",
            title = "Мои учебные задачи",
            subtitle = "Управление заданиями"
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileOption(
            emoji = "📅",
            title = "Мой календарь",
            subtitle = "Учебные события и дедлайны"
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileOption(
            emoji = "⚙️",
            title = "Настройки",
            subtitle = "Настройки приложения"
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileOption(
            emoji = "ℹ️",
            title = "О приложении",
            subtitle = "StudentFlow — версия 1.0"
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "StudentFlow © 2026",
            color = ProfileSecondary,
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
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
