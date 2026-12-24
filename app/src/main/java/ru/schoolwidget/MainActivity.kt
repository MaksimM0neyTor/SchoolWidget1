package ru.schoolwidget

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val text = TextView(this).apply {
            text = "Школьный виджет установлен.\n\nЧтобы добавить его на экран: зажми пустое место на главном экране Samsung → Виджеты → Школьный виджет.\n\nРасписание, федеральные выходные и рекомендованные школьные каникулы на 2026/2027 учебный год находятся в Schedule.kt. Даты каникул могут отличаться от календаря твоей школы."
            textSize = 18f
            setTextColor(Color.rgb(20, 45, 35))
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        setContentView(text)
    }
}
