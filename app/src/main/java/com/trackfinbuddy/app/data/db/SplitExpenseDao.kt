package com.trackfinbuddy.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.trackfinbuddy.app.data.model.SplitExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SplitExpenseDao {
    @Query("SELECT * FROM split_expenses WHERE friend_id = :friendId")
    fun observeForFriend(friendId: Long): Flow<List<SplitExpenseEntity>>

    @Query("SELECT * FROM split_expenses WHERE is_settled = 0")
    fun observePending(): Flow<List<SplitExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(items: List<SplitExpenseEntity>)

    @Update
    suspend fun update(item: SplitExpenseEntity)
}
