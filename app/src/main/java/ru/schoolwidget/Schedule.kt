package ru.schoolwidget

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.temporal.ChronoUnit

data class Lesson(val subject: String, val start: LocalTime, val end: LocalTime)

object Schedule {
    private fun t(value: String) = LocalTime.parse(value)
    private fun lesson(subject: String, start: String, end: String) =
        Lesson(subject, t(start), t(end))

    // Понедельник — пятница. Пустые дни/периоды не добавляются.
    val week: Map<DayOfWeek, List<Lesson>> = mapOf(
        DayOfWeek.MONDAY to listOf(
            lesson("Информатика", "08:00", "08:40"),
            lesson("Английский", "08:50", "09:30"),
            lesson("Вероятность и статистика", "09:40", "10:20"),
            lesson("Русский язык", "10:40", "11:20"),
            lesson("Русский язык", "11:40", "12:20"),
            lesson("Литература", "12:40", "13:20"),
            lesson("РоВ", "13:30", "14:10"),
            lesson("Физика", "14:20", "15:00")
        ),
        DayOfWeek.TUESDAY to listOf(
            lesson("География", "08:00", "08:40"),
            lesson("Химия", "08:50", "09:30"),
            lesson("История", "09:40", "10:20"),
            lesson("Алгебра", "10:40", "11:20"),
            lesson("Обществознание", "11:40", "12:20"),
            lesson("Физика", "12:40", "13:20"),
            lesson("Геометрия", "13:30", "14:10")
        ),
        DayOfWeek.WEDNESDAY to listOf(
            lesson("Биология", "08:50", "09:30"),
            lesson("Английский", "09:40", "10:20"),
            lesson("Английский", "10:40", "11:20"),
            lesson("Алгебра", "11:40", "12:20"),
            lesson("Физика", "12:40", "13:20"),
            lesson("Избранные вопросы", "13:30", "14:10")
        ),
        DayOfWeek.THURSDAY to listOf(
            lesson("ОБЗР", "08:00", "08:40"),
            lesson("Химия", "08:50", "09:30"),
            lesson("Биология", "09:40", "10:20"),
            lesson("Английский", "10:40", "11:20"),
            lesson("География", "11:40", "12:20"),
            lesson("Литература", "12:40", "13:20"),
            lesson("Труд", "13:30", "14:10")
        ),
        DayOfWeek.FRIDAY to listOf(
            lesson("Физкультура", "08:00", "08:40"),
            lesson("Английский", "08:50", "09:30"),
            lesson("Алгебра", "09:40", "10:20"),
            lesson("Геометрия", "10:40", "11:20"),
            lesson("Литература", "11:40", "12:20"),
            lesson("История", "12:40", "13:20"),
            lesson("Русский язык", "13:30", "14:10")
        )
    )

    // Добавляй сюда даты каникул в формате LocalDate.of(год, месяц, день).
    // Например, для диапазона используй проверку между двумя датами в isHoliday().
    private val holidays: List<Pair<LocalDate, LocalDate>> = listOf(
        // Pair(LocalDate.of(2026, 12, 31), LocalDate.of(2027, 1, 10))
    )

    fun isHoliday(date: LocalDate): Boolean =
        holidays.any { !date.isBefore(it.first) && !date.isAfter(it.second) }

    fun remainingText(minutes: Long): String =
        when {
            minutes <= 0 -> "Меньше минуты"
            minutes % 10 == 1L && minutes % 100 != 11L -> "Осталась $minutes мин."
            minutes % 10 in 2L..4L && minutes % 100 !in 12L..14L -> "Осталось $minutes мин."
            else -> "Осталось $minutes мин."
        }

    fun formatTime(time: LocalTime) = "%02d:%02d".format(time.hour, time.minute)
}
