package com.chuyanov.myfarm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.chuyanov.myfarm.data.AppDatabase
import com.chuyanov.myfarm.data.FinanceEntity
import com.chuyanov.myfarm.utils.MONEY_ICON
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.round

class EggsActivity : AppCompatActivity() {

    private lateinit var etEggs: EditText
    private lateinit var etPrice: EditText
    private lateinit var tvDate: TextView
    private lateinit var tvProfit: TextView
    private lateinit var tvLastRecords: TextView

    private val dateFormat =
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eggs)

        etEggs = findViewById(R.id.etEggs)
        etPrice = findViewById(R.id.etPrice)
        tvDate = findViewById(R.id.tvDate)
        tvProfit = findViewById(R.id.tvProfit)
        tvLastRecords = findViewById(R.id.tvLastRecords)

        tvDate.text = "Дата: ${dateFormat.format(Date())}"

        etEggs.addTextChangedListener(SimpleTextWatcher { calculateProfit() })
        etPrice.addTextChangedListener(SimpleTextWatcher { calculateProfit() })

        loadLastRecords()
    }

    private fun calculateProfit() {
        val eggsText = etEggs.text.toString()
        val priceText = etPrice.text.toString()

        if (eggsText.isBlank() || priceText.isBlank()) {
            tvProfit.text = "Прибыль: 0 $MONEY_ICON"
            return
        }

        val eggs = eggsText.toIntOrNull() ?: 0
        val pricePerTen = priceText.toDoubleOrNull() ?: 0.0

        val profit = round((pricePerTen / 10 * eggs) * 100) / 100
        tvProfit.text = "Прибыль: $profit $MONEY_ICON"
    }

    fun saveData(view: View) {
        val eggs = etEggs.text.toString()
        val price = etPrice.text.toString()

        if (eggs.isBlank() || price.isBlank()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val eggsCount = eggs.toInt()
        val pricePerTen = price.toDouble()
        val profit = round((pricePerTen / 10 * eggsCount) * 100) / 100

        val entity = FinanceEntity(
            category = "Куры",
            type = "Прибыль",
            amount = profit,
            description = "Продажа яиц ($eggsCount шт.)",
            date = dateFormat.format(Date())
        )

        lifecycleScope.launch {
            AppDatabase.getDatabase(applicationContext)
                .financeDao()
                .insert(entity)

            etEggs.text.clear()
            etPrice.text.clear()
            tvProfit.text = "Прибыль: 0 $MONEY_ICON"

            loadLastRecords()
        }
    }

    private fun loadLastRecords() {
        lifecycleScope.launch {
            val records = AppDatabase.getDatabase(applicationContext)
                .financeDao()
                .getLastFive("Куры")

            tvLastRecords.text =
                if (records.isEmpty()) "Нет данных"
                else records.joinToString("\n") {
                    "${it.date} — ${it.amount} $MONEY_ICON (${it.description})"
                }
        }
    }

    fun goMain(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
