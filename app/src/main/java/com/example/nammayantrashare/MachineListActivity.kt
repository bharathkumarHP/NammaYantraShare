package com.example.nammayantrashare

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.activity.ComponentActivity
import com.google.firebase.database.*

class MachineListActivity : ComponentActivity() {

    private lateinit var listView: ListView
    private lateinit var searchView: SearchView

    private lateinit var databaseRef: DatabaseReference

    private var machineList = ArrayList<Machine>()
    private var filteredList = ArrayList<Machine>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_machine_list
        )

        searchView =
            findViewById(
                R.id.searchMachine
            )

        listView =
            findViewById(
                R.id.machineListView
            )

        listView.adapter =
            MachineAdapter()

        databaseRef =
            FirebaseDatabase
                .getInstance(
                    "https://nammayantrashare-default-rtdb.asia-southeast1.firebasedatabase.app/"
                )
                .getReference(
                    "Machines"
                )

        loadMachines()
    }

    private fun loadMachines() {

        databaseRef.addValueEventListener(

            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    machineList.clear()

                    for (
                    machineSnapshot
                    in snapshot.children
                    ) {

                        Toast.makeText(
                            this@MachineListActivity,
                            "Count = ${snapshot.childrenCount}",
                            Toast.LENGTH_LONG
                        ).show()

                        val machine =
                            machineSnapshot.getValue(
                                Machine::class.java
                            )

                        if (
                            machine != null
                        ) {

                            machineList.add(
                                machine
                            )
                        }
                    }

                    filteredList.clear()

                    filteredList.addAll(
                        machineList
                    )

                    (
                            listView.adapter
                                    as BaseAdapter
                            )
                        .notifyDataSetChanged()

                    Toast.makeText(
                        this@MachineListActivity,
                        "Loaded: ${machineList.size}",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@MachineListActivity,
                        error.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    inner class MachineAdapter : BaseAdapter() {

        override fun getCount(): Int {
            return filteredList.size
        }

        override fun getItem(position: Int): Any {
            return filteredList[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView(
            position: Int,
            convertView: View?,
            parent: ViewGroup?
        ): View {

            val view = layoutInflater.inflate(
                android.R.layout.simple_list_item_2,
                parent,
                false
            )

            val title =
                view.findViewById<TextView>(
                    android.R.id.text1
                )

            val sub =
                view.findViewById<TextView>(
                    android.R.id.text2
                )

            val machine =
                filteredList[position]

            title.text =
                "🚜 " + machine.name

            sub.text =
                "Price: ₹${machine.price}/hour\n" +
                        "Location: ${machine.location}\n" +
                        "Condition: ${machine.condition}"

            view.setOnClickListener {

                val intent =
                    Intent(
                        this@MachineListActivity,
                        MachineDetailsActivity::class.java
                    )

                intent.putExtra(
                    "machineName",
                    machine.name
                )

                intent.putExtra(
                    "machinePrice",
                    machine.price.toString()
                )

                intent.putExtra(
                    "machineLocation",
                    machine.location
                )

                intent.putExtra(
                    "machineCondition",
                    machine.condition
                )

                intent.putExtra(
                    "machineImage",
                    machine.image
                )

                startActivity(intent)
            }

            return view
        }
    }
}