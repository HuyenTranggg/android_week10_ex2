package com.example.gmail

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emails: List<Email>) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val senderImage: TextView = view.findViewById(R.id.sender_image)
        val senderName: TextView = view.findViewById(R.id.sender_name)
        val emailSubject: TextView = view.findViewById(R.id.email_subject)
        val emailPreview: TextView = view.findViewById(R.id.email_preview)
        val emailTime: TextView = view.findViewById(R.id.email_time)
        val starIcon: ImageView = view.findViewById(R.id.star_icon) // Thêm dòng này
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]
        holder.senderName.text = email.sender
        holder.emailSubject.text = email.subject
        holder.emailPreview.text = email.preview
        holder.emailTime.text = email.time
        holder.senderImage.text = email.senderInitial.toString()

        // Đổi màu nền cho chữ cái đầu
        val background = holder.senderImage.background as GradientDrawable
        background.setColor(email.color)
    }

    override fun getItemCount() = emails.size
}