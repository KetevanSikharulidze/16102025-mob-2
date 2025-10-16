package com.example.a16102025_mob_2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import org.w3c.dom.Text

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        findViewById<TextView>(R.id.finalScreenTextTV).text =
            intent.getStringExtra("TEXT")

        findViewById<TextView>(R.id.finalScreenNumberTV).text =
            intent.getIntExtra("NUMBER",0).toString()

    }
}