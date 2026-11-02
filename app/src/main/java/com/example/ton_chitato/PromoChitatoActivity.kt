package com.example.ton_chitato

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ton_chitato.databinding.ActivityPromoChitatoBinding
import com.google.android.material.chip.Chip

class PromoChitatoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPromoChitatoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPromoChitatoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnKlaimPromo.setOnClickListener {
            val email = binding.etEmail.text.toString()
            Toast.makeText(this, "Voucher dikirim ke: $email", Toast.LENGTH_SHORT).show()
        }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            val selectedChipId = checkedIds.firstOrNull()
            if (selectedChipId != null) {
                val chip = group.findViewById<Chip>(selectedChipId)
                Toast.makeText(this, "Kategori: ${chip.text}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}