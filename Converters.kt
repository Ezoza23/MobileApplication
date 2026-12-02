package uz.ttpu.notetakingapp

import androidx.room.TypeConverter
import java.time.Instant

class Converters {
    @TypeConverter
    fun instantToLong(value: Instant?): Long? = value?.toEpochMilli()

    @TypeConverter
    fun longToInstant(value: Long?): Instant? = value?.let(Instant::ofEpochMilli)

    @TypeConverter
    fun priorityToString(value: Priority): String = value.name   // by name, not ordinal

    @TypeConverter
    fun stringToPriority(value: String): Priority = Priority.valueOf(value)
}