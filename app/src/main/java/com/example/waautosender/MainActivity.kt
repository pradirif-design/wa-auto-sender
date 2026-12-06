package com.example.waautosender

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private lateinit var phone: EditText
    private lateinit var message: EditText
    private lateinit var count: EditText
    private lateinit var status: TextView
    private var prepared = 0
    private var total = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(Color.rgb(248, 250, 252))
        }

        fun label(text: String) = TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(Color.DKGRAY)
            setPadding(0, 14, 0, 6)
        }
        fun field(hintText: String, multiline: Boolean = false) = EditText(this).apply {
            hint = hintText
            textSize = 16f
            setSingleLine(!multiline)
            if (multiline) minLines = 3
        }
        fun button(text: String) = Button(this).apply { this.text = text }

        root.addView(TextView(this).apply {
            text = "WA Auto Sender"
            textSize = 25f
            setTextColor(Color.rgb(20, 90, 65))
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "Siapkan pesan WhatsApp untuk dikirim secara manual."
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
        })

        root.addView(label("Nomor WhatsApp (kode negara, tanpa +)"))
        phone = field("Contoh: 6281234567890")
        root.addView(phone)

        root.addView(label("Isi pesan"))
        message = field("Tulis pesan di sini...", true)
        root.addView(message)

        root.addView(label("Jumlah pesan yang ingin disiapkan"))
        count = field("1")
        count.inputType = android.text.InputType.TYPE_CLASS_NUMBER
        root.addView(count)

        val prepare = button("Siapkan pesan di WhatsApp")
        root.addView(prepare)
        val next = button("Buka pesan berikutnya")
        root.addView(next)

        status = TextView(this).apply {
            text = "Isi nomor dan pesan, lalu tekan Siapkan."
            textSize = 14f
            setTextColor(Color.DKGRAY)
            setPadding(0, 18, 0, 0)
        }
        root.addView(status)

        root.addView(TextView(this).apply {
            text = "\nCatatan: aplikasi ini tidak menekan tombol Kirim secara otomatis. " +
                "Setiap pesan dibuka di WhatsApp dan harus kamu tinjau serta kirim sendiri. " +
                "Gunakan hanya untuk nomor sendiri atau penerima yang telah menyetujui."
            textSize = 12f
            setTextColor(Color.GRAY)
        })

        prepare.setOnClickListener {
            val rawPhone = phone.text.toString().trim().replace("+", "").replace(" ", "")
            val msg = message.text.toString().trim()
            val n = count.text.toString().toIntOrNull() ?: 1
            if (rawPhone.length < 8 || msg.isBlank() || n !in 1..50) {
                status.text = "Periksa nomor, isi pesan, dan jumlah (1–50)."
                return@setOnClickListener
            }
            total = n
            prepared = 0
            openNext(rawPhone, msg)
        }

        next.setOnClickListener {
            val rawPhone = phone.text.toString().trim().replace("+", "").replace(" ", "")
            val msg = message.text.toString().trim()
            val n = count.text.toString().toIntOrNull() ?: 1
            if (rawPhone.length < 8 || msg.isBlank() || n !in 1..50) {
                status.text = "Periksa kembali data pesan."
            } else {
                total = n
                openNext(rawPhone, msg)
            }
        }

        setContentView(root)
    }

    private fun openNext(rawPhone: String, msg: String) {
        if (prepared >= total) {
            status.text = "Selesai menyiapkan $total pesan."
            return
        }
        val url = "https://wa.me/$rawPhone?text=${Uri.encode(msg)}"
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            prepared++
            status.text = "Pesan $prepared dari $total dibuka. Tinjau lalu tekan Kirim di WhatsApp."
        } catch (e: Exception) {
            status.text = "WhatsApp tidak dapat dibuka. Pastikan WhatsApp terpasang."
        }
    }
}
