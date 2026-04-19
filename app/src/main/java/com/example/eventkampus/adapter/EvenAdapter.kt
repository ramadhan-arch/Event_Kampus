package com.example.eventkampus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.eventkampus.R
import com.example.eventkampus.model.EventItem

class EventAdapter(
    private val context: Context,
    private val eventList: List<EventItem>
) : BaseAdapter() {

    override fun getCount(): Int = eventList.size

    override fun getItem(position: Int): EventItem = eventList[position]

    override fun getItemId(position: Int): Long = eventList[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_event, parent, false)

        val event = getItem(position)

        val imgEvent = view.findViewById<ImageView>(R.id.imgEvent)
        val tvNamaEvent = view.findViewById<TextView>(R.id.tvNamaEvent)
        val tvKategori = view.findViewById<TextView>(R.id.tvKategori)
        val tvTanggal = view.findViewById<TextView>(R.id.tvTanggal)
        val tvLokasi = view.findViewById<TextView>(R.id.tvLokasi)

        imgEvent.setImageResource(event.imageResId)
        tvNamaEvent.text = event.namaEvent
        tvKategori.text = event.kategori
        tvTanggal.text = event.tanggal
        tvLokasi.text = event.lokasi

        // Warna badge kategori
        val badgeColor = when (event.kategori) {
            "Seminar" -> R.color.badge_seminar
            "Lomba" -> R.color.badge_lomba
            "Workshop" -> R.color.badge_workshop
            else -> R.color.badge_seminar
        }
        tvKategori.setBackgroundResource(badgeColor)

        return view
    }
}