package com.example.eventkampus.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.eventkampus.R
import com.example.eventkampus.data.EventRepository

class EventDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_detail)

        // Terima ID dari Intent
        val eventId = intent.getIntExtra("EVENT_ID", -1)

        // Ambil data lengkap dari Repository berdasarkan ID
        val event = EventRepository.getEventById(eventId)

        if (event == null) {
            Toast.makeText(this, "Event tidak ditemukan!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Bind data ke View
        val imgEvent = findViewById<ImageView>(R.id.imgEventDetail)
        val tvNama = findViewById<TextView>(R.id.tvDetailNama)
        val tvKategori = findViewById<TextView>(R.id.tvDetailKategori)
        val tvPenyelenggara = findViewById<TextView>(R.id.tvDetailPenyelenggara)
        val tvTanggal = findViewById<TextView>(R.id.tvDetailTanggal)
        val tvLokasi = findViewById<TextView>(R.id.tvDetailLokasi)
        val tvDeskripsi = findViewById<TextView>(R.id.tvDetailDeskripsi)
        val btnDaftar = findViewById<Button>(R.id.btnDaftarEvent)

        imgEvent.setImageResource(event.imageResId)
        tvNama.text = event.namaEvent
        tvKategori.text = event.kategori
        tvPenyelenggara.text = "Penyelenggara: ${event.penyelenggara}"
        tvTanggal.text = "📅 ${event.tanggal}"
        tvLokasi.text = "📍 ${event.lokasi}"
        tvDeskripsi.text = event.deskripsi

        // Tombol Daftar Event
        btnDaftar.setOnClickListener {
            Toast.makeText(
                this,
                "✅ Anda telah mendaftar pada acara:\n${event.namaEvent}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}