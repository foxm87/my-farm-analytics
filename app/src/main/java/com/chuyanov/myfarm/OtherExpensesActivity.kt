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

class OtherExpensesActivity : AppCompatActivity() {

    private lateinit var etAmount: EditText
    private lateinit var etNote: EditText
    private lateinit var tvDate: TextView
    private lateinit var tvLastRecords: TextView

    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_other_expenses)

        etAmount = findViewById(R.id.etAmount)
        etNote = findViewById(R.id.etNote)
        tvDate = findViewById(R.id.tvDate)
        tvLastRecords = findViewById(R.id.tvLastRecords)

        tvDate.text = "Дата: ${dateFormat.format(Date())}"

        loadLastRecords()
    }

    fun saveData(view: View) {
        val amountText = etAmount.text.toString().replace(',', '.')
        val note = etNote.text.toString()

        if (amountText.isBlank() || note.isBlank()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountText.toDoubleOrNull()
        if (amount == null) {
            Toast.makeText(this, "Некорректная сумма", Toast.LENGTH_SHORT).show()
            return
        }

        val entity = FinanceEntity(
            category = "Куры",
            type = "Расход",
            amount = amount,
            description = note,
            date = dateFormat.format(Date())
        )

        lifecycleScope.launch {
            AppDatabase.getDatabase(applicationContext)
                .financeDao()
                .insert(entity)

            etAmount.text.clear()
            etNote.text.clear()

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
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
