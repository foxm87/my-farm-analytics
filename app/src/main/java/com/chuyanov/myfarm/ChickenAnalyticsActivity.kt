package com.chuyanov.myfarm

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.chuyanov.myfarm.data.AppDatabase
import kotlinx.coroutines.launch
import kotlin.math.round

class ChickenAnalyticsActivity : AppCompatActivity() {

    private lateinit var tvExpense: TextView
    private lateinit var tvProfit: TextView
    private lateinit var tvNetProfit: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chicken_analytics)

        tvExpense = findViewById(R.id.tvExpense)
        tvProfit = findViewById(R.id.tvProfit)
        tvNetProfit = findViewById(R.id.tvNetProfit)

        loadAnalytics()
    }

    private fun loadAnalytics() {
        lifecycleScope.launch {
            val dao = AppDatabase.getDatabase(applicationContext).financeDao()

            // ✅ ВСЕ расходы по курам (покупка + прочие)
            val expenses = dao.getSumByCategoryAndType(
                category = "Куры",
                type = "Расход"
            )

            // ✅ ВСЯ прибыль от яиц
            val profit = dao.getSumByCategoryAndType(
                category = "Куры",
                type = "Прибыль"
            )

            val netProfit = round((profit - expenses) * 100) / 100

            tvExpense.text = "Расход: $expenses ₽"
            tvProfit.text = "Прибыль: $profit ₽"
            tvNetProfit.text = "Чистая прибыль: $netProfit ₽"

            tvNetProfit.setTextColor(
                when {
                    netProfit > 0 -> Color.parseColor("#2E7D32") // зелёный
                    netProfit < 0 -> Color.parseColor("#C62828") // красный
                    else -> Color.GRAY
                }
            )
        }
    }

    // ✅ КНОПКА ТОЛЬКО ЗДЕСЬ
    fun goMain(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
