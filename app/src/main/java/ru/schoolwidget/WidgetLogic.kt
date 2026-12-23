package ru.schoolwidget

import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object WidgetLogic {
    fun update(context: Context, views: RemoteViews) {
        val now = LocalDateTime.now()
        val date = now.toLocalDate()
        val dayName = when (date.dayOfWeek.value) {
            1 -> "Понедельник"; 2 -> "Вторник"; 3 -> "Среда"
            4 -> "Четверг"; 5 -> "Пятница"; 6 -> "Суббота"; else -> "Воскресенье"
        }
        val dateText = "$dayName • ${date.format(DateTimeFormatter.ofPattern("d MMMM"))}"
        views.setTextViewText(R.id.day_line, dateText)

        if (Schedule.isHoliday(date)) {
            showStatus(views, "Каникулы", "Занятий нет", "Хорошего отдыха!", "—", "Каникулы")
            return
        }

        val lessons = Schedule.week[date.dayOfWeek]
        if (lessons.isNullOrEmpty()) {
            showStatus(views, "Сегодня выходной", "Отдыхай", "Занятий нет", "—", "Выходной")
            return
        }

        val current = lessons.firstOrNull { !now.toLocalTime().isBefore(it.start) && now.toLocalTime().isBefore(it.end) }
        val next = lessons.firstOrNull { now.toLocalTime().isBefore(it.start) }

        if (current != null) {
            val mins = ChronoUnit.MINUTES.between(now, date.atTime(current.end)).coerceAtLeast(0)
            views.setTextViewText(R.id.current_label, "СЕЙЧАС УРОК:")
            views.setTextViewText(R.id.current_subject, current.subject)
            views.setTextViewText(R.id.current_time, "${Schedule.formatTime(current.start)} — ${Schedule.formatTime(current.end)}")
            views.setTextViewText(R.id.countdown, Schedule.remainingText(mins))
            if (next != null) {
                views.setTextViewText(R.id.next_subject, next.subject)
                views.setTextViewText(R.id.next_time, "${Schedule.formatTime(next.start)} — ${Schedule.formatTime(next.end)}")
            } else {
                views.setTextViewText(R.id.next_subject, "Уроки закончились")
                views.setTextViewText(R.id.next_time, "Можно отдыхать")
            }
            return
        }

        if (next != null) {
            val mins = ChronoUnit.MINUTES.between(now, date.atTime(next.start)).coerceAtLeast(0)
            views.setTextViewText(R.id.current_label, "СЛЕДУЮЩИЙ УРОК:")
            views.setTextViewText(R.id.current_subject, next.subject)
            views.setTextViewText(R.id.current_time, "${Schedule.formatTime(next.start)} — ${Schedule.formatTime(next.end)}")
            views.setTextViewText(R.id.countdown, "Начнётся через ${mins} мин.")
            val after = lessons.firstOrNull { it.start.isAfter(next.start) }
            views.setTextViewText(R.id.next_subject, after?.subject ?: "Пока нет")
            views.setTextViewText(R.id.next_time, after?.let { "${Schedule.formatTime(it.start)} — ${Schedule.formatTime(it.end)}" } ?: " ")
            return
        }

        showStatus(views, "Уроки закончились", "На сегодня", "Все занятия завершены", "—", "Отдых")
    }

    private fun showStatus(v: RemoteViews, label: String, subject: String, countdown: String, nextTime: String, next: String) {
        v.setTextViewText(R.id.current_label, label.uppercase())
        v.setTextViewText(R.id.current_subject, subject)
        v.setTextViewText(R.id.current_time, "")
        v.setTextViewText(R.id.countdown, countdown)
        v.setTextViewText(R.id.next_subject, next)
        v.setTextViewText(R.id.next_time, nextTime)
    }
}
