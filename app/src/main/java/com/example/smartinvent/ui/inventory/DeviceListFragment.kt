package com.example.smartinvent.ui.inventory

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.smartinvent.R
import com.example.smartinvent.databinding.FragmentDeviceListBinding

class DeviceListFragment : Fragment() {
    private var _binding: FragmentDeviceListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDeviceListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = DeviceAdapter(
            onItemClick = { device ->
                val bundle = Bundle().apply { putInt("deviceId", device.id) }
                findNavController().navigate(R.id.nav_device_detail, bundle)
            },
            onDeleteClick = { device ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Device")
                    .setMessage("Are you sure you want to delete ${device.name}?")
                    .setPositiveButton("DELETE") { _, _ -> viewModel.deleteDevice(device) }
                    .setNegativeButton("CANCEL", null)
                    .show()
            }
        )
        binding.rvDevices.adapter = adapter

        viewModel.allDevices.observe(viewLifecycleOwner) { devices ->
            adapter.submitList(devices)
        }

        binding.fabAddDevice.setOnClickListener {
            findNavController().navigate(R.id.nav_add_edit_device)
        }

        binding.btnPushDevices.setOnClickListener {
            viewModel.pushDevices()
        }

        binding.btnPullDevices.setOnClickListener {
            viewModel.pullDevices()
        }

        viewModel.syncStatus.observe(viewLifecycleOwner) { status ->
            status?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                viewModel.clearSyncStatus()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
