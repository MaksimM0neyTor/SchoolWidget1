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
            text = "Школьный виджет установлен.\n\nЧтобы добавить его на экран: зажми пустое место на главном экране Samsung → Виджеты → Школьный виджет.\n\nРасписание и каникулы редактируются в Schedule.kt."
            textSize = 18f
            setTextColor(Color.rgb(20, 45, 35))
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        setContentView(text)
    }
}
