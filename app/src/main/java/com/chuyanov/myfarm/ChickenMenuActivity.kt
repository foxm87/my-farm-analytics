package com.chuyanov.myfarm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ChickenMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chicken_menu)

        findViewById<Button>(R.id.btnBuyChickens).setOnClickListener {
            startActivity(Intent(this, BuyChickenActivity::class.java))
        }

        findViewById<Button>(R.id.btnEggs).setOnClickListener {
            startActivity(Intent(this, EggsActivity::class.java))
        }

        findViewById<Button>(R.id.btnOtherExpenses).setOnClickListener {
            startActivity(Intent(this, OtherExpensesActivity::class.java))
        }
    }

    fun goMain(view: View) {
        finish()
    }
}
