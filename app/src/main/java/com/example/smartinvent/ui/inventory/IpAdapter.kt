package com.example.smartinvent.ui.inventory

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.smartinvent.data.IpAddress
import com.example.smartinvent.databinding.ItemIpBinding

class IpAdapter(
    private val onItemClick: (IpAddress) -> Unit,
    private val onDeleteClick: (IpAddress) -> Unit
) : ListAdapter<IpAddress, IpAdapter.ViewHolder>(DiffCallback) {

    class ViewHolder(val binding: ItemIpBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemIpBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ip = getItem(position)
        with(holder.binding) {
            tvAddress.text = ip.address
            tvStatus.text = ip.status
            tvDescription.text = ip.description
            
            root.setOnClickListener { onItemClick(ip) }
            btnDelete.setOnClickListener { onDeleteClick(ip) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<IpAddress>() {
        override fun areItemsTheSame(oldItem: IpAddress, newItem: IpAddress) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: IpAddress, newItem: IpAddress) = oldItem == newItem
    }
}
