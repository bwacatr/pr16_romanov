package com.bignerdranch.android.pr16

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog

class MainActivity2 : AppCompatActivity() {
    lateinit var preferences: SharedPreferences
    lateinit var ed: SharedPreferences.Editor

    lateinit var name: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        name = findViewById(R.id.textviewName)
        name.setText(preferences.getString("login",""))


    }

    fun goBack(view: View) {
        val alert = AlertDialog.Builder(this)
            .setTitle("Уведомление")
            .setMessage("Переход на предыдущий экран")
            .setPositiveButton("OK",null)
            .create()
            .show()
        val intent = Intent(this,MainActivity::class.java)
        startActivity(intent)
    }
}