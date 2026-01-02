package com.example.gallery_app.Adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gallery_app.ImageViwerActivity
import com.example.gallery_app.Models.PicModel
import com.example.gallery_app.databinding.PicRowBinding

class PicAdapter(val context: Context, val picList: List<PicModel>) :
    RecyclerView.Adapter<PicAdapter.PicViewHolder>() {

    companion object {
        var imagesList: List<PicModel> = emptyList()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PicViewHolder {
        val binding = PicRowBinding.inflate(LayoutInflater.from(context), parent, false)
        return PicViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PicViewHolder, position: Int) {
        val picModel = picList[position]
        Glide.with(context).load(picModel.uri).into(holder.imageView)

        holder.itemView.setOnClickListener {
            imagesList = picList
            val intent = Intent(context, ImageViwerActivity::class.java)
            intent.putExtra("position", position)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = picList.size

    class PicViewHolder(val binding: PicRowBinding) : RecyclerView.ViewHolder(binding.root) {
        val imageView = binding.imageView
    }
}