package com.example.eventkampus.data

import com.example.eventkampus.R
import com.example.eventkampus.model.EventItem

object EventRepository {

    private val eventList = listOf(
        EventItem(
            id = 1,
            namaEvent = "Seminar Nasional Kecerdasan Buatan",
            penyelenggara = "Himpunan Mahasiswa Informatika",
            tanggal = "Sabtu, 10 Mei 2025 | 08.00 - 12.00 WIB",
            lokasi = "Aula Gedung A, Universitas Nusantara",
            deskripsi = "Seminar ini membahas perkembangan terkini di bidang Kecerdasan Buatan (AI) dan penerapannya dalam dunia industri. Pembicara tamu merupakan pakar AI dari perusahaan teknologi terkemuka. Peserta akan mendapatkan wawasan langsung mengenai tren AI, machine learning, dan dampaknya terhadap dunia kerja masa depan.",
            imageResId = R.drawable.seminar_ai,
            kategori = "Seminar"
        ),
        EventItem(
            id = 2,
            namaEvent = "Lomba Karya Tulis Ilmiah Mahasiswa",
            penyelenggara = "Badan Eksekutif Mahasiswa (BEM)",
            tanggal = "Minggu, 18 Mei 2025 | 09.00 - 16.00 WIB",
            lokasi = "Gedung Rektorat Lt. 3, Universitas Nusantara",
            deskripsi = "Kompetisi Karya Tulis Ilmiah tingkat nasional yang terbuka untuk seluruh mahasiswa aktif. Tema tahun ini adalah 'Inovasi Teknologi untuk Indonesia Berkelanjutan'. Peserta dapat mendaftar secara individu maupun tim dengan maksimal 3 orang. Hadiah utama senilai Rp 5.000.000 menanti para pemenang.",
            imageResId = R.drawable.lomba_lkti,
            kategori = "Lomba"
        ),
        EventItem(
            id = 3,
            namaEvent = "Workshop UI/UX Design dengan Figma",
            penyelenggara = "Komunitas Developer Kampus",
            tanggal = "Sabtu, 24 Mei 2025 | 13.00 - 17.00 WIB",
            lokasi = "Lab Komputer Gedung B, Universitas Nusantara",
            deskripsi = "Workshop praktis bagi mahasiswa yang ingin mempelajari dasar-dasar desain UI/UX menggunakan tools Figma. Peserta akan belajar membuat wireframe, prototype interaktif, dan memahami prinsip user-centered design. Tempat terbatas hanya untuk 30 peserta, jadi segera daftarkan dirimu!",
            imageResId = R.drawable.workshop_figma,
            kategori = "Workshop"
        ),
        EventItem(
            id = 4,
            namaEvent = "Lomba Mobile App Competition 2025",
            penyelenggara = "Fakultas Ilmu Komputer",
            tanggal = "Sabtu, 7 Juni 2025 | 08.00 - 18.00 WIB",
            lokasi = "Auditorium Utama, Universitas Nusantara",
            deskripsi = "Ajang bergengsi bagi para mahasiswa developer untuk menampilkan inovasi aplikasi mobile terbaik mereka. Kategori lomba meliputi aplikasi Android dan iOS. Tim terdiri dari 2-4 orang mahasiswa. Pemenang berkesempatan mempresentasikan karyanya di hadapan investor dan perusahaan teknologi terkemuka.",
            imageResId = R.drawable.mobile_competion,
            kategori = "Lomba"
        ),
        EventItem(
            id = 5,
            namaEvent = "Seminar Karir & Kesiapan Dunia Kerja",
            penyelenggara = "Pusat Karir Universitas Nusantara",
            tanggal = "Jumat, 13 Juni 2025 | 09.00 - 13.00 WIB",
            lokasi = "Aula Gedung C, Universitas Nusantara",
            deskripsi = "Seminar yang dirancang untuk mempersiapkan mahasiswa tingkat akhir memasuki dunia kerja. Topik yang dibahas meliputi cara membuat CV yang menarik, teknik wawancara kerja, personal branding, dan tips sukses berkarir di era digital. Hadir langsung HRD dari 10 perusahaan ternama.",
            imageResId = R.drawable.seminar_karir,
            kategori = "Seminar"
        )
    )

    fun getEvents(): List<EventItem> {
        return eventList
    }

    fun getEventById(id: Int): EventItem? {
        return eventList.find { it.id == id }
    }
}