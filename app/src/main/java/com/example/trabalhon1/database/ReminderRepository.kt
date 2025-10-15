package com.example.trabalhon1.database

import com.example.trabalhon1.models.ReminderEntity
import kotlinx.coroutines.flow.Flow

class ReminderRepository(private val dao: ReminderDao) {

    fun getTodos(): Flow<List<ReminderEntity>> = dao.getTodos()

    suspend fun inserir(texto: String) {
        dao.inserir(ReminderEntity(texto = texto))
    }

    suspend fun atualizar(lembrete: ReminderEntity) {
        dao.atualizar(lembrete)
    }

    suspend fun excluir(lembrete: ReminderEntity) {
        dao.excluir(lembrete)
    }

    suspend fun excluirTudo() {
        dao.excluirTudo()
    }
}
