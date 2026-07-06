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
import com.example.smartinvent.data.AppDatabase
import com.example.smartinvent.data.IpAddress
import com.example.smartinvent.databinding.FragmentAddEditIpBinding
import kotlinx.coroutines.launch

class AddEditIpFragment : Fragment() {
    private var _binding: FragmentAddEditIpBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by viewModels()
    private var ipId: Int = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddEditIpBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ipId = arguments?.getInt("ipId") ?: 0

        setupDropdown()

        if (ipId != 0) {
            lifecycleScope.launch {
                val ip = AppDatabase.getDatabase(requireContext()).inventoryDao().getIpAddressById(ipId)
                ip?.let {
                    binding.etAddress.setText(it.address)
                    binding.acStatus.setText(it.status, false)
                    binding.etDescription.setText(it.description)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val address = binding.etAddress.text.toString()
            val status = binding.acStatus.text.toString()
            val description = binding.etDescription.text.toString()

            if (address.isNotEmpty()) {
                val ip = IpAddress(id = ipId, address = address, status = status, description = description)
                if (ipId == 0) {
                    viewModel.insertIpAddress(ip)
                } else {
                    viewModel.updateIpAddress(ip)
                }
                findNavController().popBackStack()
            }
        }
    }

    private fun setupDropdown() {
        val statuses = arrayOf("Available", "Used", "Reserved")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, statuses)
        binding.acStatus.setAdapter(adapter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
