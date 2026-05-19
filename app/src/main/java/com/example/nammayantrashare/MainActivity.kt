package com.example.nammayantrashare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import android.widget.ImageView

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val prefs =
            getSharedPreferences(
                "FarmerData",
                MODE_PRIVATE
            )

        val registered =
            prefs.getBoolean(
                "registered",
                false
            )

        if (!registered) {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )

            finish()

            return
        }

        val openMachinesButton =
            findViewById<Button>(R.id.viewMachinesButton)

        val viewBookingsButton =
            findViewById<Button>(R.id.viewBookingButton)

        val adminButton =
            findViewById<Button>(
                R.id.adminButton
            )

        findViewById<ImageView>(
            R.id.profileImage
        ).setOnClickListener {

            val intent =
                Intent(
                    this@MainActivity,
                    ProfileActivity::class.java
                )

            startActivity(intent)
        }
        openMachinesButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MachineListActivity::class.java
                )
            )
        }

        viewBookingsButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    BookingHistoryActivity::class.java
                )
            )
        }

        adminButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AdminLoginActivity::class.java
                )
            )
        }
    }
}