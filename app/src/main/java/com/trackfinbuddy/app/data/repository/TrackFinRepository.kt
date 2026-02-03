package com.trackfinbuddy.app.data.repository

import com.trackfinbuddy.app.data.db.CategoryDao
import com.trackfinbuddy.app.data.db.ExpenseDao
import com.trackfinbuddy.app.data.db.FriendDao
import com.trackfinbuddy.app.data.db.PaymentSourceDao
import com.trackfinbuddy.app.data.db.SplitExpenseDao
import com.trackfinbuddy.app.data.model.CategoryEntity
import com.trackfinbuddy.app.data.model.ExpenseEntity
import com.trackfinbuddy.app.data.model.FriendEntity
import com.trackfinbuddy.app.data.model.PaymentSourceEntity
import com.trackfinbuddy.app.data.model.PaymentSourceType
import com.trackfinbuddy.app.data.model.SplitExpenseEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.time.LocalDate

class TrackFinRepository(
    private val categoryDao: CategoryDao,
    private val paymentSourceDao: PaymentSourceDao,
    private val expenseDao: ExpenseDao,
    private val friendDao: FriendDao,
    private val splitExpenseDao: SplitExpenseDao
) {
    fun observeCategories(): Flow<List<CategoryEntity>> = categoryDao.observeAll()

    fun observePaymentSources(): Flow<List<PaymentSourceEntity>> = paymentSourceDao.observeAll()

    fun observeExpenses(): Flow<List<ExpenseEntity>> = expenseDao.observeAll()

    fun observeExpensesBetween(start: LocalDate, end: LocalDate): Flow<List<ExpenseEntity>> =
        expenseDao.observeBetweenDates(start, end)

    fun observeFriends(): Flow<List<FriendEntity>> = friendDao.observeAll()

    fun observePendingSplits(): Flow<List<SplitExpenseEntity>> = splitExpenseDao.observePending()

    suspend fun addExpense(expense: ExpenseEntity, splits: List<SplitExpenseEntity>) {
        withContext(Dispatchers.IO) {
            val expenseId = expenseDao.insert(expense)
            if (splits.isNotEmpty()) {
                val linkedSplits = splits.map { it.copy(expenseId = expenseId) }
                splitExpenseDao.insertAll(linkedSplits)
            }
        }
    }

    suspend fun addCategory(name: String, parentId: Long? = null) {
        withContext(Dispatchers.IO) {
            categoryDao.insert(
                CategoryEntity(
                    name = name.trim(),
                    parentId = parentId,
                    isDefault = false
                )
            )
        }
    }

    suspend fun addPaymentSource(name: String, type: PaymentSourceType, trackBalance: Boolean) {
        withContext(Dispatchers.IO) {
            paymentSourceDao.insert(
                PaymentSourceEntity(
                    name = name.trim(),
                    sourceType = type,
                    trackBalance = trackBalance
                )
            )
        }
    }

    suspend fun addFriend(name: String) {
        withContext(Dispatchers.IO) {
            friendDao.insert(FriendEntity(name = name.trim()))
        }
    }

    suspend fun markSplitSettled(split: SplitExpenseEntity) {
        withContext(Dispatchers.IO) {
            splitExpenseDao.update(split.copy(isSettled = true))
        }
    }

    suspend fun seedDefaultsIfEmpty() {
        withContext(Dispatchers.IO) {
            if (categoryDao.countAll() == 0) {
                val defaultCategories = listOf(
                    "Food" to listOf("Breakfast", "Lunch", "Dinner", "Snacks", "Junk Food"),
                    "Stationery" to emptyList(),
                    "Clothing" to emptyList(),
                    "Travel" to listOf("Bus", "Train", "Auto / Cab"),
                    "Entertainment" to emptyList(),
                    "Hostel / Rent" to emptyList(),
                    "Utilities" to emptyList(),
                    "Miscellaneous" to emptyList()
                )

                defaultCategories.forEach { (parentName, children) ->
                    val parentId = categoryDao.insert(
                        CategoryEntity(name = parentName, isDefault = true)
                    )
                    children.forEach { childName ->
                        categoryDao.insert(
                            CategoryEntity(
                                name = childName,
                                parentId = parentId,
                                isDefault = true
                            )
                        )
                    }
                }
            }

            if (paymentSourceDao.countAll() == 0) {
                paymentSourceDao.insertAll(
                    listOf(
                        PaymentSourceEntity(
                            name = "Cash",
                            sourceType = PaymentSourceType.CASH,
                            trackBalance = false
                        )
                    )
                )
            }
        }
    }
}
