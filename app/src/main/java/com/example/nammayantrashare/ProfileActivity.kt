package com.example.nammayantrashare

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class ProfileActivity : ComponentActivity() {

    private lateinit var profileImage: ImageView
    private lateinit var changePhotoButton: Button
    private lateinit var nameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var saveButton: Button

    private val PICK_IMAGE = 100
    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        profileImage =
            findViewById(R.id.profileImage)

        changePhotoButton =
            findViewById(R.id.changePhotoButton)

        nameInput =
            findViewById(R.id.nameInput)

        phoneInput =
            findViewById(R.id.phoneInput)

        saveButton =
            findViewById(R.id.saveButton)

        val prefs =
            getSharedPreferences(
                "FarmerData",
                MODE_PRIVATE
            )

        nameInput.setText(
            prefs.getString("name","")
        )

        phoneInput.setText(
            prefs.getString("phone","")
        )

        changePhotoButton.setOnClickListener {

            val intent =
                Intent(
                    Intent.ACTION_PICK
                )

            intent.type = "image/*"

            startActivityForResult(
                intent,
                PICK_IMAGE
            )
        }

        saveButton.setOnClickListener {

            prefs.edit()
                .putString(
                    "name",
                    nameInput.text.toString()
                )
                .putString(
                    "phone",
                    phoneInput.text.toString()
                )
                .apply()

            Toast.makeText(
                this,
                "Profile Saved",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if(
            requestCode == PICK_IMAGE
            && resultCode == Activity.RESULT_OK
        ){

            imageUri =
                data?.data

            profileImage
                .setImageURI(imageUri)
        }
    }
}