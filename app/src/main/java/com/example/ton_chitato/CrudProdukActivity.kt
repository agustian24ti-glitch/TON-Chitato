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
import com.example.ton_chitato.databinding.ActivityCrudProdukBinding
import com.example.ton_chitato.databinding.ItemCrudProdukBinding
import kotlinx.coroutines.launch

class CrudProdukActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCrudProdukBinding
    private var editingProdukId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCrudProdukBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBackHome.setOnClickListener {
            finish()
        }

        binding.rvCrudProduk.layoutManager = LinearLayoutManager(this)

        binding.btnSimpanProduk.setOnClickListener {
            val nama = binding.etNamaProduk.text.toString().trim()
            val hargaStr = binding.etHargaProduk.text.toString().trim()
            val varian = binding.etVarianProduk.text.toString().trim()

            if (nama.isEmpty() || hargaStr.isEmpty() || varian.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data produk!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val harga = hargaStr.toIntOrNull() ?: 0
            if (editingProdukId == null) {
                tambahProduk(nama, harga, varian)
            } else {
                updateProduk(editingProdukId!!, nama, harga, varian)
            }
        }

        binding.btnBatalEditProduk.setOnClickListener {
            resetForm()
        }

        loadProduk()
    }

    private fun loadProduk() {
        lifecycleScope.launch {
            try {
                val listProduk = SupabaseClient.apiService.getAllProduk()
                binding.rvCrudProduk.adapter = CrudProdukAdapter(
                    items = listProduk,
                    onEdit = { produk ->
                        editingProdukId = produk.id
                        binding.etNamaProduk.setText(produk.nama_produk)
                        binding.etHargaProduk.setText(produk.harga.toString())
                        binding.etVarianProduk.setText(produk.varian)
                        binding.btnSimpanProduk.text = "Update Produk"
                        binding.btnBatalEditProduk.visibility = View.VISIBLE
                    },
                    onDelete = { produk ->
                        produk.id?.let { hapusProduk(it) }
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(this@CrudProdukActivity, "Gagal memuat: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun tambahProduk(nama: String, harga: Int, varian: String) {
        lifecycleScope.launch {
            try {
                val response = SupabaseClient.apiService.createProduk(
                    ProdukChitatoSupabase(nama_produk = nama, harga = harga, varian = varian)
                )
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudProdukActivity, "Produk ditambahkan!", Toast.LENGTH_SHORT).show()
                    resetForm()
                    loadProduk()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudProdukActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateProduk(id: Int, nama: String, harga: Int, varian: String) {
        lifecycleScope.launch {
            try {
                val body = mapOf("nama_produk" to nama, "harga" to harga, "varian" to varian)
                val response = SupabaseClient.apiService.updateProduk("eq.$id", body)
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudProdukActivity, "Produk diperbarui!", Toast.LENGTH_SHORT).show()
                    resetForm()
                    loadProduk()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudProdukActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun hapusProduk(id: Int) {
        lifecycleScope.launch {
            try {
                val response = SupabaseClient.apiService.deleteProduk("eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@CrudProdukActivity, "Produk dihapus!", Toast.LENGTH_SHORT).show()
                    loadProduk()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CrudProdukActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resetForm() {
        editingProdukId = null
        binding.etNamaProduk.text.clear()
        binding.etHargaProduk.text.clear()
        binding.etVarianProduk.text.clear()
        binding.btnSimpanProduk.text = "Tambah Produk"
        binding.btnBatalEditProduk.visibility = View.GONE
    }

    inner class CrudProdukAdapter(
        private val items: List<ProdukChitatoSupabase>,
        private val onEdit: (ProdukChitatoSupabase) -> Unit,
        private val onDelete: (ProdukChitatoSupabase) -> Unit
    ) : RecyclerView.Adapter<CrudProdukAdapter.ViewHolder>() {

        inner class ViewHolder(val itemBinding: ItemCrudProdukBinding) :
            RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val b = ItemCrudProdukBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return ViewHolder(b)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.itemBinding.tvItemNamaProduk.text = item.nama_produk
            holder.itemBinding.tvItemDetailProduk.text = "Varian: ${item.varian} | Harga: Rp ${item.harga}"
            holder.itemBinding.btnEditProduk.setOnClickListener { onEdit(item) }
            holder.itemBinding.btnHapusProduk.setOnClickListener { onDelete(item) }
        }

        override fun getItemCount(): Int = items.size
    }
}