package com.chuyanov.myfarm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class InputMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input_menu)

        findViewById<Button>(R.id.btnChickens).setOnClickListener {
            startActivity(Intent(this, ChickenMenuActivity::class.java))
        }
    }

    fun goMain(view: View) {
        finish()
    }
}
