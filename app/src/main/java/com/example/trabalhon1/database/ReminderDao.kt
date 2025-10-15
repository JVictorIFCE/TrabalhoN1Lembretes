package com.example.trabalhon1.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.trabalhon1.models.ReminderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminder ORDER BY id DESC")
    fun getTodos(): Flow<List<ReminderEntity>>

    @Insert
    suspend fun inserir(lembrete: ReminderEntity)

    @Update
    suspend fun atualizar(lembrete: ReminderEntity)

    @Delete
    suspend fun excluir(lembrete: ReminderEntity)

    @Query("DELETE FROM reminder")
    suspend fun excluirTudo()
}