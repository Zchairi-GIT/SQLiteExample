package com.example.sqliteexample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sqliteexample.databinding.ItemListStudentBinding

class StudentAdapter(private val studentList: ArrayList<StudentModel>) :
    RecyclerView.Adapter<StudentAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: StudentModel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemListStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (nim, name, age) = studentList[position]
        holder.binding.tvStudent.text = "$nim - $name($age Tahun)"
        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(studentList[holder.bindingAdapterPosition])
        }
    }

    override fun getItemCount(): Int = studentList.size

    inner class ListViewHolder(val binding: ItemListStudentBinding) :
        RecyclerView.ViewHolder(binding.root)
}
