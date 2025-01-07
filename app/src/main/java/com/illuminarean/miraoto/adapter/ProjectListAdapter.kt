package com.illuminarean.miraoto.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.illuminarean.miraoto.databinding.ItemProjectListBinding
import com.illuminarean.miraoto.entries.ProjectState
import com.illuminarean.miraoto.model.ProjectListResponse
import com.illuminarean.miraoto.utils.Utils.decimalText
import com.illuminarean.miraoto.utils.Utils.lastDateWithText

class ProjectListAdapter(val onItemClickListener : OnItemClickListener) : ListAdapter<ProjectListResponse.ProjectItem, ProjectListAdapter.ViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<ProjectListResponse.ProjectItem>() {
        override fun areItemsTheSame(oldItem: ProjectListResponse.ProjectItem, newItem: ProjectListResponse.ProjectItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ProjectListResponse.ProjectItem, newItem: ProjectListResponse.ProjectItem): Boolean {
            return oldItem == newItem
        }
    }

    class ViewHolder(val binding : ItemProjectListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemProjectListBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = currentList[position]
        holder.binding.projectItem = item

        var projectState = ProjectState.valueOf(item.status)

        Glide.with(holder.binding.ivProject).load(item.thumbnailUrl).into(holder.binding.ivProject)

        holder.binding.tvProjectStatus.setText(projectState.getTextResource())
        holder.binding.tvProjectStatus.setBackgroundResource(projectState.getBackgroundResource())

        if(item.raised_amount > 0L) {
            val currentRaisePercentage = item.target_amount / item.raised_amount * 100
            holder.binding.pgbProject.progress = currentRaisePercentage.toInt()
            holder.binding.tvPercent.text = "${currentRaisePercentage.toInt()}%"
        }else {
            holder.binding.tvPercent.text = "${0}%"
        }

        holder.binding.tvRaisedAmount.decimalText(item.raised_amount)

        holder.binding.tvDate.lastDateWithText(item.endDateTime)

        holder.binding.root.setOnClickListener {
            onItemClickListener.onItemClick(item.id)
        }

    }

    interface OnItemClickListener {
        fun onItemClick(id : Int)
    }
}