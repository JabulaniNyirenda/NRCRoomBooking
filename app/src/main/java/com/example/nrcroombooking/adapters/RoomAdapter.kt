package com.example.nrcroombooking.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nrcroombooking.R
import com.example.nrcroombooking.databinding.ItemRoomBinding
import com.example.nrcroombooking.models.Room
import com.example.nrcroombooking.models.RoomStatus

class RoomAdapter(
    private val onBookClick: (Room) -> Unit,
    private val onDetailsClick: (Room) -> Unit
) : ListAdapter<Room, RoomAdapter.RoomViewHolder>(RoomDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
    RoomViewHolder {
        val binding = ItemRoomBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RoomViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
        val room = getItem(position)
        holder.bind(room)
    }

    inner class RoomViewHolder(private val binding: ItemRoomBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(room: Room) {
            binding.tvRoomName.text = room.name
            binding.tvRoomCapacity.text = "Capacity: ${room.capacity}"
            binding.tvRoomStatus.text = room.status.name

            val statusColor = when (room.status) {
                RoomStatus.AVAILABLE -> R.color.available
                RoomStatus.BOOKED -> R.color.booked
            }
            binding.tvRoomStatus.setTextColor(ContextCompat.getColor(itemView.context, statusColor))

            Glide.with(itemView)
                .load(room.imageUrl)
                .placeholder(R.drawable.ic_room)
                .into(binding.ivRoomImage)

            binding.btnBook.isEnabled = room.status == RoomStatus.AVAILABLE
            binding.btnBook.setOnClickListener { onBookClick(room) }
            binding.btnDetails.setOnClickListener { onDetailsClick(room) }
        }
    }

    class RoomDiffCallback : DiffUtil.ItemCallback<Room>() {
        override fun areItemsTheSame(oldItem: Room, newItem: Room): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Room, newItem: Room): Boolean {
            return oldItem == newItem
        }
    }
}