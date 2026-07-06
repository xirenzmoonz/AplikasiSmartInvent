package com.example.smartinvent.ui.settings

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.smartinvent.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val settingsViewModel = ViewModelProvider(this).get(SettingsViewModel::class.java)

        val prefs = requireContext().getSharedPreferences("smart_invent_prefs", Context.MODE_PRIVATE)
        val currentIp = prefs.getString("server_ip", "10.0.2.2")
        binding.etServerIp.setText(currentIp)

        binding.btnSaveSettings.setOnClickListener {
            val newIp = binding.etServerIp.text.toString().trim()
            if (newIp.isNotEmpty()) {
                val success = prefs.edit().putString("server_ip", newIp).commit()
                if (success) {
                    Toast.makeText(requireContext(), "IP $newIp Saved Successfully", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Failed to save IP", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "IP cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }

        settingsViewModel.text.observe(viewLifecycleOwner) {
            binding.textSettings.text = it
        }
        
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
