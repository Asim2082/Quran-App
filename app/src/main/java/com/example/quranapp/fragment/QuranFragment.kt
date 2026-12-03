package com.example.quranapp.fragment

import android.os.Bundle
import android.view.GestureDetector
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.R
import com.example.quranapp.adapter.JuzAdapter
import com.example.quranapp.adapter.SurahAdapter
import com.example.quranapp.databinding.FragmentQuranBinding
import com.example.quranapp.repository.QuranRepository
import com.example.quranapp.viewmodel.QuranViewModel
import com.example.quranapp.viewmodel.QuranViewModelFactory
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.launch
import kotlin.math.abs
class QuranFragment : Fragment() {
    private var _binding: FragmentQuranBinding? = null
    private val binding get() = _binding!!
    private lateinit var surahAdapter: SurahAdapter
    private lateinit var juzAdapter: JuzAdapter
    private lateinit var viewModel: QuranViewModel
    private var selectedTabPosition = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        selectedTabPosition = savedInstanceState?.getInt("selectedTabPosition") ?: 0
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQuranBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViewModel()
        setupRecyclerView()
        setupTabLayout()
        setupSwipeGesture()
        observeData()
        viewModel.fetchSurahs()
    }
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("selectedTabPosition", selectedTabPosition)
        super.onSaveInstanceState(outState)
    }
    private fun setupViewModel() {
        val repository = QuranRepository()
        val factory = QuranViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[QuranViewModel::class.java]
    }
    private fun setupRecyclerView() {
        surahAdapter = SurahAdapter(emptyList())
        binding.recyclerViewSurahs.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = surahAdapter
            visibility = View.VISIBLE
        }
        juzAdapter = JuzAdapter(emptyList()) { selectedJuz ->
            val bundle = Bundle().apply {
                putInt("juzNumber", selectedJuz.number)
            }
            findNavController().navigate(R.id.action_quranFragment_to_juzAyahFragment, bundle)
        }
        binding.recyclerViewJuz.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = juzAdapter
            visibility = View.GONE
        }
    }
    private fun setupTabLayout() {
        binding.tabLayout.removeAllTabs()
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("By Surah"), false)
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("By Juzz"), false)
        binding.tabLayout.addOnTabSelectedListener(
            object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab?) {
                    selectedTabPosition = tab?.position ?: 0
                    when (selectedTabPosition) {
                        0 -> {
                            binding.recyclerViewSurahs.visibility = View.VISIBLE
                            binding.recyclerViewJuz.visibility = View.GONE
                        }
                        1 -> {
                            binding.recyclerViewSurahs.visibility = View.GONE
                            binding.recyclerViewJuz.visibility = View.VISIBLE
                            if (viewModel.juzList.value.isEmpty() && !viewModel.isJuzLoading.value) {
                                viewModel.getAllJuz()
                            }
                        }
                    }
                }
                override fun onTabUnselected(tab: TabLayout.Tab?) {}
                override fun onTabReselected(tab: TabLayout.Tab?) {}
            }
        )
        binding.tabLayout.getTabAt(selectedTabPosition)?.select()
    }
    private fun setupSwipeGesture() {
        val gestureDetector = GestureDetector(
            requireContext(),
            object : GestureDetector.SimpleOnGestureListener() {
                override fun onDown(e: MotionEvent): Boolean {
                    return true
                }
                override fun onFling(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    velocityX: Float,
                    velocityY: Float): Boolean {
                    if (e1 == null) return false
                    val diffX = e2.x - e1.x
                    val diffY = e2.y - e1.y
                    if (abs(diffX) > abs(diffY) && abs(diffX) > 100 && abs(velocityX) > 100) {
                        val currentTab =
                            binding.tabLayout.selectedTabPosition
                        if (diffX < 0 && currentTab == 0) {
                            binding.tabLayout.getTabAt(1)?.select()
                        } else if (diffX > 0 && currentTab == 1) {
                            binding.tabLayout.getTabAt(0)?.select()
                        }
                        return true
                    }
                    return false
                }
            }
        )
        val swipeListener = View.OnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            false
        }
        binding.recyclerViewSurahs.setOnTouchListener(swipeListener)
        binding.recyclerViewJuz.setOnTouchListener(swipeListener)
    }
    private fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.surahList.collect { surahList ->
                surahAdapter.updateList(surahList)
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.juzList.collect { juzList ->
                juzAdapter.updateList(juzList)
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isSurahLoading.collect { isLoading ->
                binding.loadingSurahs.visibility =
                    if (isLoading) View.VISIBLE else View.GONE
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isJuzLoading.collect { isLoading ->
                binding.loadingJuz.visibility =
                    if (isLoading) View.VISIBLE else View.GONE
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}