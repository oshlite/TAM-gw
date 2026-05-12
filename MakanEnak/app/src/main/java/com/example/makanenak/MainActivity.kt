package com.example.makanenak

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {
    private lateinit var tabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi TabLayout
        tabLayout = findViewById(R.id.tab_layout)
        tabLayout.addTab(tabLayout.newTab().setText("Makanan Berat"))
        tabLayout.addTab(tabLayout.newTab().setText("Minuman Segar"))
        tabLayout.addTab(tabLayout.newTab().setText("Snacks"))

        // 2. Tampilkan default fragment di Tab1
        replaceFragment(MakananBeratFragment())

        // 3. Listener utk pindah-pindah fragment
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> replaceFragment(MakananBeratFragment())
                    1 -> {
                        // nanti diganti MinumanSegarFragment()
                        // sementara kita pakai placeholder putih polos
                        replaceFragment(MinumanSegarFragment())
                    }
                    2 -> {
                        // nanti diganti SnacksFragment()
                        replaceFragment(SnacksFragment())
                    }
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    /** Fungsi bantu untuk replace fragment di container */
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
