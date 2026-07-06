package com.example.smartinvent.data.api

import android.content.Context
import android.os.Build
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private var retrofit: Retrofit? = null
    private var currentUrl: String? = null

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.NONE
        })
        .build()

    fun getApiService(context: Context): ApiService {
        val prefs = context.getSharedPreferences("smart_invent_prefs", Context.MODE_PRIVATE)
        
        // Priority: Saved IP > Emulator Detection > Default IP
        var savedIp = prefs.getString("server_ip", null)
        
        if (savedIp == null) {
            val isEmulator = (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                    || Build.FINGERPRINT.startsWith("generic")
                    || Build.MODEL.contains("google_sdk")
                    || Build.MODEL.contains("Emulator")
            savedIp = if (isEmulator) "10.0.2.2" else "192.168.1.1"
        }
        
        // Clean IP
        val cleanIp = savedIp.replace("http://", "").replace("/", "").trim()
        val baseUrl = "http://$cleanIp/smartinvent_api/"

        if (retrofit == null || currentUrl != baseUrl) {
            currentUrl = baseUrl
            val gson = GsonBuilder().setLenient().create()
            retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .client(client)
                .build()
        }
        return retrofit!!.create(ApiService::class.java)
    }
}
