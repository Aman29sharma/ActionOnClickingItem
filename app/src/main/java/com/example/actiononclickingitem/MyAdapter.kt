package com.example.actiononclickingitem

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import de.hdodenhof.circleimageview.CircleImageView

class MyAdapter(private val context: Activity, private val arrayList: ArrayList<User>) :
    ArrayAdapter<User>(context, R.layout.eachitems, arrayList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = LayoutInflater.from(context).inflate(R.layout.eachitems, parent, false)

        val image = view.findViewById<CircleImageView>(R.id.ivProfileImage)
        val name = view.findViewById<TextView>(R.id.tvUserName)
        val lastMsg = view.findViewById<TextView>(R.id.tvLastMessage)
        val time = view.findViewById<TextView>(R.id.tvTimestamp)

        val user = arrayList[position]

        name.text = user.name
        lastMsg.text = user.lastMsg
        time.text = user.lastMsgTime
        image.setImageResource(user.imageId)

        return view
    }
}