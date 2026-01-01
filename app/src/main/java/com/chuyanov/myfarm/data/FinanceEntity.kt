package com.chuyanov.myfarm.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "finance")
data class FinanceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val category: String,   // Куры
    val type: String,       // Расход / Прибыль
    val amount: Double,     // сумма
    val description: String,
    val date: String
)
