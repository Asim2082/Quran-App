
package com.example.quranapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.adapter.JuzAdapter
import com.example.quranapp.adapter.JuzAyahAdapter
import com.example.quranapp.databinding.FragmentJuzBinding
import com.example.quranapp.repository.QuranRepository
import com.example.quranapp.viewmodel.QuranViewModel
import com.example.quranapp.viewmodel.QuranViewModelFactory
import kotlinx.coroutines.launch

class JuzFragment : Fragment() {
    private var _binding: FragmentJuzBinding? = null
    private val binding get() = _binding!!
    private lateinit var juzAdapter: JuzAdapter
    private lateinit var juzAyahAdapter: JuzAyahAdapter
    private lateinit var viewModel: QuranViewModel
    private var showingAyahs = false
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentJuzBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViewModel()
        setupRecyclerViews()
        observeJuz()
        observeJuzAyahs()
        viewModel.getAllJuz()
        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (showingAyahs) {
                        showJuzList()
                    } else {
                        isEnabled = false
                        requireActivity().onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        )
    }
    private fun setupViewModel() {
        val repository = QuranRepository()
        val factory = QuranViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[QuranViewModel::class.java]
    }
    private fun setupRecyclerViews() {
        juzAdapter = JuzAdapter(emptyList()) { selectedJuz ->
            showingAyahs = true
            binding.recyclerViewJuz.visibility = View.GONE
            binding.recyclerViewJuzAyahs.visibility = View.VISIBLE
            viewModel.getJuzAyahs(selectedJuz.number)
        }
        binding.recyclerViewJuz.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = juzAdapter
        }
        juzAyahAdapter = JuzAyahAdapter(emptyList())
        binding.recyclerViewJuzAyahs.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = juzAyahAdapter
        }
    }
    private fun observeJuz() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.juzList.collect { list ->
                juzAdapter.updateList(list)
            }
        }
    }
    private fun observeJuzAyahs() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.juzAyahList.collect { list ->
                juzAyahAdapter.updateList(list)
            }
        }
    }
    private fun showJuzList() {
        showingAyahs = false
        binding.recyclerViewJuzAyahs.visibility = View.GONE
        binding.recyclerViewJuz.visibility = View.VISIBLE
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
