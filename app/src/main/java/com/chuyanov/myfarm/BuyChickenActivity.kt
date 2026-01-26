package com.chuyanov.myfarm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.chuyanov.myfarm.data.AppDatabase
import com.chuyanov.myfarm.data.FinanceEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class BuyChickenActivity : AppCompatActivity() {

    private lateinit var etCount: EditText
    private lateinit var etAmount: EditText
    private lateinit var tvDate: TextView
    private lateinit var tvLastRecords: TextView

    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buy_chicken)

        etCount = findViewById(R.id.etCount)
        etAmount = findViewById(R.id.etAmount)
        tvDate = findViewById(R.id.tvDate)
        tvLastRecords = findViewById(R.id.tvLastRecords)

        tvDate.text = "Дата: ${dateFormat.format(Date())}"

        loadLastRecords()
    }

    fun saveData(view: View) {
        val count = etCount.text.toString().toIntOrNull()
        val amount = etAmount.text.toString().replace(',', '.').toDoubleOrNull()

        if (count == null || amount == null) {
            Toast.makeText(this, "Введите корректные данные", Toast.LENGTH_SHORT).show()
            return
        }

        val entity = FinanceEntity(
            category = "Куры",
            type = "Расход",
            amount = amount,
            description = "Покупка кур ($count шт.)",
            date = dateFormat.format(Date())
        )

        lifecycleScope.launch {
            AppDatabase.getDatabase(applicationContext)
                .financeDao()
                .insert(entity)

            etCount.text.clear()
            etAmount.text.clear()
            loadLastRecords()
        }
    }

    private fun loadLastRecords() {
        lifecycleScope.launch {
            val records = AppDatabase.getDatabase(applicationContext)
                .financeDao()
                .getLastFive("Куры")

            tvLastRecords.text =
                if (records.isEmpty()) {
                    "Нет данных"
                } else {
                    records.joinToString("\n") {
                        "${it.date} — ${it.amount} 🪙 (${it.description})"
                    }
                }
        }
    }

    fun goMain(view: View) {
        startActivity(
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
        )
        finish()
    }
}
