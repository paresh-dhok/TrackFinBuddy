package com.trackfinbuddy.app.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["category_id"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = PaymentSourceEntity::class,
            parentColumns = ["id"],
            childColumns = ["payment_source_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("category_id"), Index("payment_source_id"), Index("date")]
)
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    @ColumnInfo(name = "category_id")
    val categoryId: Long,
    @ColumnInfo(name = "payment_source_id")
    val paymentSourceId: Long,
    val date: LocalDate,
    val note: String? = null
)
