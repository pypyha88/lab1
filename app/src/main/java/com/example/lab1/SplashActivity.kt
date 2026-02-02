package com.example.lab1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class SplashActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState :Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Ждем 3 секунды и переходим на главный экран
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent( this,  MainActivity::class.java)
            startActivity(intent)
            finish() // Закрываем SplashActivity

        },3000)
    }
}