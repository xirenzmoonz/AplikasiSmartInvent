package com.example.smartinvent.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "network_devices")
data class NetworkDevice(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val type: String, // Router, Switch, Access Point, etc.
    val location: String,
    val status: String // Online, Offline, Maintenance
)
