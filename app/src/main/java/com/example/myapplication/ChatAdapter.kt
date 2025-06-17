package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val chatList: List<ChatMessage>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_LEFT = 0
        private const val TYPE_RIGHT = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (chatList[position].isFromUser) TYPE_RIGHT else TYPE_LEFT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_LEFT) {
            LeftViewHolder(inflater.inflate(R.layout.item_chat_left, parent, false))
        } else {
            RightViewHolder(inflater.inflate(R.layout.item_chat_right, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val chat = chatList[position]
        if (holder is LeftViewHolder) holder.bind(chat)
        else if (holder is RightViewHolder) holder.bind(chat)
    }

    override fun getItemCount() = chatList.size

    class LeftViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tv: TextView = view.findViewById(R.id.tvChatLeft)
        fun bind(chat: ChatMessage) {
            if (chat.isLocation) {
                tv.text = "📍 Shared Location"
                tv.setTextColor(0xFF3366CC.toInt())
                tv.setOnClickListener {
                    val uri = Uri.parse(chat.message)
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    it.context.startActivity(intent)
                }
            } else {
                tv.text = chat.message
            }
        }
    }

    class RightViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tv: TextView = view.findViewById(R.id.tvChatRight)
        fun bind(chat: ChatMessage) {
            if (chat.isLocation) {
                tv.text = "📍 Shared Location"
                tv.setTextColor(0xFF3366CC.toInt())
                tv.setOnClickListener {
                    val uri = Uri.parse(chat.message)
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    it.context.startActivity(intent)
                }
            } else {
                tv.text = chat.message
            }
        }
    }
}
