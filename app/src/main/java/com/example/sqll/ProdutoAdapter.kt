package com.example.sqll

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProdutoAdapter(private val produtos: List<Produto>) :
    RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    inner class ProdutoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNome: TextView = itemView.findViewById(R.id.tvNomeProduto)
        val tvPreco: TextView = itemView.findViewById(R.id.tvPrecoProduto)
        val tvQtd: TextView = itemView.findViewById(R.id.tvQtdProduto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdutoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ProdutoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProdutoViewHolder, position: Int) {
        val produto = produtos[position]

        holder.tvNome.text = produto.nome
        holder.tvPreco.text = "R$ ${String.format("%.2f", produto.preco)}"
        holder.tvQtd.text = "Estoque: ${produto.quantidade}"
    }

    override fun getItemCount(): Int {
        return produtos.size
    }
}