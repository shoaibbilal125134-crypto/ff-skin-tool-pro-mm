package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "favorites")
data class FavoriteSkinEntity(
    @PrimaryKey val skinId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "equipped_slots")
data class EquippedSlotEntity(
    @PrimaryKey val slotName: String, // "BUNDLE", "MAIN_WEAPON", "SECONDARY_WEAPON", "GLOO_WALL", "EMOTE"
    val skinId: String,
    val equippedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "player_profile")
data class PlayerProfileEntity(
    @PrimaryKey val id: Int = 1,
    val uid: String,
    val ign: String,
    val regionCode: String,
    val gameEdition: String,
    val level: Int,
    val rank: String,
    val likes: Int,
    val isConnected: Boolean,
    val lastPingMs: Long
)

@Dao
interface SkinDao {
    // Favorites
    @Query("SELECT * FROM favorites ORDER BY savedAt DESC")
    fun getAllFavorites(): Flow<List<FavoriteSkinEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE skinId = :skinId)")
    fun isFavorite(skinId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(fav: FavoriteSkinEntity)

    @Query("DELETE FROM favorites WHERE skinId = :skinId")
    suspend fun removeFavorite(skinId: String)

    // Equipped Slots
    @Query("SELECT * FROM equipped_slots")
    fun getEquippedSlots(): Flow<List<EquippedSlotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setEquippedSlot(slot: EquippedSlotEntity)

    @Query("DELETE FROM equipped_slots WHERE slotName = :slotName")
    suspend fun clearEquippedSlot(slotName: String)

    @Query("DELETE FROM equipped_slots")
    suspend fun clearAllEquippedSlots()

    // Player Profile
    @Query("SELECT * FROM player_profile WHERE id = 1")
    fun getPlayerProfile(): Flow<PlayerProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePlayerProfile(profile: PlayerProfileEntity)
}

@Database(
    entities = [FavoriteSkinEntity::class, EquippedSlotEntity::class, PlayerProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun skinDao(): SkinDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ff_skin_tool_database.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
