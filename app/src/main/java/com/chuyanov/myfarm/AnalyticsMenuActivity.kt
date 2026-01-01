package com.chuyanov.myfarm

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class AnalyticsMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_analytics_menu)

        findViewById<Button>(R.id.btnChickenAnalytics).setOnClickListener {
            startActivity(Intent(this, ChickenAnalyticsActivity::class.java))
        }
    }

    fun goMain(view: View) {
        finish()
    }
}
