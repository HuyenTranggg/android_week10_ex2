package com.example.gmail

import android.os.Bundle
import android.view.Menu
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val emails = createDummyEmails()
        val adapter = EmailAdapter(emails)
        recyclerView.adapter = adapter

        // Logic để đóng banner
        val banner = findViewById<View>(R.id.banner)
        val closeButton = findViewById<View>(R.id.banner_close_button) // Giả sử bạn có nút đóng với id này
        closeButton.setOnClickListener {
            banner.visibility = View.GONE
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    private fun createDummyEmails(): List<Email> {
        return listOf(
            Email("Edurila.com", "\$19 Only (First 10 spots) - Bestselling...", "Are you looking to Learn Web Designin...", "12:34 PM", 'E', ContextCompat.getColor(this, R.color.sender_blue)),
            Email("Chris Abad", "Help make Campaign Monitor better", "Let us know your thoughts! No Images...", "11:22 AM", 'C', ContextCompat.getColor(this, R.color.sender_orange)),
            Email("Tuto.com", "8h de formation gratuite et les nouvea...", "Photoshop, SEO, Blender, CSS, WordPre...", "11:04 AM", 'T', ContextCompat.getColor(this, R.color.sender_green)),
            Email("support", "Société Ovh : suivi de vos services - hp...", "SAS OVH - http://www.ovh.com 2 rue K...", "10:26 AM", 'S', ContextCompat.getColor(this, R.color.sender_gray)),
            Email("Matt from Ionic", "The New Ionic Creator Is Here!", "Announcing the all-new Creator, build...", "10:05 AM", 'M', ContextCompat.getColor(this, R.color.sender_light_green))
        )
    }
}