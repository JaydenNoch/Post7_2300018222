package com.zaidan222.post7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.zaidan222.post7.databinding.ItemBookBinding

class BookAdapter(private val list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.titleText.text = item.title
        holder.binding.dateText.text = item.releaseDate

        Glide.with(holder.itemView.context)
            .load(item.cover)
            .into(holder.binding.coverImage)

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("title", item.title)
            intent.putExtra("date", item.releaseDate)
            intent.putExtra("desc", item.description)
            intent.putExtra("cover", item.cover)
            intent.putExtra("secondTitle", item.title) // kalau API ada subtitle beda bisa ganti
            intent.putExtra("pages", item.pages ?: 0)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
