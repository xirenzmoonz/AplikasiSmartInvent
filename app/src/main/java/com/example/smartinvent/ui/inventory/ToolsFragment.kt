package com.example.smartinvent.ui.inventory

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.smartinvent.databinding.FragmentToolsBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class ToolsFragment : Fragment() {
    private var _binding: FragmentToolsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentToolsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnPing.setOnClickListener {
            simulatePing()
        }

        binding.btnExport.setOnClickListener {
            shareInventory()
        }
    }

    private fun simulatePing() {
        val target = binding.etPingTarget.text.toString()
        if (target.isEmpty()) return

        binding.tvPingResult.text = "Pinging $target..."
        binding.btnPing.isEnabled = false

        viewLifecycleOwner.lifecycleScope.launch {
            val results = StringBuilder()
            for (i in 1..4) {
                delay(800)
                val time = Random.nextInt(10, 100)
                results.append("64 bytes from $target: icmp_seq=$i ttl=64 time=${time}ms\n")
                binding.tvPingResult.text = results.toString()
            }
            results.append("\n--- $target ping statistics ---\n")
            results.append("4 packets transmitted, 4 received, 0% packet loss")
            binding.tvPingResult.text = results.toString()
            binding.btnPing.isEnabled = true
        }
    }

    private fun shareInventory() {
        viewModel.allDevices.observe(viewLifecycleOwner) { devices ->
            val csv = StringBuilder("ID,Name,Type,Location,Status\n")
            devices.forEach { 
                csv.append("${it.id},\"${it.name}\",\"${it.type}\",\"${it.location}\",\"${it.status}\"\n") 
            }
            
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/csv"
                putExtra(Intent.EXTRA_SUBJECT, "SmartInvent_Devices.csv")
                putExtra(Intent.EXTRA_TEXT, csv.toString())
            }
            startActivity(Intent.createChooser(intent, "Share CSV via"))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
