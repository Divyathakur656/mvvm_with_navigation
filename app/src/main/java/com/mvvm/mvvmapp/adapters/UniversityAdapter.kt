package com.mvvm.mvvmapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mvvm.mvvmapp.databinding.UniversitiesListBinding
import com.mvvm.mvvmapp.models.UniversityModel

class UniversityAdapter(private val onItemClick: (UniversityModel) -> Unit) : RecyclerView.Adapter<UniversityAdapter.ViewHolder>() {

    var items: List<UniversityModel> = emptyList()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = UniversitiesListBinding.inflate(inflater, parent, false)
        return ViewHolder(binding,onItemClick)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])


    }

    class ViewHolder(private val binding: UniversitiesListBinding, private val onItemClick: (UniversityModel) -> Unit) : RecyclerView.ViewHolder(binding.root) {
        fun bind(university: UniversityModel) {
            binding.data = university
            binding.executePendingBindings()

            binding.root.setOnClickListener {
                onItemClick(university)
            }
        }

    }

    fun clearItems(){
        items = emptyList()
        notifyDataSetChanged()
    }
}
