package com.example.quranapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.adapter.AyahAdapter
import com.example.quranapp.databinding.FragmentAyahBinding
import com.example.quranapp.repository.QuranRepository
import com.example.quranapp.viewmodel.QuranViewModel
import com.example.quranapp.viewmodel.QuranViewModelFactory
import kotlinx.coroutines.launch

class AyahFragment : Fragment() {
    private var _binding: FragmentAyahBinding? = null
    private val binding get() = _binding!!
    private lateinit var ayahAdapter: AyahAdapter
    private lateinit var viewModel: QuranViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?, ): View {
        _binding = FragmentAyahBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val surahNumber = arguments?.getInt("surahNumber", 1) ?: 1
        setupRecyclerView()
        setupViewModel()
        observeAyahs()
        viewModel.getAyah(surahNumber)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun setupRecyclerView() {
        ayahAdapter = AyahAdapter(emptyList())
        binding.recyclerViewAyah.apply {
            layoutManager = LinearLayoutManager(this@AyahFragment.context)
            adapter = ayahAdapter
        }
    }
    private fun setupViewModel() {
        val repository = QuranRepository()
        val factory = QuranViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[QuranViewModel::class.java]
    }
    private fun observeAyahs() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ayahList.collect { ayahs ->
                ayahAdapter.updateList(ayahs)
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isAyahLoading.collect { isLoading ->
                binding.loadingAyahs.visibility =
                    if (isLoading) View.VISIBLE else View.GONE
            }
        }
    }
}