package com.bignerdranch.android.pr16

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    lateinit var login: EditText
    lateinit var password: EditText

    lateinit var preferences: SharedPreferences
    lateinit var ed: SharedPreferences.Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.myToolBar))

        login = findViewById(R.id.Login)
        password = findViewById(R.id.Password)
    }

    fun handler(view: View)
    {
        if (view.id == R.id.Save)
        {
            preferences = getPreferences(MODE_PRIVATE)
            ed = preferences.edit()
            ed.putString("login", login.text.toString())
            ed.putString("password", password.text.toString())
            ed.apply()

        }

        if (view.id == R.id.Load)
        {
            preferences = getPreferences(MODE_PRIVATE)
            login.setText(preferences.getString("login",""))
            password.setText(preferences.getString("password",""))
            if (login.text.toString().isNotEmpty() && password.text.toString().isNotEmpty())
            {
                val alert = AlertDialog.Builder(this)
                    .setTitle("Уведомление")
                    .setMessage("Переход на следующий экран")
                    .setPositiveButton("OK",null)
                    .create()
                    .show()
                val intent = Intent(this,MainActivity2::class.java)
                startActivity(intent)
            }
            else
            {
                val alert = AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Есть незаполненные поля")
                    .setPositiveButton("OK",null)
                    .create()
                    .show()
            }
        }
    }
}