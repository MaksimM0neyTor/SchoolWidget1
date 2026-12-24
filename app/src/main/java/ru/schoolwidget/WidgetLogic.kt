package ru.schoolwidget

import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object WidgetLogic {
    fun update(context: Context, views: RemoteViews) {
        val now = LocalDateTime.now()
        val date = now.toLocalDate()
        val dayName = when (date.dayOfWeek.value) {
            1 -> "Понедельник"
            2 -> "Вторник"
            3 -> "Среда"
            4 -> "Четверг"
            5 -> "Пятница"
            6 -> "Суббота"
            else -> "Воскресенье"
        }
        val dateText = "$dayName • ${date.format(DateTimeFormatter.ofPattern("d MMMM"))}"
        views.setTextViewText(R.id.day_line, dateText)

        if (Schedule.isHoliday(date)) {
            showStatus(views, "Праздничный выходной", "Занятий нет", "Сегодня уроков нет", "—", "Отдых")
            return
        }

        val lessons = Schedule.week[date.dayOfWeek]
        if (lessons.isNullOrEmpty()) {
            showStatus(views, "Сегодня выходной", "Отдыхай", "Занятий нет", "—", "Выходной")
            return
        }

        val nowTime = now.toLocalTime()
        val current = lessons.firstOrNull { !nowTime.isBefore(it.start) && nowTime.isBefore(it.end) }
        val next = lessons.firstOrNull { nowTime.isBefore(it.start) }

        if (current != null) {
            val minutesLeft = ChronoUnit.MINUTES.between(now, date.atTime(current.end)).coerceAtLeast(0)
            views.setTextViewText(R.id.current_label, "СЕЙЧАС УРОК")
            setCurrentLesson(views, current)
            views.setTextViewText(R.id.countdown, "До конца: ${Schedule.formatDuration(minutesLeft)}")

            if (next != null) {
                setNextLesson(views, next)
            } else {
                setNextPanel(views, "На сегодня всё", "", "Отдыхай")
            }
            return
        }

        if (next != null) {
            val minutesUntil = ChronoUnit.MINUTES.between(now, date.atTime(next.start)).coerceAtLeast(0)
            views.setTextViewText(R.id.current_label, "СЛЕДУЮЩИЙ УРОК")
            setCurrentLesson(views, next)
            views.setTextViewText(R.id.countdown, "Начнётся через ${Schedule.formatDuration(minutesUntil)}")

            val after = lessons.firstOrNull { it.start.isAfter(next.start) }
            if (after != null) {
                setNextLesson(views, after)
            } else {
                setNextPanel(views, "Пока нет", "", "Это последний урок")
            }
            return
        }

        showStatus(views, "Уроки закончились", "На сегодня всё", "Все занятия завершены", "—", "Отдых")
    }

    private fun setCurrentLesson(views: RemoteViews, lesson: Lesson) {
        views.setTextViewText(R.id.current_subject, lesson.subject)
        views.setTextViewText(R.id.current_teacher, lesson.teacher.orEmpty())
        views.setTextViewText(
            R.id.current_time,
            "${Schedule.formatTime(lesson.start)} — ${Schedule.formatTime(lesson.end)}"
        )
    }

    private fun setNextLesson(views: RemoteViews, lesson: Lesson) {
        setNextPanel(
            views,
            lesson.subject,
            lesson.teacher.orEmpty(),
            "${Schedule.formatTime(lesson.start)} — ${Schedule.formatTime(lesson.end)}"
        )
    }

    private fun setNextPanel(views: RemoteViews, subject: String, teacher: String, time: String) {
        views.setTextViewText(R.id.next_subject, subject)
        views.setTextViewText(R.id.next_teacher, teacher)
        views.setTextViewText(R.id.next_time, time)
    }

    private fun showStatus(
        views: RemoteViews,
        label: String,
        subject: String,
        countdown: String,
        nextTime: String,
        next: String
    ) {
        views.setTextViewText(R.id.current_label, label.uppercase())
        views.setTextViewText(R.id.current_subject, subject)
        views.setTextViewText(R.id.current_teacher, "")
        views.setTextViewText(R.id.current_time, "")
        views.setTextViewText(R.id.countdown, countdown)
        setNextPanel(views, next, "", nextTime)
    }
}
