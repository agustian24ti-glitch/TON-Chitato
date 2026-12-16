package com.example.ton_chitato.room

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ton_chitato.databinding.ItemFavoriteSnackBinding

class FavoriteSnackAdapter(
    private var listSnack: List<FavoriteSnack>,
    private val onEditClick: (FavoriteSnack) -> Unit,
    private val onDeleteClick: (FavoriteSnack) -> Unit
) : RecyclerView.Adapter<FavoriteSnackAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFavoriteSnackBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteSnackBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listSnack[position]
        val total = item.harga * item.jumlah

        holder.binding.tvNamaProduk.text = item.namaProduk
        holder.binding.tvVarianRasa.text = "Varian: ${item.varianRasa}"
        holder.binding.tvHargaJumlah.text = "Rp ${item.harga} x ${item.jumlah} = Rp $total"

        holder.binding.btnEdit.setOnClickListener { onEditClick(item) }
        holder.binding.btnHapus.setOnClickListener { onDeleteClick(item) }
    }

    override fun getItemCount(): Int = listSnack.size

    fun updateData(newList: List<FavoriteSnack>) {
        listSnack = newList
        notifyDataSetChanged()
    }
}