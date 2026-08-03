package com.example.xmlapplication

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class ChargingIndicator : BroadcastReceiver(){
    override fun onReceive(p0: Context?, p1: Intent?) {
        when (p1?.action) {
            Intent.ACTION_POWER_CONNECTED -> {
                Toast.makeText(
                    p0, "Charging Connected",
                    Toast.LENGTH_SHORT
                ).show()
            }
            Intent.ACTION_POWER_DISCONNECTED -> {
                Toast.makeText(
                    p0, "Charging Disconnected",
                    Toast.LENGTH_SHORT
                ).show()
            }
            Intent.ACTION_BATTERY_LOW -> {
                Toast.makeText(
                    p0, "Battery Low",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    }

}