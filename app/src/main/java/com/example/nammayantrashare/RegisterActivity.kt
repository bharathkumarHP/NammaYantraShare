package com.example.nammayantrashare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity

class RegisterActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        val name =
            findViewById<EditText>(R.id.nameInput)

        val phone =
            findViewById<EditText>(R.id.phoneInput)

        val registerButton =
            findViewById<Button>(R.id.registerButton)

        registerButton.setOnClickListener {

            val prefs =
                getSharedPreferences(
                    "FarmerData",
                    MODE_PRIVATE
                )

            prefs.edit()
                .putString(
                    "name",
                    name.text.toString()
                )
                .putString(
                    "phone",
                    phone.text.toString()
                )
                .putBoolean(
                    "registered",
                    true
                )
                .apply()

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