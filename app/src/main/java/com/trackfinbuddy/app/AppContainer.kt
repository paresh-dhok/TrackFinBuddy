package com.trackfinbuddy.app

import android.content.Context
import androidx.room.Room
import com.trackfinbuddy.app.data.db.TrackFinDatabase
import com.trackfinbuddy.app.data.repository.TrackFinRepository

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context,
        TrackFinDatabase::class.java,
        "trackfinbuddy.db"
    ).build()

    val repository = TrackFinRepository(
        categoryDao = database.categoryDao(),
        paymentSourceDao = database.paymentSourceDao(),
        expenseDao = database.expenseDao(),
        friendDao = database.friendDao(),
        splitExpenseDao = database.splitExpenseDao()
    )
}
