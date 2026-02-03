package com.trackfinbuddy.app.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payment_sources")
data class PaymentSourceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    @ColumnInfo(name = "source_type")
    val sourceType: PaymentSourceType,
    @ColumnInfo(name = "track_balance")
    val trackBalance: Boolean = false,
    @ColumnInfo(name = "current_balance")
    val currentBalance: Double? = null
)

enum class PaymentSourceType {
    CASH,
    BANK_ACCOUNT
}
