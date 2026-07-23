package com.example.xmlapplication

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class TestBroadCast : BroadcastReceiver(){
    override fun onReceive(p0: Context?, p1: Intent?) {

        if(p1?.action == Intent.ACTION_POWER_CONNECTED){
            Toast.makeText(
                p0,
                "🔋 Charger Connected",
                Toast.LENGTH_SHORT
            ).show()
        }
        else if(p1?.action == Intent.ACTION_POWER_DISCONNECTED){
            Toast.makeText(
                p0,
                "🔋 Charger Disconnected",
                Toast.LENGTH_SHORT
            ).show()
        }

        else if(p1?.action == Intent.ACTION_BATTERY_LOW){
            Toast.makeText(
                p0,
                "🔋 Battery Low",
                Toast.LENGTH_SHORT
            ).show()
        }


    }
}