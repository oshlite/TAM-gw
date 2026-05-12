package com.example.kendaraan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout
import com.example.kendaraan.fragments.DaratFragment
import com.example.kendaraan.fragments.LautFragment
import com.example.kendaraan.fragments.UdaraFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabs = findViewById<TabLayout>(R.id.tabLayout)
        tabs.addTab(tabs.newTab().setText("Darat").setIcon(R.drawable.ic_darat))
        tabs.addTab(tabs.newTab().setText("Laut").setIcon(R.drawable.ic_laut))
        tabs.addTab(tabs.newTab().setText("Udara").setIcon(R.drawable.ic_udara))

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DaratFragment())
            .commit()

        tabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                val frag = when (tab.position) {
                    0 -> DaratFragment()
                    1 -> LautFragment()
                    else -> UdaraFragment()
                }
                supportFragmentManager.beginTransaction()
                    .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
                    .replace(R.id.fragment_container, frag)
                    .commit()
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }
}
