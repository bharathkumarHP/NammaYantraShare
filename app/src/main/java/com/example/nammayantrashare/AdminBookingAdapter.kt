package com.example.nammayantrashare

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.google.firebase.database.FirebaseDatabase

class AdminBookingAdapter(

    private val context: Context,

    private val bookingList:
    ArrayList<HashMap<String, String>>

) : BaseAdapter() {

    override fun getCount(): Int {

        return bookingList.size
    }

    override fun getItem(position: Int): Any {

        return bookingList[position]
    }

    override fun getItemId(position: Int): Long {

        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View {

        val view = LayoutInflater.from(context)
            .inflate(
                R.layout.item_admin_booking,
                parent,
                false
            )

        val booking = bookingList[position]

        val machineNameText =
            view.findViewById<TextView>(
                R.id.machineNameText
            )

        val farmerNameText =
            view.findViewById<TextView>(
                R.id.farmerNameText
            )

        val phoneText =
            view.findViewById<TextView>(
                R.id.phoneText
            )

        val locationText =
            view.findViewById<TextView>(
                R.id.locationText
            )

        val amountText =
            view.findViewById<TextView>(
                R.id.amountText
            )

        val timeText =
            view.findViewById<TextView>(
                R.id.timeText
            )

        val durationText =
            view.findViewById<TextView>(
                R.id.durationText
            )

        val dateText =
            view.findViewById<TextView>(
                R.id.dateText
            )

        val statusText =
            view.findViewById<TextView>(
                R.id.statusText
            )

        val approveButton =
            view.findViewById<Button>(
                R.id.approveButton
            )

        val rejectButton =
            view.findViewById<Button>(
                R.id.rejectButton
            )
        val machine =
            booking["machineName"]
                ?.toString()
                ?.trim()

        machineNameText.text =
            "🚜 " +
                    if (
                        machine.isNullOrEmpty()
                    )
                        "Unknown Machine"
                    else
                        machine
        farmerNameText.text =
            "Farmer: " + booking["farmerName"]

        phoneText.text =
            "Phone: " + booking["phone"]

        locationText.text =
            "Location: " +
                    booking["location"]
                        .toString()

        amountText.text =
            "Amount: ₹" +
                    booking["amount"]
                        .toString()
        timeText.text =
            "Time: " + booking["time"]

        durationText.text =
            "Duration: " +
                    booking["duration"] + " hrs"

        dateText.text =
            booking["date"]

        statusText.text =
            "Status: " + booking["status"]

        val bookingKey =
            booking["key"].toString()

        val databaseRef =
            FirebaseDatabase
                .getInstance()
                .getReference("Bookings")

        val currentStatus =
            booking["status"].toString()

        val status =
            booking["status"]
                ?.toString() ?: ""

        val cancelledBy =
            booking["cancelledBy"]
                ?.toString() ?: ""

        val actualStatus =
            booking["actualStatus"]
                ?.toString() ?: ""

        if (
            cancelledBy == "Farmer"
        ) {

            statusText.text =
                "Status: Cancelled by Farmer ($actualStatus)"

        } else {

            statusText.text =
                "Status: $status"
        }
        approveButton.setOnClickListener {

            if (
                currentStatus == "Approved"
                ||
                currentStatus == "Rejected"
            ) {

                Toast.makeText(
                    context,
                    "Already Processed",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            android.app.AlertDialog.Builder(context)
                .setTitle("Approve Booking")
                .setMessage(
                    "Are you sure to approve?"
                )

                .setPositiveButton(
                    "YES"
                ) { _, _ ->

                    databaseRef.child(bookingKey)
                        .child("status")
                        .setValue("Approved")

                    Toast.makeText(
                        context,
                        "Booking Approved",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                .setNegativeButton(
                    "NO",
                    null
                )

                .show()
        }

        rejectButton.setOnClickListener {

            if (
                currentStatus == "Approved"
                ||
                currentStatus == "Rejected"
            ) {

                Toast.makeText(
                    context,
                    "Already Processed",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            android.app.AlertDialog.Builder(context)
                .setTitle("Reject Booking")
                .setMessage(
                    "Are you sure to reject?"
                )

                .setPositiveButton(
                    "YES"
                ) { _, _ ->

                    databaseRef.child(bookingKey)
                        .child("status")
                        .setValue("Rejected")

                    Toast.makeText(
                        context,
                        "Booking Rejected",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                .setNegativeButton(
                    "NO",
                    null
                )

                .show()
        }

        return view
    }
}