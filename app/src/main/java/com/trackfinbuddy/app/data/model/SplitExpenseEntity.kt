package com.trackfinbuddy.app.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "split_expenses",
    foreignKeys = [
        ForeignKey(
            entity = ExpenseEntity::class,
            parentColumns = ["id"],
            childColumns = ["expense_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = FriendEntity::class,
            parentColumns = ["id"],
            childColumns = ["friend_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("expense_id"), Index("friend_id"), Index("is_settled")]
)
data class SplitExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "expense_id")
    val expenseId: Long,
    @ColumnInfo(name = "friend_id")
    val friendId: Long,
    val amount: Double,
    val direction: SplitDirection,
    @ColumnInfo(name = "is_settled")
    val isSettled: Boolean = false
)

enum class SplitDirection {
    FRIEND_OWES_USER,
    USER_OWES_FRIEND
}
