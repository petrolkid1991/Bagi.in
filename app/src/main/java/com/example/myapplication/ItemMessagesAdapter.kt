package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemMessagesRowBinding

class ItemMessagesAdapter(
    private val data: List<DataMessages>,
    private val listener: ItemListMessageListener
) : RecyclerView.Adapter<ItemMessagesAdapter.MyViewHolder>() {

    class MyViewHolder(val binding: ItemMessagesRowBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemMessagesRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount() = data.size

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = data[position]
        holder.binding.tvSeller.text = item.nameSeller
        holder.binding.tvMessage.text = item.message
        holder.binding.root.setOnClickListener {
            listener.onClick(item)
        }
    }
}
