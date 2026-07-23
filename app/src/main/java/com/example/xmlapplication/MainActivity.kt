package com.example.xmlapplication

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding

class MainActivity : AppCompatActivity() {

    val chargingIndicator = ChargingIndicator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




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




class ChargingIndicator : BroadcastReceiver(){
    override fun onReceive(p0: Context?, p1: Intent?) {
        if(p1?.action == Intent.ACTION_POWER_CONNECTED) {
            Toast.makeText(
                p0, "Charging Connected",
                Toast.LENGTH_SHORT
            ).show()
        }
        else if (p1?.action == Intent.ACTION_POWER_DISCONNECTED){
            Toast.makeText(
                p0, "Charging Disconnected",
                Toast.LENGTH_SHORT
            ).show()
        }

        else if (p1?.action == Intent.ACTION_BATTERY_LOW){
            Toast.makeText(
                p0, "Battery Low",
                Toast.LENGTH_SHORT
            ).show()
        }

    }

}