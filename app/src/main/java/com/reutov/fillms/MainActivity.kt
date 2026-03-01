package com.reutov.fillms

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    //синтетики не получилось использовать. Не смог импортировать. Поэтому так:
    fun onClickToastMenu(view: View) {
        Toast.makeText(this, "Меню", Toast.LENGTH_SHORT).show()
    }

    fun onClickToastSelection(view: View) {
        Toast.makeText(this, "Подборка", Toast.LENGTH_SHORT).show()
    }

    fun onClickToastWatchLater(view: View) {
        Toast.makeText(this, "Смотреть позже", Toast.LENGTH_SHORT).show()
    }

    fun onClickToastFavorites(view: View) {
        Toast.makeText(this, "Избранное", Toast.LENGTH_SHORT).show()
    }

    fun onClickToastSettings(view: View) {
        Toast.makeText(this, "Настройки", Toast.LENGTH_SHORT).show()
    }

}