package com.example.uaptamm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val titles = resources.getStringArray(R.array.tab_titles)
        val pager = findViewById<ViewPager2>(R.id.viewPager)
        pager.adapter = object : androidx.viewpager2.adapter.FragmentStateAdapter(this) {
            override fun getItemCount() = 2
            override fun createFragment(position: Int) =
                if (position == 0) Tab1Fragment() else Tab2Fragment()
        }

        TabLayoutMediator(
            findViewById(com.google.android.material.R.id.tabLayout) /* or R.id.tabLayout */,
            pager
        ) { tab, pos ->
            tab.text = titles[pos]
        }.attach()
    }
}
