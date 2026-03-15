package com.example.recyclerview

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var myRecyclerView: RecyclerView
    lateinit var newsArrayList : ArrayList<News>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        myRecyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        var newsImageArray = arrayOf(
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5
        )

        var newsHeadingArray = arrayOf(
            "Aptera Reaches Milestone in Solar-Powered Vehicle Production",
            "HP Renaissance: Navigating Memory Storms and the AI Horizon",
            "Data Centers in Space: Pi in the Sky or AI Hallucination?",
            "4 AI-Driven Outcomes Could Define the Future of Humanity",
            "An AI Survival Guide for Curating Your Digital Inner Circle"
        )

        // set krenge ki scroll horizontally vertically kese hoga
        myRecyclerView.layoutManager = LinearLayoutManager(this)

        newsArrayList = arrayListOf<News>()

        for(index in newsImageArray.indices){
            var news = News(newsHeadingArray[index], newsImageArray[index])
            newsArrayList.add(news)
        }

        myRecyclerView.adapter = MyAdapter(newsArrayList, this)


    }
}