package com.example.quranapp.adapter

import android.annotation.SuppressLint
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.quranapp.R
import com.example.quranapp.databinding.ItemHadithBinding
import com.example.quranapp.model.Book

class HadithAdapter(private var list: List<Book>): RecyclerView.Adapter<HadithAdapter.HadithViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HadithViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hadith, parent, false)
        return HadithViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: HadithViewHolder,
        position: Int
    ) {
        holder.bookName.text = list[position].bookName
        holder.writerName.text = list[position].writerName
        holder.chapterCount.text = list[position].chapters_count.toString()

        holder.binding.favoriteButton.setImageResource(R.drawable.favorite_border)
        holder.binding.favoriteButton.setColorFilter(Color.RED)
        holder.binding.favoriteButton.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Added to favorites", Toast.LENGTH_SHORT).show()
        }

    }
    override fun getItemCount(): Int {
        return list.size
    }
    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<Book>) {
        list = newList
        notifyDataSetChanged()
    }
    class HadithViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val bookName: TextView = itemView.findViewById(R.id.BookName)
        val writerName: TextView = itemView.findViewById(R.id.WriterName)
        val chapterCount: TextView = itemView.findViewById(R.id.chapterCount)

        val binding = ItemHadithBinding.bind(itemView)
    }
}
