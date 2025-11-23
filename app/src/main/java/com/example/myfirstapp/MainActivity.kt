package com.example.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.util.Log

class FirstActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i("MainActivity","onCreate")

        updateUI()
        findViewById<Button>(R.id.buttonNext).setOnClickListener {
            showSecondActivity()
        }
    }

    private fun updateUI() {
        findViewById<TextView>(R.id.textView).text = count.toString()
    }

    private fun showSecondActivity() {
        startActivity(
            Intent(this, SecondActivity::class.java)
                .putExtra(SecondActivity.EXTRA_COUNT, count)
        )
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(COUNT_EXTRA, count)
        Log.i("MainActivity", "onSaveInstanceState")
    }

    override fun onRestoreInstanceState(bundle: Bundle) {
        count = bundle.getInt(COUNT_EXTRA)
        count++
        Log.i("MainActivity", "onRestoreInstanceState")

        updateUI()
    }

    companion object {
        const val COUNT_EXTRA = "count_extra"
    }
}

