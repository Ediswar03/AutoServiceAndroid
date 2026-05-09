package com.example.autoserviceandroid

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.autoserviceandroid.R

class PlaceholderActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_MESSAGE = "extra_message"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_placeholder)

        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Halaman"
        val message = intent.getStringExtra(EXTRA_MESSAGE) ?: "Fitur $title sedang dalam tahap pengembangan dan akan tersedia pada pembaruan berikutnya."

        findViewById<TextView>(R.id.tvToolbarTitle).text = title
        findViewById<TextView>(R.id.tvPlaceholderMessage).text = message

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<AppCompatButton>(R.id.btnBackHome).setOnClickListener {
            finish()
        }
    }
}


