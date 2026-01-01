package com.chuyanov.myfarm.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FinanceDao {

    /* ================== INSERT ================== */

    @Insert
    suspend fun insert(entity: FinanceEntity)

    /* ================== HISTORY ================== */

    @Query("""
        SELECT * FROM finance
        WHERE category = :category
        ORDER BY id DESC
        LIMIT 5
    """)
    suspend fun getLastFive(category: String): List<FinanceEntity>

    /* ================== ANALYTICS ================== */

    @Query("""
        SELECT IFNULL(SUM(amount), 0)
        FROM finance
        WHERE category = :category AND type = :type
    """)
    suspend fun getSumByCategoryAndType(
        category: String,
        type: String
    ): Double
}
