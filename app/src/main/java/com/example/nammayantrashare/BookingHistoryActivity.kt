package com.example.nammayantrashare

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.database.*

class BookingHistoryActivity : ComponentActivity() {

    private lateinit var listView: ListView
    private lateinit var databaseRef: DatabaseReference

    private val bookingList =
        ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_booking_history
        )

        listView =
            findViewById(
                R.id.bookingHistoryListView
            )

        databaseRef =
            FirebaseDatabase
                .getInstance()
                .getReference("Bookings")

        loadBookings()

        listView.setOnItemClickListener {
                _, _, position, _ ->

            AlertDialog.Builder(this)
                .setTitle(
                    "Cancel Booking"
                )
                .setMessage(
                    "Do you want to cancel this booking?"
                )

                .setPositiveButton(
                    "Yes"
                ){ _, _ ->
                    databaseRef
                        .child(bookingKeys[position])
                        .child("actualStatus")
                        .setValue(
                            bookingStatus[position]
                        )


                    databaseRef
                        .child(bookingKeys[position])
                        .child("status")
                        .setValue(
                            "Booking Cancelled"
                        )
                    databaseRef
                        .child(bookingKeys[position])
                        .child("cancelledBy")
                        .setValue(
                            "Farmer"
                        )
                }

                .setNegativeButton(
                    "No",
                    null
                )
                .show()
        }
    }

    private val bookingKeys =
        ArrayList<String>()

    private val bookingStatus =
        ArrayList<String>()

    private fun loadBookings() {

        databaseRef.addValueEventListener(

            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    bookingList.clear()
                    bookingKeys.clear()
                    bookingStatus.clear()

                    for(
                    bookingSnapshot
                    in snapshot.children
                    ){

                        val key =
                            bookingSnapshot.key
                                .toString()

                        val machineName =
                            bookingSnapshot
                                .child(
                                    "machineName"
                                )
                                .value
                                .toString()

                        val date =
                            bookingSnapshot
                                .child("date")
                                .value
                                .toString()

                        val time =
                            bookingSnapshot
                                .child("time")
                                .value
                                .toString()

                        val duration =
                            bookingSnapshot
                                .child(
                                    "duration"
                                )
                                .value
                                .toString()

                        val status =
                            bookingSnapshot
                                .child(
                                    "status"
                                )
                                .value
                                .toString()

                        val actualStatus =
                            bookingSnapshot
                                .child(
                                    "actualStatus"
                                )
                                .value
                                .toString()

                        val finalStatus =

                            if(
                                status ==
                                "Booking Cancelled"
                            ){

                                "Cancelled by You ($actualStatus)"

                            }else{

                                status
                            }

                        val details =

                            "🚜 Machine: $machineName\n\n" +

                                    "📅 Date: $date\n" +

                                    "⏰ Time: $time\n" +

                                    "⏳ Duration: $duration hrs\n\n" +

                                    "📌 Status: $finalStatus"

                        bookingList.add(
                            details
                        )

                        bookingKeys.add(
                            key
                        )

                        bookingStatus.add(
                            status
                        )
                    }

                    listView.adapter =
                        ArrayAdapter(
                            this@BookingHistoryActivity,
                            android.R.layout.simple_list_item_1,
                            bookingList
                        )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@BookingHistoryActivity,
                        "Database Error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}