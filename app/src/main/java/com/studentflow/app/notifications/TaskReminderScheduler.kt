
package com.studentflow.app.notifications

import android.content.Context
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.studentflow.app.data.database.TaskEntity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

object TaskReminderScheduler {

    private fun workName(taskId: Int): String {
        return "studentflow_reminder_$taskId"
    }

    fun schedule(
        context: Context,
        task: TaskEntity
    ) {

        cancel(context, task.id)

        if (task.completed) return

        val deadline = task.deadlineDate ?: return

        val reminderTime = try {
            val formatter = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.ROOT
            ).apply {
                isLenient = false
                timeZone = TimeZone.getDefault()
            }

            val deadlineDate = formatter.parse(deadline)
                ?: return

            Calendar.getInstance().apply {
                time = deadlineDate
                add(Calendar.DAY_OF_MONTH, -1)
                set(Calendar.HOUR_OF_DAY, 12)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

        } catch (e: Exception) {
            return
        }

        val delay = reminderTime - System.currentTimeMillis()

        if (delay <= 0) return

        val inputData = Data.Builder()
            .putInt("taskId", task.id)
            .putString("title", task.title)
            .putString("subject", task.subject)
            .build()

        val request = OneTimeWorkRequestBuilder<TaskReminderWorker>()
            .setInputData(inputData)
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            workName(task.id),
            ExistingWorkPolicy.REPLACE,
            request
        )
    }

    fun cancel(context: Context, taskId: Int) {
        WorkManager.getInstance(context)
            .cancelUniqueWork(workName(taskId))
    }

    fun scheduleAll(
        context: Context,
        tasks: List<TaskEntity>
    ) {
        tasks.forEach { task ->
            schedule(context, task)
        }
    }
}
