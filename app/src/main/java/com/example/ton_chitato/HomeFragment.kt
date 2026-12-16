package com.example.ton_chitato

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.ton_chitato.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnMyProjectHome.setOnClickListener {
            startActivity(Intent(requireContext(), DetailSnackActivity::class.java))
        }

        binding.btnPromoChitato.setOnClickListener {
            startActivity(Intent(requireContext(), PromoChitatoActivity::class.java))
        }

        binding.btnKatalogTab.setOnClickListener {
            startActivity(Intent(requireContext(), KatalogTabActivity::class.java))
        }

        binding.btnCrudProduk.setOnClickListener {
            startActivity(Intent(requireContext(), CrudProdukActivity::class.java))
        }

        binding.btnCrudUlasan.setOnClickListener {
            startActivity(Intent(requireContext(), CrudUlasanActivity::class.java))
        }

        binding.btnFavoriteOffline.setOnClickListener {
            startActivity(Intent(requireContext(), FavoriteSnackActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}