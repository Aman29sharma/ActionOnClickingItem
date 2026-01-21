package com.example.actiononclickingitem

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var userArrayList: ArrayList<User>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = arrayOf("Aman Sharma", "Virat Kohli", "Rohit Sharma", "Hardik Pandya", "KL Rahul")
        val lastMsg = arrayOf("Hey wassup", "I'm Fine", "Good", "Awesome", "Excellent")
        val lastMsgTime = arrayOf("6:25 AM", "7:30 PM", "4:20 PM", "8:30 PM", "6:20 PM")
        val phoneNumber = arrayOf("7804200312", "6804200312", "8804200312", "9804200312", "9904200312")

        val imgId = intArrayOf(
            R.drawable.red_kurta_pic,
            R.drawable.pic_0,
            R.drawable.pic_1,
            R.drawable.pic_3,
            R.drawable.pic_4
        )

        userArrayList = ArrayList()

        for (i in name.indices) {
            userArrayList.add(
                User(name[i], lastMsg[i], lastMsgTime[i], phoneNumber[i], imgId[i])
            )
        }

        val listView = findViewById<ListView>(R.id.listview)
        listView.adapter = MyAdapter(this, userArrayList)

        // ListView item click listener
        listView.setOnItemClickListener { parent, view, position, id ->
            // Get the selected user
            val selectedUser = userArrayList[position]

            // Show a toast to confirm click is working
            Toast.makeText(this, "Clicked: ${selectedUser.name}", Toast.LENGTH_SHORT).show()

            // Create intent and pass data
            val intent = Intent(this, UserActivity2::class.java)
            intent.putExtra("name", selectedUser.name)
            intent.putExtra("phone", selectedUser.phoneNumber)
            intent.putExtra("imageId", selectedUser.imageId)

            // Start the activity
            startActivity(intent)
        }
    }
}