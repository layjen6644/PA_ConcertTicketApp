// Name: Layla Jenkins
// Date: 11/27/2026
// Assignment: 3.4 Performance Assessment: Concert Ticket Mobile App

package com.example.concertticketapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // add icon to action bar
        val actionBar = supportActionBar
        actionBar!!.setIcon(R.mipmap.ic_launcher_foreground)
        actionBar.setDisplayUseLogoEnabled(true)
        actionBar.setDisplayShowHomeEnabled(true)

        // get UI controls with the values
        val events = findViewById<Spinner>(R.id.selEvent)
        val tickets = findViewById<EditText>(R.id.numTickets)
        val total = findViewById<TextView>(R.id.txtTotal2)
        val btnCost = findViewById<Button>(R.id.btnCost)

        // Calculate cost when button is pushed
        btnCost.setOnClickListener {
            // Get the number of tickets entered
            val intTickets = tickets.text.toString().toInt()
            // Converting spinner choice to a value for calculations
            val choiceArr = resources.getStringArray(R.array.strarr_events)
            val eventSel = events.selectedItem.toString()
            // Set ticket price
            var ticketPrice = 0.0
            if (eventSel == choiceArr[0]) {
                ticketPrice = 49.99
            } else if (eventSel == choiceArr[1]) {
                ticketPrice = 45.99
            } else if (eventSel == choiceArr[2]) {
                ticketPrice = 42.99
            }

            val totalCost = intTickets * ticketPrice
            val txtTotal = String.format("%.2f", totalCost)
            total.text = "Total Cost: $.txtTotal"
        }
    }
}