package com.example.myfirstapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class SecondActivity : AppCompatActivity() {

    companion object { const val EXTRA_COUNT = "extra_count" }

    private var count: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_second)

        count = intent.getIntExtra(EXTRA_COUNT, 0)
        val squared = count * count

        findViewById<TextView>(R.id.textView3).text = "$squared"

        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
    }
}