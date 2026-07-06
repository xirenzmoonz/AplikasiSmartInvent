package com.example.smartinvent.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ip_addresses")
data class IpAddress(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val address: String,
    val deviceId: Int? = null, // Linked device
    val status: String, // Available, Reserved, Used
    val description: String
)
