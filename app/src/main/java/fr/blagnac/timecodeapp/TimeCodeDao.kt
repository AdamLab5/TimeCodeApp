package fr.blagnac.timecodeapp

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TimeCodeDao {

    @Query("SELECT * FROM timecodes ORDER BY id ASC")
    fun getAll(): Flow<List<TimeCode>>

    @Insert
    suspend fun insert(timeCode: TimeCode)

    @Update
    suspend fun update(timeCode: TimeCode)

    @Delete
    suspend fun delete(timeCode: TimeCode)
}
