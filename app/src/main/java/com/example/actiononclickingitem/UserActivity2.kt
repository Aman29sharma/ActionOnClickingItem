package com.example.actiononclickingitem

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import de.hdodenhof.circleimageview.CircleImageView

class UserActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user2)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val imageId = intent.getIntExtra("imageId", R.drawable.red_kurta_pic)

        findViewById<TextView>(R.id.tVName).text = name ?: "No Name"
        findViewById<TextView>(R.id.tVPhone).text = phone ?: "No Phone"
        findViewById<CircleImageView>(R.id.ivProfileImage).setImageResource(imageId)
    }
}