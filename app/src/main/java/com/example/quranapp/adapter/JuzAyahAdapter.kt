package com.example.quranapp.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quranapp.databinding.ItemAyahBinding
import com.example.quranapp.model.AyahX
class JuzAyahAdapter(private var ayahList: List<AyahX>) : RecyclerView.Adapter<JuzAyahAdapter.JuzAyahViewHolder>() {
    class JuzAyahViewHolder(val binding: ItemAyahBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuzAyahViewHolder {
        val binding = ItemAyahBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JuzAyahViewHolder(binding)
    }
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: JuzAyahViewHolder, position: Int) {
        val ayah = ayahList[position]
        holder.binding.ayahArabic.text = ayah.text
        holder.binding.ayahNumber.text = ayah.numberInSurah.toString()
    }
    override fun getItemCount(): Int = ayahList.size
    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<AyahX>) {
        ayahList = newList
        notifyDataSetChanged()
    }
}
