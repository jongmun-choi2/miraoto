package com.illuminarean.miraoto.adapter

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.illuminarean.miraoto.databinding.ItemMyPageMenuBinding

class MyPageMenuAdapter : ListAdapter<String, MyPageMenuAdapter.ViewHolder>(Companion) {

    class ViewHolder(val binding : ItemMyPageMenuBinding) : RecyclerView.ViewHolder(binding.root)

    companion object : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemMyPageMenuBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {
            holder.binding.tvMenuTitle.setText(currentList[position])
        }catch (e : Resources.NotFoundException) {
            e.printStackTrace()
        }
    }

    override fun getItemCount() = currentList.size
}