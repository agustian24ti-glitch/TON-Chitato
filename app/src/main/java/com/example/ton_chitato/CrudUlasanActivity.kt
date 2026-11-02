package com.example.ton_chitato

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ton_chitato.databinding.ActivityCrudUlasanBinding
import com.example.ton_chitato.databinding.ItemCrudUlasanBinding
import kotlinx.coroutines.launch

class CrudUlasanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCrudUlasanBinding
    private var editingUlasanId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCrudUlasanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvCrudUlasan.layoutManager = LinearLayoutManager(this)

        binding.btnSimpanUlasan.setOnClickListener {
            val pembeli = binding.etNamaPembeli.text.toString().trim()
            val rasa = binding.etRasaFavorit.text.toString().trim()
            val komentar = binding.etKomentar.text.toString().trim()

            if (pembeli.isEmpty() || rasa.isEmpty() || komentar.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua kolom ulasan!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingUlasanId == null) {
                tambahUlasan(pembeli, rasa, komentar)
            } else {
                updateUlasan(editingUlasanId!!, pembeli, rasa, komentar)
            }
        }

        binding.btnBatalEditUlasan.setOnClickListener {
            resetForm()
        }

        loadUlasan()
    }

    private fun loadUlasan() {
        lifecycleScope.launch {
            try {
                val listUlasan = SupabaseClient.apiService.getAllUlasan()
                binding.rvCrudUlasan.adapter = CrudUlasanAdapter(
                    items = listUlasan,
                    onEdit = { ulasan ->
                        editingUlasanId = ulasan.id
                        binding.etNamaPembeli.setText(ulasan.nama_pembeli)
                        binding.etRasaFavorit.setText(ulasan.rasa_favorit)
                        binding.etKomentar.setText(ulasan.komentar)
                        binding.btnSimpanUlasan.text = "Update Ulasan"
                        binding.btnBatalEditUlasan.visibility = View.VISIBLE
                    },
                    onDelete = { ulasan ->
                        ulasan.id?.let { hapusUlasan(it) }
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(this@CrudUlasanActivity, "Gagal memuat: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun tambahUlasan(pembeli: String, rasa: String, komentar: String) {
        lifecycleScope.launch {
            try {
                val response = SupabaseClient.apiService.createUlasan(
                    UlasanSnackSupabase(nama_pembeli = pembeli, rasa_favorit = rasa, komentar = komentar)
                )
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudUlasanActivity, "Ulasan dikirim!", Toast.LENGTH_SHORT).show()
                    resetForm()
                    loadUlasan()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudUlasanActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateUlasan(id: Int, pembeli: String, rasa: String, komentar: String) {
        lifecycleScope.launch {
            try {
                val body = mapOf("nama_pembeli" to pembeli, "rasa_favorit" to rasa, "komentar" to komentar)
                val response = SupabaseClient.apiService.updateUlasan("eq.$id", body)
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudUlasanActivity, "Ulasan diperbarui!", Toast.LENGTH_SHORT).show()
                    resetForm()
                    loadUlasan()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudUlasanActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun hapusUlasan(id: Int) {
        lifecycleScope.launch {
            try {
                val response = SupabaseClient.apiService.deleteUlasan("eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudUlasanActivity, "Ulasan dihapus!", Toast.LENGTH_SHORT).show()
                    loadUlasan()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudUlasanActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resetForm() {
        editingUlasanId = null
        binding.etNamaPembeli.text.clear()
        binding.etRasaFavorit.text.clear()
        binding.etKomentar.text.clear()
        binding.btnSimpanUlasan.text = "Kirim Ulasan"
        binding.btnBatalEditUlasan.visibility = View.GONE
    }

    inner class CrudUlasanAdapter(
        private val items: List<UlasanSnackSupabase>,
        private val onEdit: (UlasanSnackSupabase) -> Unit,
        private val onDelete: (UlasanSnackSupabase) -> Unit
    ) : RecyclerView.Adapter<CrudUlasanAdapter.ViewHolder>() {

        inner class ViewHolder(val itemBinding: ItemCrudUlasanBinding) :
            RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val b = ItemCrudUlasanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return ViewHolder(b)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.itemBinding.tvItemNamaPembeli.text = "${item.nama_pembeli} (${item.rasa_favorit})"
            holder.itemBinding.tvItemKomentar.text = item.komentar
            holder.itemBinding.btnEditUlasan.setOnClickListener { onEdit(item) }
            holder.itemBinding.btnHapusUlasan.setOnClickListener { onDelete(item) }
        }

        override fun getItemCount(): Int = items.size
    }
}