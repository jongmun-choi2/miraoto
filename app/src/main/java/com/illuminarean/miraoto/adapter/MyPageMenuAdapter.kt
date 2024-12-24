package com.illuminarean.miraoto.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.illuminarean.miraoto.databinding.ItemMyPageMenuBinding

class MyPageMenuAdapter : ListAdapter<Pair<String, ()->Unit>, MyPageMenuAdapter.ViewHolder>(Companion) {

    class ViewHolder(val binding : ItemMyPageMenuBinding) : RecyclerView.ViewHolder(binding.root)

    companion object : DiffUtil.ItemCallback<Pair<String, ()->Unit>>() {
        override fun areItemsTheSame(oldItem: Pair<String, ()->Unit>, newItem: Pair<String, ()->Unit>): Boolean {
            return oldItem.first == newItem.first
        }

        override fun areContentsTheSame(oldItem: Pair<String, ()->Unit>, newItem: Pair<String, ()->Unit>): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemMyPageMenuBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.tvMenuTitle.text = currentList[position].first
        holder.binding.root.setOnClickListener {
            currentList[position].second()
        }
    }

}