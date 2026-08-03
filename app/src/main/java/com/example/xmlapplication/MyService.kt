package com.example.xmlapplication

import android.app.Service
import android.content.Intent
import android.content.IntentFilter
import android.os.IBinder

class MyService : Service() {

    val chargingIndicator = ChargingIndicator()
    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    override fun onCreate() {
        super.onCreate()



        val filter = IntentFilter()
        filter.addAction(Intent.ACTION_POWER_CONNECTED)
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED)
        filter.addAction(Intent.ACTION_BATTERY_LOW)
        registerReceiver(chargingIndicator, filter)


    }

    override fun onDestroy() {
        super.onDestroy()

        unregisterReceiver(chargingIndicator)
    }




}