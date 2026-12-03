package com.example.quranapp.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.adapter.HadithAdapter
import com.example.quranapp.api.HadithApiInterface
import com.example.quranapp.api.HadithApiUtilities
import com.example.quranapp.databinding.FragmentHadithBinding
import com.example.quranapp.repository.HadithRepository
import com.example.quranapp.viewmodel.HadithViewModel
import com.example.quranapp.viewmodel.HadithViewModelFactory

class HadithFragment : Fragment() {
    private var _binding: FragmentHadithBinding? = null
    private val binding get() = _binding!!
    private lateinit var hadithAdapter: HadithAdapter
    private lateinit var viewModel: HadithViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHadithBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupViewModel()
        observeHadith()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecyclerView() {
        hadithAdapter = HadithAdapter(emptyList())
        binding.recyclerViewHadith.apply {
            layoutManager = LinearLayoutManager(this@HadithFragment.context)
            adapter = hadithAdapter
        }
    }

    private fun setupViewModel() {
        val apiInterface = HadithApiUtilities.getInstance().create(HadithApiInterface::class.java)
        val repository = HadithRepository(apiInterface)
        val factory = HadithViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[HadithViewModel::class.java]
    }

    private fun observeHadith() {
        viewModel.hadith.observe(viewLifecycleOwner) { hadithList ->
            hadithAdapter.updateList(hadithList)
        }
    }
}