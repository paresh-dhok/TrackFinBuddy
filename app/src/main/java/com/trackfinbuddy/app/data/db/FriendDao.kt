package com.trackfinbuddy.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import com.trackfinbuddy.app.data.model.FriendEntity

@Dao
interface FriendDao {
    @Query("SELECT * FROM friends ORDER BY name")
    fun observeAll(): Flow<List<FriendEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(friend: FriendEntity): Long

    @Delete
    suspend fun delete(friend: FriendEntity)
}
