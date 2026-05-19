package com.example.nammayantrashare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class AdminLoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_admin_login
        )

        val usernameInput =
            findViewById<EditText>(
                R.id.usernameInput
            )

        val passwordInput =
            findViewById<EditText>(
                R.id.passwordInput
            )

        val loginButton =
            findViewById<Button>(
                R.id.loginButton
            )

        loginButton.setOnClickListener {

            val username =
                usernameInput.text.toString()

            val password =
                passwordInput.text.toString()

            if (
                username == "admin"
                &&
                password == "1234"
            ) {

                startActivity(
                    Intent(
                        this,
                        AdminActivity::class.java
                    )
                )

            } else {

                Toast.makeText(
                    this,
                    "Invalid Admin Login",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}