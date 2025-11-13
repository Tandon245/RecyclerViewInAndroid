package com.tandon.myapplication.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tandon.myapplication.RvDataClass
import com.tandon.myapplication.databinding.RcItemBinding

class RcAdapter(
    val context: Context,
    private val foodList: List<RvDataClass>,
    private val onItemClick: (item: String) -> Unit
) :


    RecyclerView.Adapter<RcAdapter.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val binding = RcItemBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val currentPosition = position
        val currentItem = foodList[currentPosition]
        holder.binding.foodImg.setImageResource(currentItem.imgId)
        holder.binding.foodName.text = currentItem.foodName
        holder.binding.root.setOnClickListener {
            onItemClick(currentItem.foodName)
        }
    }

    override fun getItemCount(): Int {
        return foodList.size
    }

    class MyViewHolder(val binding: RcItemBinding) : RecyclerView.ViewHolder(binding.root)


}