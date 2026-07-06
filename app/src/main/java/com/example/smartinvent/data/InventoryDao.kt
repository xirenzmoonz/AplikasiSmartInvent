package com.example.smartinvent.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryDao {
    // Device CRUD
    @Query("SELECT * FROM network_devices ORDER BY name ASC")
    fun getAllDevices(): Flow<List<NetworkDevice>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevice(device: NetworkDevice)

    @Update
    suspend fun updateDevice(device: NetworkDevice)

    @Delete
    suspend fun deleteDevice(device: NetworkDevice)

    @Query("SELECT * FROM network_devices WHERE id = :id")
    suspend fun getDeviceById(id: Int): NetworkDevice?

    @Query("SELECT * FROM network_devices")
    suspend fun getDevicesSync(): List<NetworkDevice>

    @Query("SELECT * FROM ip_addresses")
    suspend fun getIpsSync(): List<IpAddress>

    // IP Address CRUD
    @Query("SELECT * FROM ip_addresses ORDER BY address ASC")
    fun getAllIpAddresses(): Flow<List<IpAddress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIpAddress(ipAddress: IpAddress)

    @Update
    suspend fun updateIpAddress(ipAddress: IpAddress)

    @Delete
    suspend fun deleteIpAddress(ipAddress: IpAddress)
    
    @Query("SELECT * FROM ip_addresses WHERE id = :id")
    suspend fun getIpAddressById(id: Int): IpAddress?

    @Query("DELETE FROM network_devices")
    suspend fun deleteAllDevices()

    @Query("DELETE FROM ip_addresses")
    suspend fun deleteAllIpAddresses()

    // Stats
    @Query("SELECT COUNT(*) FROM network_devices")
    fun getDeviceCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM ip_addresses")
    fun getIpCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM ip_addresses WHERE status = 'Used'")
    fun getUsedIpCount(): Flow<Int>
}
