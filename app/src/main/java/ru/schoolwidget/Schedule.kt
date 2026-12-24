package ru.schoolwidget

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

// Teacher is optional for subjects whose teacher was not identified in the supplied list.
data class Lesson(
    val subject: String,
    val start: LocalTime,
    val end: LocalTime,
    val teacher: String? = null
)

object Schedule {
    private fun t(value: String) = LocalTime.parse(value)

    private val teachers = mapOf(
        "Информатика" to "Смирнов Алексей Евгеньевич",
        "Английский" to "Рогачева Екатерина Борисовна",
        "Вероятность и статистика" to "Харламова Анна Александровна",
        "Алгебра" to "Харламова Анна Александровна",
        "Геометрия" to "Харламова Анна Александровна",
        "Русский язык" to "Криволапова Светлана Владимировна",
        "Русский" to "Криволапова Светлана Владимировна",
        "Литература" to "Межакова Ксения Анатольевна",
        "Физика" to "Кабанова Наталья Владимировна",
        "География" to "Реутова Любовь Георгиевна",
        "Химия" to "Смирнова Ольга Сергеевна",
        "История" to "Павлюченко Денис Сергеевич",
        "Обществознание" to "Павлюченко Денис Сергеевич",
        "Биология" to "Микаелян Регина Гарегиновна",
        "Избранные вопросы" to "Красовская Ирина Валерьевна",
        "Избранные вопросы математики" to "Красовская Ирина Валерьевна",
        "ОБЗР" to "Золотов Сергей Александрович",
        "Труд" to "Степанова Ольга Борисовна",
        "Технология" to "Степанова Ольга Борисовна",
        "Физкультура" to "Моторина Мария Сергеевна"
    )

    private fun lesson(subject: String, start: String, end: String) =
        Lesson(subject, t(start), t(end), teachers[subject])

    // Расписание из исходного проекта сохранено без перестановки уроков.
    // Английский в твоей группе привязан к Рогачевой Е.Б.; Востокова Ю.А. не используется.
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

    // Официальные нерабочие праздничные дни и перенесённые выходные РФ на 2027 год.
    // Субботы и воскресенья отдельно перечислять не нужно: в Schedule.week для них нет уроков.
    // Школьные каникулы (осенние/весенние/летние) этим календарём не определяются.
    private val holidays: Set<LocalDate> = buildSet {
        // День народного единства в 2026 году (учебный год начинается осенью 2026-го).
        add(LocalDate.of(2026, 11, 4))

        // Новогодние нерабочие праздничные дни: 1–8 января 2027 года.
        (1..8).forEach { day -> add(LocalDate.of(2027, 1, day)) }

        // Перенос с субботы 20 февраля + День защитника Отечества.
        add(LocalDate.of(2027, 2, 22))
        add(LocalDate.of(2027, 2, 23))

        // Международный женский день.
        add(LocalDate.of(2027, 3, 8))

        // Переносы выходных с 1 и 9 мая.
        add(LocalDate.of(2027, 5, 3))
        add(LocalDate.of(2027, 5, 10))

        // Перенос выходного с 12 июня.
        add(LocalDate.of(2027, 6, 14))

        // День народного единства и перенос с 2 января.
        add(LocalDate.of(2027, 11, 4))
        add(LocalDate.of(2027, 11, 5))

        // Перенос выходного с 3 января.
        add(LocalDate.of(2027, 12, 31))
    }

    // Рекомендованные Минпросвещения даты каникул на 2026/2027 учебный год
    // (четвертная система). Конечные даты включены.
    private val schoolBreaks: List<ClosedRange<LocalDate>> = listOf(
        // Осенние: 26 октября — 3 ноября 2026.
        LocalDate.of(2026, 10, 26)..LocalDate.of(2026, 11, 3),
        // Зимние: 31 декабря 2026 — 10 января 2027.
        LocalDate.of(2026, 12, 31)..LocalDate.of(2027, 1, 10),
        // Весенние: 27 марта — 4 апреля 2027.
        LocalDate.of(2027, 3, 27)..LocalDate.of(2027, 4, 4),
        // Летние: 27 мая — 31 августа 2027.
        LocalDate.of(2027, 5, 27)..LocalDate.of(2027, 8, 31)
    )

    fun isHoliday(date: LocalDate): Boolean =
        date in holidays || schoolBreaks.any { date in it }

    // Показывает только нужные единицы: 7 ч 55 мин; 35 мин; 1 д 2 ч 5 мин.
    fun formatDuration(totalMinutes: Long): String {
        if (totalMinutes <= 0L) return "меньше минуты"

        val days = totalMinutes / 1440L
        val hours = (totalMinutes % 1440L) / 60L
        val minutes = totalMinutes % 60L
        val parts = mutableListOf<String>()
        if (days > 0) parts += "$days д"
        if (hours > 0) parts += "$hours ч"
        if (minutes > 0) parts += "$minutes мин"
        return parts.joinToString(" ")
    }

    fun formatTime(time: LocalTime) = "%02d:%02d".format(time.hour, time.minute)
}
