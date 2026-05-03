package com.example.projetolistadetarefa

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(
    private val tarefas: MutableList<Tarefa>,
    private val onItemCheckChanged: (Int, Boolean) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarefa, parent, false)
        return TarefaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        holder.bind(tarefas[position], position, onItemCheckChanged)
    }

    override fun getItemCount(): Int = tarefas.size

    class TarefaViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val cbTarefa: CheckBox = itemView.findViewById(R.id.cbTarefa)
        private val tvTarefa: TextView = itemView.findViewById(R.id.tvTarefa)

        fun bind(tarefa: Tarefa, position: Int, onItemCheckChanged: (Int, Boolean) -> Unit) {
            tvTarefa.text = tarefa.texto
            cbTarefa.isChecked = tarefa.selecionada

            cbTarefa.setOnCheckedChangeListener { _, isChecked ->
                tarefa.selecionada = isChecked
                onItemCheckChanged(position, isChecked)
            }
        }
    }
}