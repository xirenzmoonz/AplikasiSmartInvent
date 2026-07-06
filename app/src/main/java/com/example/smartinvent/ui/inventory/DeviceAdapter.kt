package com.example.smartinvent.ui.inventory

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.smartinvent.data.NetworkDevice
import com.example.smartinvent.databinding.ItemDeviceBinding

class DeviceAdapter(
    private val onItemClick: (NetworkDevice) -> Unit,
    private val onDeleteClick: (NetworkDevice) -> Unit
) : ListAdapter<NetworkDevice, DeviceAdapter.ViewHolder>(DiffCallback) {

    class ViewHolder(val binding: ItemDeviceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDeviceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val device = getItem(position)
        with(holder.binding) {
            tvName.text = device.name
            tvTypeLocation.text = "${device.type} | ${device.location}"
            tvStatus.text = device.status
            
            root.setOnClickListener { onItemClick(device) }
            btnDelete.setOnClickListener { onDeleteClick(device) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<NetworkDevice>() {
        override fun areItemsTheSame(oldItem: NetworkDevice, newItem: NetworkDevice) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: NetworkDevice, newItem: NetworkDevice) = oldItem == newItem
    }
}
