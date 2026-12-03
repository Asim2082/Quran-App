
package com.example.quranapp.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.adapter.JuzAyahAdapter
import com.example.quranapp.databinding.FragmentJuzAyahBinding
import com.example.quranapp.repository.QuranRepository
import com.example.quranapp.viewmodel.QuranViewModel
import com.example.quranapp.viewmodel.QuranViewModelFactory
import kotlinx.coroutines.launch

class JuzAyahFragment : Fragment() {

    private var _binding: FragmentJuzAyahBinding? = null
    private val binding get() = _binding!!

    private lateinit var juzAyahAdapter: JuzAyahAdapter
    private lateinit var viewModel: QuranViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJuzAyahBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViewModel()
        setupRecyclerView()
        observeJuzAyahs()
        val juzNumber = arguments?.getInt("JUZ_NUMBER", 1) ?: 1
        viewModel.getJuzAyahs(juzNumber)
    }
    private fun setupViewModel() {
        val repository = QuranRepository()
        val factory = QuranViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[QuranViewModel::class.java]
    }
    private fun setupRecyclerView() {
        juzAyahAdapter = JuzAyahAdapter(emptyList())
        binding.recyclerViewJuzAyahs.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = juzAyahAdapter
        }
    }


    private fun observeJuzAyahs() {

        // Observe Juz Ayah List
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.juzAyahList.collect { list ->
                juzAyahAdapter.updateList(list)
            }
        }

        // Observe Juz Ayah Loading
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isJuzAyahLoading.collect { isLoading ->
                binding.loadingJuzAyahs.visibility =
                    if (isLoading) View.VISIBLE else View.GONE
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
