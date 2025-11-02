package com.example.sqll

import android.database.sqlite.SQLiteDatabase
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listaProdutos = mutableListOf<Produto>()

        try {
            val bd: SQLiteDatabase = openOrCreateDatabase("produtos_db", MODE_PRIVATE, null)

            bd.execSQL(
                "CREATE TABLE IF NOT EXISTS produtos (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nome VARCHAR, " +
                        "descricao VARCHAR, " +
                        "preco REAL, " +
                        "qtd_estoque INT, " +
                        "categoria VARCHAR)"
            )
            Log.i("DB_INFO", "Tabela 'produtos' criada ou já existente.")

            val cursorCheck = bd.rawQuery("SELECT id FROM produtos", null)
            if (cursorCheck.count == 0) {
                Log.i("DB_INSERT", "Inserindo 10 produtos...")

                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Notebook Pro', 'Notebook 16GB RAM', 4500.00, 10, 'Eletrônicos')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Mouse sem Fio', 'Mouse óptico 2400 DPI', 89.90, 50, 'Acessórios')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Teclado Mecânico', 'Switches blue', 250.00, 25, 'Acessórios')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Monitor 4K', 'Monitor 27 polegadas', 1800.00, 15, 'Monitores')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Cadeira Gamer', 'Ergonômica reclinável', 950.00, 5, 'Móveis')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Fone Bluetooth', 'Cancelamento de ruído', 350.00, 30, 'Áudio')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('SSD Externo 1TB', 'Portátil USB-C', 600.00, 20, 'Armazenamento')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Webcam Full HD', '1080p com microfone', 150.00, 40, 'Acessórios')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Mochila Notebook', 'Impermeável 15.6\"', 120.00, 60, 'Bolsas')")
                bd.execSQL("INSERT INTO produtos (nome, descricao, preco, qtd_estoque, categoria) VALUES ('Hub USB-C', 'Hub 7 em 1', 180.00, 22, 'Acessórios')")

                Log.i("DB_INSERT", "10 produtos inseridos com sucesso!")
            } else {
                Log.i("DB_INFO", "Banco de dados já populado. Nenhuma inserção realizada.")
            }
            cursorCheck.close()

            val cursor = bd.rawQuery("SELECT id, nome, preco, qtd_estoque FROM produtos", null)

            Log.i("DB_RESULTADO", "--- Listando Produtos Cadastrados (no Log) ---")

            val indiceId = cursor.getColumnIndex("id")
            val indiceNome = cursor.getColumnIndex("nome")
            val indicePreco = cursor.getColumnIndex("preco")
            val indiceQtd = cursor.getColumnIndex("qtd_estoque")

            cursor.moveToFirst()

            while (cursor != null && !cursor.isAfterLast) {
                val id = cursor.getInt(indiceId)
                val nome = cursor.getString(indiceNome)
                val preco = cursor.getDouble(indicePreco)
                val qtd = cursor.getInt(indiceQtd)

                Log.i("DB_RESULTADO", "ID: $id | Nome: $nome | Preço: R$ $preco | Qtd: $qtd")

                listaProdutos.add(Produto(id, nome, preco, qtd))

                cursor.moveToNext()
            }

            Log.i("DB_RESULTADO", "--- Fim da Lista (no Log) ---")

            cursor.close()
            bd.close()

        } catch (e: Exception) {
            e.printStackTrace()
            Log.e("DB_ERRO", "Erro ao manipular o banco de dados: ${e.message}")
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewProdutos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = ProdutoAdapter(listaProdutos)
        recyclerView.adapter = adapter
    }
}