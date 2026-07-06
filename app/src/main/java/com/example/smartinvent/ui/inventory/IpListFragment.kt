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
import com.example.smartinvent.databinding.FragmentIpListBinding

class IpListFragment : Fragment() {
    private var _binding: FragmentIpListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentIpListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = IpAdapter(
            onItemClick = { ip ->
                val bundle = Bundle().apply { putInt("ipId", ip.id) }
                findNavController().navigate(R.id.nav_add_edit_ip, bundle)
            },
            onDeleteClick = { ip ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete IP")
                    .setMessage("Are you sure you want to delete ${ip.address}?")
                    .setPositiveButton("DELETE") { _, _ -> viewModel.deleteIpAddress(ip) }
                    .setNegativeButton("CANCEL", null)
                    .show()
            }
        )
        binding.rvIps.adapter = adapter

        viewModel.allIpAddresses.observe(viewLifecycleOwner) { ips ->
            adapter.submitList(ips)
        }

        binding.fabAddIp.setOnClickListener {
            findNavController().navigate(R.id.nav_add_edit_ip)
        }

        binding.btnPushIps.setOnClickListener {
            viewModel.pushIpAddresses()
        }

        binding.btnPullIps.setOnClickListener {
            viewModel.pullIpAddresses()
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
