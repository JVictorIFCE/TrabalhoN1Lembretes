package com.example.trabalhon1.viewmodel

import android.app.Application
import androidx.lifecycle.*
import androidx.room.Room
import com.example.trabalhon1.database.AppDatabase
import com.example.trabalhon1.database.ReminderRepository
import com.example.trabalhon1.models.ReminderEntity
import kotlinx.coroutines.launch

class ReminderViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReminderRepository
    val lista: LiveData<List<ReminderEntity>>

    init {
        val db = Room.databaseBuilder(
            application,
            AppDatabase::class.java,
            "lembretes_db"
        ).build()

        val dao = db.ReminderDao()
        repository = ReminderRepository(dao)
        lista = repository.getTodos().asLiveData()
    }

    fun adicionar(texto: String) = viewModelScope.launch {
        repository.inserir(texto)
    }

    fun editar(lembrete: ReminderEntity, novoTexto: String) = viewModelScope.launch {
        val lembreteAtualizado = lembrete.copy(texto = novoTexto)
        repository.atualizar(lembreteAtualizado)
    }


    fun excluir(lembrete: ReminderEntity) = viewModelScope.launch {
        repository.excluir(lembrete)
    }

    fun excluirTudo() = viewModelScope.launch {
        repository.excluirTudo()
    }
}