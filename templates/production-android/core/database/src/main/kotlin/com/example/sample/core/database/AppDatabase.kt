package com.example.sample.core.database

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "cached_profile")
data class CachedProfileEntity(
    @PrimaryKey @ColumnInfo(name = "user_id") val userId: String,
    @ColumnInfo(name = "display_name") val displayName: String,
    @ColumnInfo(name = "updated_at") val updatedAt: Long,
)

@Dao
interface ProfileDao {
    @Query("SELECT * FROM cached_profile WHERE user_id = :userId")
    fun observe(userId: String): Flow<CachedProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: CachedProfileEntity)

    @Query("DELETE FROM cached_profile")
    suspend fun clear()
}

/** exportSchema=true; schema JSON is committed under schemas/. Destructive fallback is intentionally NOT configured. */
@Database(entities = [CachedProfileEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
}
