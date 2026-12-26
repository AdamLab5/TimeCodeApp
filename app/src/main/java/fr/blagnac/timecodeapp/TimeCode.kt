
package fr.blagnac.timecodeapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "timecodes")
data class TimeCode(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val time: String,

    val note: String = ""
)
