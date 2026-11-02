package com.example.ton_chitato

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.ton_chitato.databinding.FragmentTabCBinding

class TabCFragment : Fragment() {

    private var _binding: FragmentTabCBinding? = null
    private val binding get() = _binding!!

    private val productList = listOf(
        ProductModel("Chitato Sapi Panggang 68g", "Rp 11.500", "https://picsum.photos/seed/chitato1/400/300"),
        ProductModel("Chitato Keju Supreme 68g", "Rp 11.500", "https://picsum.photos/seed/chitato2/400/300"),
        ProductModel("Chitato Ayam Bumbu 68g", "Rp 11.500", "https://picsum.photos/seed/chitato3/400/300"),
        ProductModel("Chitato Indomie Goreng 68g", "Rp 12.000", "https://picsum.photos/seed/chitato4/400/300"),
        ProductModel("Chitato Lite Rumput Laut 68g", "Rp 12.500", "https://picsum.photos/seed/chitato5/400/300"),
        ProductModel("Chitato Lite Salmon Teriyaki", "Rp 12.500", "https://picsum.photos/seed/chitato6/400/300"),
        ProductModel("Chitato Sapi Panggang 120g", "Rp 19.500", "https://picsum.photos/seed/chitato7/400/300"),
        ProductModel("Chitato Ayam Barbeque 68g", "Rp 11.500", "https://picsum.photos/seed/chitato8/400/300"),
        ProductModel("Chitato Lite Abon Sapi 68g", "Rp 12.500", "https://picsum.photos/seed/chitato9/400/300"),
        ProductModel("Chitato Party Pack 168g", "Rp 25.000", "https://picsum.photos/seed/chitato10/400/300"),
        ProductModel("Chitato Sapi Panggang Dus (30 pcs)", "Rp 310.000", "https://picsum.photos/seed/chitato11/400/300"),
        ProductModel("Chitato Keju Supreme Dus (30 pcs)", "Rp 310.000", "https://picsum.photos/seed/chitato12/400/300")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabCBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ProductAdapter(productList) { selectedItem ->
            Toast.makeText(requireContext(), "Anda memilih ${selectedItem.name}", Toast.LENGTH_SHORT).show()
        }

        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            this.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}