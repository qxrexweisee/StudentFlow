
package com.studentflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private val CalendarPrimary = Color(0xFF6655D9)
private val CalendarBackground = Color(0xFFF7F7FC)
private val CalendarDark = Color(0xFF24243A)
private val CalendarSecondary = Color(0xFF89899D)

@Composable
fun CalendarScreen(
    tasks: List<TaskEntity>,
    onTaskChecked: (TaskEntity, Boolean) -> Unit,
    onDelete: (TaskEntity) -> Unit,
    onEdit: (TaskEntity) -> Unit
) {

    val today = remember {
        Calendar.getInstance()
    }

    var displayedMonth by remember {
        mutableStateOf(
            Calendar.getInstance().apply {
                set(Calendar.DAY_OF_MONTH, 1)
            }
        )
    }

    var selectedDate by remember {
        mutableStateOf(formatDate(today))
    }

    val monthFormatter = remember {
        SimpleDateFormat("LLLL yyyy", Locale("ru"))
    }

    val selectedDateFormatter = remember {
        SimpleDateFormat("dd.MM.yyyy", Locale.ROOT)
    }

    val monthTitle = monthFormatter.format(
        displayedMonth.time
    ).replaceFirstChar {
        it.uppercase(Locale("ru"))
    }

    val firstDay = (displayedMonth.get(Calendar.DAY_OF_WEEK) + 5) % 7

    val daysInMonth = displayedMonth.getActualMaximum(
        Calendar.DAY_OF_MONTH
    )

    val calendarCells = buildList<Int?> {
        repeat(firstDay) {
            add(null)
        }

        for (day in 1..daysInMonth) {
            add(day)
        }
    }

    val selectedTasks = tasks.filter {
        it.deadlineDate == selectedDate
    }

    val selectedDateText = remember(selectedDate) {
        try {
            val parsed = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.ROOT
            ).parse(selectedDate)

            selectedDateFormatter.format(parsed!!)
        } catch (e: Exception) {
            selectedDate
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalendarBackground)
            .padding(horizontal = 18.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Мой календарь",
            color = CalendarDark,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Планируй учёбу и следи за дедлайнами",
            color = CalendarSecondary,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    TextButton(
                        onClick = {
                            displayedMonth =
                                (displayedMonth.clone() as Calendar).apply {
                                    add(Calendar.MONTH, -1)
                                }
                        }
                    ) {
                        Text(
                            "‹",
                            color = CalendarPrimary,
                            fontSize = 28.sp
                        )
                    }

                    Text(
                        monthTitle,
                        color = CalendarDark,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    TextButton(
                        onClick = {
                            displayedMonth =
                                (displayedMonth.clone() as Calendar).apply {
                                    add(Calendar.MONTH, 1)
                                }
                        }
                    ) {
                        Text(
                            "›",
                            color = CalendarPrimary,
                            fontSize = 28.sp
                        )
                    }
                }

                val weekDays = listOf(
                    "Пн", "Вт", "Ср", "Чт",
                    "Пт", "Сб", "Вс"
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    weekDays.forEach { day ->
                        Text(
                            text = day,
                            modifier = Modifier.weight(1f),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            color = CalendarSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                calendarCells.chunked(7).forEach { week ->

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        week.forEach { day ->

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(43.dp),
                                contentAlignment = Alignment.Center
                            ) {

                                if (day != null) {

                                    val date = Calendar.getInstance().apply {
                                        set(
                                            displayedMonth.get(Calendar.YEAR),
                                            displayedMonth.get(Calendar.MONTH),
                                            day
                                        )
                                    }

                                    val dateString = formatDate(date)

                                    val isSelected =
                                        dateString == selectedDate

                                    val isToday =
                                        dateString == formatDate(today)

                                    val hasTasks = tasks.any {
                                        it.deadlineDate == dateString
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(35.dp)
                                            .background(
                                                color = if (isSelected)
                                                    CalendarPrimary
                                                else
                                                    Color.Transparent,
                                                shape = CircleShape
                                            )
                                            .clickable {
                                                selectedDate = dateString
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {

                                        Column(
                                            horizontalAlignment =
                                                Alignment.CenterHorizontally
                                        ) {

                                            Text(
                                                text = day.toString(),
                                                color = if (isSelected)
                                                    Color.White
                                                else
                                                    CalendarDark,
                                                fontSize = 13.sp,
                                                fontWeight = if (
                                                    isToday || isSelected
                                                ) FontWeight.Bold
                                                else FontWeight.Normal
                                            )

                                            if (hasTasks && !isSelected) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(4.dp)
                                                        .background(
                                                            CalendarPrimary,
                                                            CircleShape
                                                        )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (week.size < 7) {
                            repeat(7 - week.size) {
                                Spacer(
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                HorizontalDivider(
                    color = CalendarBackground
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "● Дедлайны заданий",
                    color = CalendarPrimary,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Задания на $selectedDateText",
            color = CalendarDark,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (selectedTasks.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("📚", fontSize = 32.sp)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "На эту дату заданий нет",
                        color = CalendarSecondary,
                        fontSize = 13.sp
                    )
                }
            }

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(
                    items = selectedTasks,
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

private fun formatDate(calendar: Calendar): String {
    return String.format(
        Locale.ROOT,
        "%04d-%02d-%02d",
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH) + 1,
        calendar.get(Calendar.DAY_OF_MONTH)
    )
}
