package com.example.smartinvent.ui.inventory

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.smartinvent.data.AppDatabase
import com.example.smartinvent.data.IpAddress
import com.example.smartinvent.data.NetworkDevice
import com.example.smartinvent.data.api.ApiService
import com.example.smartinvent.data.api.RetrofitClient
import kotlinx.coroutines.launch

class InventoryViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).inventoryDao()
    
    private fun getApi(): ApiService {
        return RetrofitClient.getApiService(getApplication())
    }

    val allDevices: LiveData<List<NetworkDevice>> = dao.getAllDevices().asLiveData()
    val allIpAddresses: LiveData<List<IpAddress>> = dao.getAllIpAddresses().asLiveData()

    val deviceCount: LiveData<Int> = dao.getDeviceCount().asLiveData()
    val ipCount: LiveData<Int> = dao.getIpCount().asLiveData()
    val usedIpCount: LiveData<Int> = dao.getUsedIpCount().asLiveData()
    
    private val _syncStatus = MutableLiveData<String?>()
    val syncStatus: LiveData<String?> = _syncStatus

    fun insertDevice(device: NetworkDevice) = viewModelScope.launch {
        dao.insertDevice(device)
        try { getApi().insertDevice(device) } catch (e: Exception) {}
    }

    fun updateDevice(device: NetworkDevice) = viewModelScope.launch {
        dao.updateDevice(device)
        try { getApi().updateDevice(device) } catch (e: Exception) {}
    }

    fun deleteDevice(device: NetworkDevice) = viewModelScope.launch {
        dao.deleteDevice(device)
        try { getApi().deleteDevice(device.id) } catch (e: Exception) {}
    }

    fun insertIpAddress(ip: IpAddress) = viewModelScope.launch {
        dao.insertIpAddress(ip)
        try { getApi().insertIpAddress(ip) } catch (e: Exception) {}
    }

    fun updateIpAddress(ip: IpAddress) = viewModelScope.launch {
        dao.updateIpAddress(ip)
        try { getApi().updateIpAddress(ip) } catch (e: Exception) {}
    }

    fun deleteIpAddress(ip: IpAddress) = viewModelScope.launch {
        dao.deleteIpAddress(ip)
        try { getApi().deleteIpAddress(ip.id) } catch (e: Exception) {}
    }

    fun pushDevices() = viewModelScope.launch {
        _syncStatus.postValue("Uploading Devices...")
        try {
            val localDevices = dao.getDevicesSync()
            var successCount = 0
            localDevices.forEach { device ->
                try {
                    val response = getApi().insertDevice(device)
                    if (response.status == "success") successCount++
                } catch (e: Exception) {}
            }
            _syncStatus.postValue("Pushed $successCount Devices.")
        } catch (e: Exception) {
            _syncStatus.postValue("Push Failed.")
        }
    }

    fun pullDevices() = viewModelScope.launch {
        _syncStatus.postValue("Fetching Devices...")
        try {
            val remoteDevices = getApi().getAllDevices()
            // To avoid duplication, we use REPLACE strategy in DAO, 
            // but we might want to clear or update existing.
            // Using REPLACE based on ID is standard if IDs are synced.
            remoteDevices.forEach { dao.insertDevice(it) }
            _syncStatus.postValue("Pull OK: ${remoteDevices.size} items.")
        } catch (e: Exception) {
            _syncStatus.postValue("Pull Failed.")
        }
    }

    fun pushIpAddresses() = viewModelScope.launch {
        _syncStatus.postValue("Uploading IPs...")
        try {
            val localIps = dao.getIpsSync()
            var successCount = 0
            localIps.forEach { ip ->
                try {
                    val response = getApi().insertIpAddress(ip)
                    if (response.status == "success") successCount++
                } catch (e: Exception) {}
            }
            _syncStatus.postValue("Pushed $successCount IPs.")
        } catch (e: Exception) {
            _syncStatus.postValue("Push Failed.")
        }
    }

    fun pullIpAddresses() = viewModelScope.launch {
        _syncStatus.postValue("Fetching IPs...")
        try {
            val remoteIps = getApi().getAllIpAddresses()
            remoteIps.forEach { dao.insertIpAddress(it) }
            _syncStatus.postValue("Pull OK: ${remoteIps.size} items.")
        } catch (e: Exception) {
            _syncStatus.postValue("Pull Failed.")
        }
    }

    fun syncWithMySQL() = viewModelScope.launch {
        _syncStatus.postValue("Full Sync...")
        try {
            pullDevices()
            pullIpAddresses()
        } catch (e: Exception) {}
    }
    
    fun clearSyncStatus() { _syncStatus.value = null }
}
