package com.example.nammayantrashare

import android.os.Bundle
import android.widget.ListView
import androidx.activity.ComponentActivity
import com.google.firebase.database.*

class AdminActivity : ComponentActivity() {

    private lateinit var listView: ListView

    private lateinit var databaseRef: DatabaseReference

    private val bookingList =
        ArrayList<HashMap<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_admin)

        listView =
            findViewById(R.id.adminListView)

        databaseRef =
            FirebaseDatabase
                .getInstance(
                    "https://nammayantrashare-default-rtdb.asia-southeast1.firebasedatabase.app/"
                )
                .getReference("Bookings")

        val adapter =
            AdminBookingAdapter(
                this,
                bookingList
            )

        listView.adapter = adapter

        databaseRef.addValueEventListener(

            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    bookingList.clear()

                    for (data in snapshot.children) {

                        val map =
                            HashMap<String, String>()

                        map["key"] =
                            data.key.toString()

                        map["machine"] =
                            data.child("machine")
                                .value.toString()

                        map["farmerName"] =
                            data.child("farmerName")
                                .value.toString()

                        map["phone"] =
                            data.child("phone")
                                .value.toString()

                        map["location"] =
                            data.child("location")
                                .value.toString()

                        map["amount"] =
                            data.child("amount")
                                .value.toString()

                        map["time"] =
                            data.child("time")
                                .value.toString()

                        map["duration"] =
                            data.child("duration")
                                .value.toString()

                        map["date"] =
                            data.child("date")
                                .value.toString()

                        map["status"] =
                            data.child("status")
                                .value.toString()

                        bookingList.add(map)
                    }

                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                }
            }
        )
    }
}