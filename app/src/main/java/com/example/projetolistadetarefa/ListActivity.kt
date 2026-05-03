package com.example.projetolistadetarefa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {

    private val tarefas = mutableListOf<Tarefa>()
    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val etNovaTarefa = findViewById<EditText>(R.id.etNovaTarefa)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val btnRemoverSelecionadas = findViewById<Button>(R.id.btnRemoverSelecionadas)
        val rvTarefas = findViewById<RecyclerView>(R.id.rvTarefas)
        // Configurar RecyclerView
        rvTarefas.layoutManager = LinearLayoutManager(this)
        adapter = TarefaAdapter(tarefas) { position, isChecked ->
            println("Tarefa $position selecionada: $isChecked")
        }
        rvTarefas.adapter = adapter

        // ADD tarefa
        btnAdicionar.setOnClickListener {
            val novaTarefa = etNovaTarefa.text.toString()
            if (novaTarefa.isNotBlank()) {
                tarefas.add(Tarefa(novaTarefa))
                adapter.notifyItemInserted(tarefas.size - 1)
                etNovaTarefa.text.clear()
                Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Digite uma tarefa!", Toast.LENGTH_SHORT).show()
            }
        }

        btnRemoverSelecionadas.setOnClickListener {
            val selecionadas = tarefas.filter { it.selecionada }

            if (selecionadas.isNotEmpty()) {
                for (i in tarefas.size - 1 downTo 0) {
                    if (tarefas[i].selecionada) {
                        tarefas.removeAt(i)
                    }
                }
                adapter.notifyDataSetChanged()
                Toast.makeText(this, "${selecionadas.size} tarefa(s) removida(s)!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Nenhuma tarefa selecionada!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}