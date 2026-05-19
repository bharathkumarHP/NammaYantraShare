package com.example.nammayantrashare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class BookingSuccessActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_success)

        val successMessage =
            findViewById<TextView>(R.id.successMessage)

        val backButton =
            findViewById<Button>(R.id.backHomeButton)

        val machineName =
            intent.getStringExtra(
                "machineName"
            )

        val date =
            intent.getStringExtra(
                "date"
            )

        val time =
            intent.getStringExtra(
                "time"
            )

        successMessage.text =
            "✅ Booking Successful!\n\n" +
                    "Machine: $machineName\n" +
                    "Date: $date\n" +
                    "Time: $time"

        backButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }
    }
}