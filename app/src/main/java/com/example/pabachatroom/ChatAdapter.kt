package com.example.pabachatroom

import androidx.recyclerview.widget.RecyclerView
import com.example.pabachatroom.databinding.BubbleLeftBinding
import com.example.pabachatroom.databinding.BubbleRightBinding

class ChatAdapter(
    private var messages: List<ChatMessage>,
    private var currentUser: String
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_RIGHT = 1
        private const val VIEW_TYPE_LEFT = 2
    }
    class RightViewHolder(val binding: BubbleRightBinding) :
        RecyclerView.ViewHolder(binding.root)

    class LeftViewHolder(val binding: BubbleLeftBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun getItemViewType(position: Int): Int {
        val item = messages[position]

        return if (item.sender.equals(currentUser, ignoreCase = true) &&
            currentUser.isNotEmpty()
        ) {
            VIEW_TYPE_RIGHT
        } else {
            VIEW_TYPE_LEFT
        }
    }
}


