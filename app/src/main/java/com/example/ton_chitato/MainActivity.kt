package com.example.ton_chitato

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.ton_chitato.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val fragmentHome = HomeFragment()
    private val fragmentBarang = BarangFragment()
    private val fragmentPeminjaman = PeminjamanFragment()
    private val fragmentStatistik = StatistikFragment()
    private val fragmentProfil = ProfilFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load Fragment Home pertama kali
        loadFragment(fragmentHome)

        // Setup Listener Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(fragmentHome)
                R.id.nav_barang -> loadFragment(fragmentBarang)
                R.id.nav_peminjaman -> loadFragment(fragmentPeminjaman)
                R.id.nav_statistik -> loadFragment(fragmentStatistik)
                R.id.nav_profil -> loadFragment(fragmentProfil)
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
        return true
    }
}