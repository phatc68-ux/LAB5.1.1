package com.example.free

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClickActivity : AppCompatActivity() {
    var clickMeBack: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_click_me)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
        clickMeBack = findViewById<Button?>(R.id.button3)
        clickMeBack!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                println("click")
                val clickMeBack = Intent(this@ClickActivity, MainActivity::class.java)
                startActivity(clickMeBack)
            }
        })
    }
}