package com.example.quranapp.adapter

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.quranapp.R
import com.example.quranapp.databinding.ItemSurahBinding
import com.example.quranapp.model.Data

class SurahAdapter(
    private var surahList: List<Data>,
    private val onRemoveClick: (Data) -> Unit = {},
) : RecyclerView.Adapter<SurahAdapter.SurahViewHolder>() {

    class SurahViewHolder(val binding: ItemSurahBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SurahViewHolder {
        val binding = ItemSurahBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SurahViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: SurahViewHolder, position: Int) {
        val surah = surahList[position]

        holder.binding.apply {
            SurahNumber.text = surah.number.toString()
            SurahName.text = surah.name
            EnglishName.text = surah.englishName
            EnglishTranslation.text = surah.englishNameTranslation
            SurahDetails.text = "${surah.numberOfAyahs} Ayahs"
            revelationType.text = surah.revelationType

            favoriteButton.setImageResource(R.drawable.favorite_border)
            favoriteButton.setColorFilter(Color.RED)
            favoriteButton.setOnClickListener {
                Toast.makeText(holder.itemView.context, "Added to favorites", Toast.LENGTH_SHORT).show()
                onRemoveClick(surah)
            }
            root.setOnClickListener {
                val context = holder.itemView.context
                val dialog = AlertDialog.Builder(context)
                dialog.setTitle("Ayah Activity")
                dialog.setMessage("Choose an option:")
                dialog.setPositiveButton("Read Text") { _, _ ->
                    val bundle = Bundle().apply { putInt("surahNumber", surah.number) }
                    holder.itemView.findNavController()
                        .navigate(R.id.action_quranFragment_to_ayahFragment, bundle)
                }
                dialog.setNegativeButton("Read PDF") { _, _ ->
                    val bundle = Bundle().apply { putInt("surahPdf", surah.number) }
                    holder.itemView.findNavController()
                        .navigate(R.id.action_quranFragment_to_pdfFragment, bundle)
                }
                dialog.show()
            }
        }
    }
    override fun getItemCount(): Int {
        return surahList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<Data>) {
        surahList = newList
        notifyDataSetChanged()
    }
}
