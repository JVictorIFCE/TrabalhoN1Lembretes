package com.example.trabalhon1.ui.theme

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Entity(tableName = "Reminder")
data class ReminderEntity {
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    lateinit var texto: String,
    val dataCriacao: String = LocalDateTime.now()
        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
}