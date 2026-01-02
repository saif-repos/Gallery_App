package com.example.gallery_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gallery_app.Models.PicModel
import com.example.gallery_app.databinding.ItemFullscreenImageBinding

class ImagePagerAdapter(
    private val context: Context,
    private val imageList: List<PicModel>
) : RecyclerView.Adapter<ImagePagerAdapter.ImageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val binding = ItemFullscreenImageBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val image = imageList[position]
        Glide.with(context)
            .load(image.uri)
            .into(holder.binding.fullscreenImage)
    }

    override fun getItemCount(): Int = imageList.size

    class ImageViewHolder(val binding: ItemFullscreenImageBinding) :
        RecyclerView.ViewHolder(binding.root)
}