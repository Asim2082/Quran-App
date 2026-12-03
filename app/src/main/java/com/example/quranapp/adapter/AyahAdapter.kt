package com.example.quranapp.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quranapp.databinding.ItemAyahBinding
import com.example.quranapp.model.Ayah

class AyahAdapter(private var ayahList: List<Ayah>) : RecyclerView.Adapter<AyahAdapter.AyahViewHolder>() {

    class AyahViewHolder(val binding: ItemAyahBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): AyahViewHolder {
        val binding = ItemAyahBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AyahViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(
        holder: AyahViewHolder,
        position: Int,
    ) {
        val ayah = ayahList[position]
        holder.binding.ayahArabic.text = ayah.text
        holder.binding.ayahNumber.text = ayah.numberInSurah.toString()
    }

    override fun getItemCount(): Int {
        return ayahList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<Ayah>) {
        ayahList = newList
        notifyDataSetChanged()
    }
}
