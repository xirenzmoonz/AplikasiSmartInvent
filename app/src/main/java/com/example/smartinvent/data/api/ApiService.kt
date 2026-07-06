package com.example.smartinvent.data.api

import com.example.smartinvent.data.IpAddress
import com.example.smartinvent.data.NetworkDevice
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // Device CRUD
    @GET("get_devices.php")
    suspend fun getAllDevices(): List<NetworkDevice>

    @POST("add_device.php")
    suspend fun insertDevice(@Body device: NetworkDevice): ApiResponse

    @POST("update_device.php")
    suspend fun updateDevice(@Body device: NetworkDevice): ApiResponse

    @GET("delete_device.php")
    suspend fun deleteDevice(@Query("id") id: Int): ApiResponse

    // IP Address CRUD
    @GET("get_ips.php")
    suspend fun getAllIpAddresses(): List<IpAddress>

    @POST("add_ip.php")
    suspend fun insertIpAddress(@Body ipAddress: IpAddress): ApiResponse

    @POST("update_ip.php")
    suspend fun updateIpAddress(@Body ipAddress: IpAddress): ApiResponse

    @GET("delete_ip.php")
    suspend fun deleteIpAddress(@Query("id") id: Int): ApiResponse
}
