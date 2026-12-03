package com.example.quranapp.adapter

import android.annotation.SuppressLint
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.quranapp.R
import com.example.quranapp.databinding.ItemJuzBinding
import com.example.quranapp.model.DataXX

class JuzAdapter(private var juzList: List<DataXX>, private val onJuzClick: (DataXX) -> Unit) : RecyclerView.Adapter<JuzAdapter.JuzViewHolder>() {
    class JuzViewHolder(val binding: ItemJuzBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuzViewHolder {
        val binding = ItemJuzBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JuzViewHolder(binding)
    }
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: JuzViewHolder, position: Int) {
        val juz = juzList[position]
        holder.binding.JuzNumber.text = juz.number.toString()
        holder.binding.JuzName.text = "Juz ${juz.number}"
        holder.binding.EnglishName.text = "Para ${juz.number}"
        holder.binding.EnglishTranslation.text = "Quran Juz ${juz.number}"
        holder.binding.JuzDetails.text = "${juz.ayahs.size} Ayahs"
        holder.binding.revelationType.text = "Juz ${juz.number}"
        holder.binding.favoriteButtonJuz.setOnClickListener {
            holder.binding.favoriteButtonJuz.setImageResource(R.drawable.favorite_border)
            holder.binding.favoriteButtonJuz.setColorFilter(Color.RED)
            Toast.makeText(holder.itemView.context, "Added to favorites", Toast.LENGTH_SHORT).show()
        }
        holder.itemView.setOnClickListener {
            onJuzClick(juz)
        }
    }
    override fun getItemCount(): Int {
        return juzList.size
    }
    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<DataXX>) {
        juzList = newList
        notifyDataSetChanged()
    }
}
