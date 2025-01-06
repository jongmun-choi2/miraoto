package com.illuminarean.miraoto.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.illuminarean.miraoto.databinding.ItemProjectListBinding
import com.illuminarean.miraoto.databinding.ItemRecentProjectBinding
import com.illuminarean.miraoto.entries.ProjectState
import com.illuminarean.miraoto.model.ProjectListResponse
import com.illuminarean.miraoto.model.RecentProjectListResponse
import com.illuminarean.miraoto.utils.Utils.decimalText
import com.illuminarean.miraoto.utils.Utils.setMultiMaxListText

class RecentProjectListAdapter(val onItemClickListener : OnItemClickListener) : ListAdapter<RecentProjectListResponse.RecentProjectListItem, RecentProjectListAdapter.ViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<RecentProjectListResponse.RecentProjectListItem>() {
        override fun areItemsTheSame(oldItem: RecentProjectListResponse.RecentProjectListItem, newItem: RecentProjectListResponse.RecentProjectListItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: RecentProjectListResponse.RecentProjectListItem, newItem: RecentProjectListResponse.RecentProjectListItem): Boolean {
            return oldItem == newItem
        }
    }

    class ViewHolder(val binding : ItemRecentProjectBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemRecentProjectBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = currentList[position]
        holder.binding.recentProjectItem = item

        Glide.with(holder.binding.ivProjectImage).load(item.thumbnailFile).into(holder.binding.ivProjectImage)

        holder.binding.tvRecentProjectTitle.setMultiMaxListText(item.name, 2)

        holder.binding.root.setOnClickListener {
            onItemClickListener.onItemClick(item.id)
        }

    }
}