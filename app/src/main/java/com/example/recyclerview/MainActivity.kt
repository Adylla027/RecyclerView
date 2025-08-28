package com.example.recyclerview

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerview.adapter.postadapter
import com.example.recyclerview.data.model.Post
import com.example.recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private lateinit var postAdapter: postadapter

    private var postList = getPost()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val postadapter = initRecyclerView()

        binding.buttonIncluir.setOnClickListener {
            addItem(postAdapter)
        }


        val nome = "adylla moreira"
        val letras = nome.getPalavra()
        Log.i("Letras", letras.toString())

    }


    fun String.getPalavra():List<String>{
        return this.split(" ")
    }

    //conecta as delimitações da classe Post com a tela;
    private fun initRecyclerView(){
        postAdapter = postadapter(postList)
   binding.Recyclerview.layoutManager = LinearLayoutManager(this)
   binding.Recyclerview.setHasFixedSize(true)
   binding.Recyclerview.adapter = postAdapter

    }

    private fun getPost() = mutableListOf<Post>(
        Post("0", "post 1"),
        Post("1","post 1"),
    )

    private fun addItem(postadapter: postadapter){
        val description = binding.editTextPost.text.toString()
        postList.add(Post(postList.size.toString(),description))

        Log.i("LISTANUMERO",(postList.size).toString())
        postadapter.notifyItemInserted(postList.size)
    }
}