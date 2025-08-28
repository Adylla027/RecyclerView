package com.example.recyclerview.adapter

import android.renderscript.ScriptGroup
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.example.recyclerview.data.model.Post
import com.example.recyclerview.databinding.PostItemBinding

class postadapter (
    var post_list:List<Post>

): RecyclerView.Adapter<postadapter.MyViewHolder>(){
    //delimita os locais de cada conteúdo ;
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
       val view = PostItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(view)


    }

    //preenche os conteúdos;
    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
       val post = post_list[position]
        holder.binding.texttitulo.text = post.descriptor

    }

    //retorna a quantidade de itens da lista;
    override fun getItemCount(): Int = post_list.size



    inner class MyViewHolder(val binding: PostItemBinding): RecyclerView.ViewHolder(binding.root){

    }
}



