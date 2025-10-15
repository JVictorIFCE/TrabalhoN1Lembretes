package com.example.trabalhon1.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.trabalhon1.models.ReminderEntity

@Database(entities = [ReminderEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ReminderDao(): ReminderDao
}