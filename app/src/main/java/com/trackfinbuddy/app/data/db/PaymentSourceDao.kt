package com.trackfinbuddy.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.trackfinbuddy.app.data.model.PaymentSourceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentSourceDao {
    @Query("SELECT * FROM payment_sources ORDER BY name")
    fun observeAll(): Flow<List<PaymentSourceEntity>>

    @Query("SELECT COUNT(*) FROM payment_sources")
    suspend fun countAll(): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(paymentSource: PaymentSourceEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(paymentSources: List<PaymentSourceEntity>)

    @Update
    suspend fun update(paymentSource: PaymentSourceEntity)

    @Delete
    suspend fun delete(paymentSource: PaymentSourceEntity)
}
