package com.example.smartinvent.ui.inventory

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.smartinvent.R
import com.example.smartinvent.data.AppDatabase
import com.example.smartinvent.data.NetworkDevice
import com.example.smartinvent.databinding.FragmentDeviceDetailBinding
import kotlinx.coroutines.launch

class DeviceDetailFragment : Fragment() {
    private var _binding: FragmentDeviceDetailBinding? = null
    private val binding get() = _binding!!
    private var deviceId: Int = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDeviceDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        deviceId = arguments?.getInt("deviceId") ?: 0

        lifecycleScope.launch {
            val device = AppDatabase.getDatabase(requireContext()).inventoryDao().getDeviceById(deviceId)
            device?.let { populateDetails(it) }
        }

        binding.btnEditDevice.setOnClickListener {
            val bundle = Bundle().apply { putInt("deviceId", deviceId) }
            findNavController().navigate(R.id.nav_add_edit_device, bundle)
        }
    }

    private fun populateDetails(device: NetworkDevice) {
        binding.tvDetailName.text = device.name
        binding.tvDetailType.text = device.type
        binding.tvDetailLocation.text = device.location
        binding.tvDetailStatus.text = device.status
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
