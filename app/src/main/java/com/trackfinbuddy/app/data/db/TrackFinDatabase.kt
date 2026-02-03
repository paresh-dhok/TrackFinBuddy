package com.trackfinbuddy.app.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.trackfinbuddy.app.data.model.CategoryEntity
import com.trackfinbuddy.app.data.model.ExpenseEntity
import com.trackfinbuddy.app.data.model.FriendEntity
import com.trackfinbuddy.app.data.model.PaymentSourceEntity
import com.trackfinbuddy.app.data.model.SplitExpenseEntity

@Database(
    entities = [
        CategoryEntity::class,
        PaymentSourceEntity::class,
        ExpenseEntity::class,
        FriendEntity::class,
        SplitExpenseEntity::class
    ],
    version = 1
)
@TypeConverters(Converters::class)
abstract class TrackFinDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun paymentSourceDao(): PaymentSourceDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun friendDao(): FriendDao
    abstract fun splitExpenseDao(): SplitExpenseDao
}
