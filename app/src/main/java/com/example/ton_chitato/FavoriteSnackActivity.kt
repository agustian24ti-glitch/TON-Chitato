package com.example.ton_chitato

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ton_chitato.databinding.ActivityFavoriteSnackBinding
import com.example.ton_chitato.room.AppDatabase
import com.example.ton_chitato.room.FavoriteSnack
import com.example.ton_chitato.room.FavoriteSnackAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FavoriteSnackActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoriteSnackBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: FavoriteSnackAdapter
    private var editingSnack: FavoriteSnack? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoriteSnackBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        binding.btnKembali.setOnClickListener {
            finish()
        }

        adapter = FavoriteSnackAdapter(
            listSnack = emptyList(),
            onEditClick = { snack ->
                editingSnack = snack
                binding.etNamaProduk.setText(snack.namaProduk)
                binding.etVarianRasa.setText(snack.varianRasa)
                binding.etHarga.setText(snack.harga.toString())
                binding.etJumlah.setText(snack.jumlah.toString())
                binding.btnSimpan.text = "Update Data Snack"
            },
            onDeleteClick = { snack ->
                lifecycleScope.launch(Dispatchers.IO) {
                    db.favoriteSnackDao().deleteFavorite(snack)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@FavoriteSnackActivity, "Dihapus dari keranjang", Toast.LENGTH_SHORT).show()
                        loadData()
                    }
                }
            }
        )

        binding.rvFavoriteSnacks.layoutManager = LinearLayoutManager(this)
        binding.rvFavoriteSnacks.adapter = adapter

        binding.btnSimpan.setOnClickListener {
            simpanAtauUpdateData()
        }

        loadData()
    }

    private fun simpanAtauUpdateData() {
        val nama = binding.etNamaProduk.text.toString().trim()
        val varian = binding.etVarianRasa.text.toString().trim()
        val harga = binding.etHarga.text.toString().toIntOrNull() ?: 0
        val jumlah = binding.etJumlah.text.toString().toIntOrNull() ?: 1

        if (nama.isEmpty() || varian.isEmpty() || harga <= 0) {
            Toast.makeText(this, "Lengkapi nama, varian, dan harga!", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch(Dispatchers.IO) {
            if (editingSnack == null) {
                val snackBaru = FavoriteSnack(nama, varian, harga, jumlah)
                db.favoriteSnackDao().insertFavorite(snackBaru)
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@FavoriteSnackActivity, "Tersimpan secara offline!", Toast.LENGTH_SHORT).show()
                }
            } else {
                val target = editingSnack!!
                target.namaProduk = nama
                target.varianRasa = varian
                target.harga = harga
                target.jumlah = jumlah
                db.favoriteSnackDao().updateFavorite(target)
                editingSnack = null
                withContext(Dispatchers.Main) {
                    binding.btnSimpan.text = "Simpan ke Keranjang Offline"
                    Toast.makeText(this@FavoriteSnackActivity, "Data berhasil diupdate!", Toast.LENGTH_SHORT).show()
                }
            }

            withContext(Dispatchers.Main) {
                binding.etNamaProduk.text.clear()
                binding.etVarianRasa.text.clear()
                binding.etHarga.text.clear()
                binding.etJumlah.text.clear()
                loadData()
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch(Dispatchers.IO) {
            val data = db.favoriteSnackDao().getAllFavorites()
            withContext(Dispatchers.Main) {
                adapter.updateData(data)
            }
        }
    }
}