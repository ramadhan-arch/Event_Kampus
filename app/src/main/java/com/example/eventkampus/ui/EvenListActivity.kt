package com.example.eventkampus.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.eventkampus.R
import com.example.eventkampus.adapter.EventAdapter
import com.example.eventkampus.data.EventRepository

class EventListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_list)

        val listView = findViewById<ListView>(R.id.listViewEvent)

        // Ambil data dari Repository (BUKAN hardcode di sini)
        val events = EventRepository.getEvents()

        // Set custom adapter
        val adapter = EventAdapter(this, events)
        listView.adapter = adapter

        // Navigasi ke detail saat item diklik
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedEvent = events[position]

            // Kirim hanya ID event (bukan objek utuh)
            val intent = Intent(this, EventDetailActivity::class.java)
            intent.putExtra("EVENT_ID", selectedEvent.id)
            startActivity(intent)
        }
    }
}