package com.example.nammayantrashare

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import com.bumptech.glide.Glide
import com.google.firebase.database.FirebaseDatabase
import java.util.*

class MachineDetailsActivity : ComponentActivity() {

    private lateinit var workingLocationInput: EditText

    private lateinit var machineImage: ImageView
    private lateinit var machineNameText: TextView
    private lateinit var machinePriceText: TextView
    private lateinit var machineConditionText: TextView

    private lateinit var durationInput: EditText
    private lateinit var dateButton: Button
    private lateinit var timeButton: Button
    private lateinit var totalAmountText: TextView
    private lateinit var checkAvailabilityButton: Button
    private lateinit var confirmButton: Button

    private var selectedDate = ""
    private var selectedTime = ""
    private var pricePerHour = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_machine_details
        )

        workingLocationInput =
            findViewById(R.id.workingLocationInput)

        machineImage =
            findViewById(R.id.machineImage)

        machineNameText =
            findViewById(R.id.machineNameText)

        machinePriceText =
            findViewById(R.id.machinePriceText)

        machineConditionText =
            findViewById(R.id.machineConditionText)

        durationInput =
            findViewById(R.id.durationInput)

        dateButton =
            findViewById(R.id.selectDateButton)

        timeButton =
            findViewById(R.id.selectTimeButton)

        totalAmountText =
            findViewById(R.id.totalAmountText)

        checkAvailabilityButton =
            findViewById(R.id.checkAvailabilityButton)

        confirmButton =
            findViewById(R.id.confirmBookingButton)

        confirmButton.isEnabled = false
        confirmButton.alpha = 0.5f

        val machineName =
            intent.getStringExtra(
                "machineName"
            ) ?: ""

        val image =
            intent.getStringExtra(
                "machineImage"
            )

        Glide.with(this)
            .load(image)
            .into(machineImage)

        FirebaseDatabase
            .getInstance()
            .getReference("Machines")
            .child(machineName)
            .get()
            .addOnSuccessListener {

                val machine =
                    it.getValue(
                        Machine::class.java
                    )

                if(machine != null){

                    machineNameText.text =
                        "Machine: ${machine.name}"

                    machinePriceText.text =
                        "Price: ₹${machine.price}/hour"

                    machineConditionText.text =
                        "Condition: ${machine.condition}"

                    pricePerHour =
                        machine.price
                }
            }

        durationInput.setOnKeyListener { _,_,_ ->

            val duration =
                durationInput.text
                    .toString()
                    .toIntOrNull()

            if(duration != null){

                val total =
                    duration * pricePerHour

                totalAmountText.text =
                    "Total Amount: ₹$total"
            }

            false
        }

        dateButton.setOnClickListener {

            val calendar =
                Calendar.getInstance()

            val datePicker =
                DatePickerDialog(
                    this,
                    {_,y,m,d->

                        selectedDate =
                            "$d-${m+1}-$y"

                        dateButton.text =
                            selectedDate
                    },

                    calendar.get(
                        Calendar.YEAR
                    ),

                    calendar.get(
                        Calendar.MONTH
                    ),

                    calendar.get(
                        Calendar.DAY_OF_MONTH
                    )
                )

            datePicker.datePicker.minDate =
                System.currentTimeMillis() - 1000

            datePicker.show()
        }

        timeButton.setOnClickListener {

            val calendar =
                Calendar.getInstance()

            TimePickerDialog(
                this,
                {_,hour,minute->

                    selectedTime =
                        "$hour:$minute"

                    timeButton.text =
                        selectedTime
                },

                calendar.get(
                    Calendar.HOUR_OF_DAY
                ),

                calendar.get(
                    Calendar.MINUTE
                ),

                true
            ).show()
        }

        checkAvailabilityButton.setOnClickListener {

            if(
                selectedDate.isEmpty()
                || selectedTime.isEmpty()
                || durationInput.text
                    .toString().isEmpty()
                || workingLocationInput.text
                    .toString().isEmpty()
            ){

                Toast.makeText(
                    this,
                    "Fill all details",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Machine Available ✓",
                Toast.LENGTH_SHORT
            ).show()

            confirmButton.isEnabled = true
            confirmButton.alpha = 1f
        }

        confirmButton.setOnClickListener {

            val bookingRef =
                FirebaseDatabase
                    .getInstance()
                    .getReference("Bookings")
                    .push()

            val prefs =
                getSharedPreferences(
                    "FarmerData",
                    MODE_PRIVATE
                )

            val bookingData =
                HashMap<String,Any>()

            bookingData["machineName"] =
                machineName

            bookingData["farmerName"] =
                prefs.getString(
                    "name",""
                ) ?: ""

            bookingData["phone"] =
                prefs.getString(
                    "phone",""
                ) ?: ""

            bookingData["location"] =
                workingLocationInput.text
                    .toString()

            bookingData["date"] =
                selectedDate

            bookingData["time"] =
                selectedTime

            bookingData["duration"] =
                durationInput.text
                    .toString()

            bookingData["amount"] =
                totalAmountText.text
                    .toString()
                    .replace(
                        "Total Amount: ₹",
                        ""
                    )

            bookingData["status"] =
                "Pending"

            bookingRef.setValue(
                bookingData
            )

            val intent =
                Intent(
                    this,
                    BookingSuccessActivity::class.java
                )

            intent.putExtra(
                "machineName",
                machineName
            )

            intent.putExtra(
                "date",
                selectedDate
            )

            intent.putExtra(
                "time",
                selectedTime
            )

            startActivity(intent)

            finish()
        }
    }
}