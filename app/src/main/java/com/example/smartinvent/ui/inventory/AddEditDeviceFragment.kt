package com.example.smartinvent.ui.inventory

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.smartinvent.R
import com.example.smartinvent.data.AppDatabase
import com.example.smartinvent.data.NetworkDevice
import com.example.smartinvent.databinding.FragmentAddEditDeviceBinding
import kotlinx.coroutines.launch

class AddEditDeviceFragment : Fragment() {
    private var _binding: FragmentAddEditDeviceBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by viewModels()
    private var deviceId: Int = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddEditDeviceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        deviceId = arguments?.getInt("deviceId") ?: 0

        setupDropdowns()

        if (deviceId != 0) {
            lifecycleScope.launch {
                val device = AppDatabase.getDatabase(requireContext()).inventoryDao().getDeviceById(deviceId)
                device?.let {
                    binding.etName.setText(it.name)
                    binding.acType.setText(it.type, false)
                    binding.etLocation.setText(it.location)
                    binding.acStatus.setText(it.status, false)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString()
            val type = binding.acType.text.toString()
            val location = binding.etLocation.text.toString()
            val status = binding.acStatus.text.toString()

            if (name.isNotEmpty()) {
                val device = NetworkDevice(id = deviceId, name = name, type = type, location = location, status = status)
                if (deviceId == 0) {
                    viewModel.insertDevice(device)
                } else {
                    viewModel.updateDevice(device)
                }
                findNavController().popBackStack()
            }
        }
    }

    private fun setupDropdowns() {
        val deviceTypes = arrayOf("Router", "Switch", "Access Point", "Server", "Firewall", "Load Balancer", "Other")
        val typeAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, deviceTypes)
        binding.acType.setAdapter(typeAdapter)

        val statuses = arrayOf("Online", "Offline", "Maintenance", "Decommissioned")
        val statusAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, statuses)
        binding.acStatus.setAdapter(statusAdapter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
