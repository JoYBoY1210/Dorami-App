package com.example.appdorami

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class WeekDayAdapter (private val weekDays:List<WeekDay>,private val onDateSelected:(WeekDay)->Unit):RecyclerView.Adapter<WeekDayAdapter.WeekDayViewHolder>(){
    private var selectedPosition = 0

    inner class WeekDayViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){
        val dayName: TextView = itemView.findViewById(R.id.dayName)
        val dateNumber: TextView = itemView.findViewById(R.id.dateNumber)
        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    selectedPosition = position
                    notifyDataSetChanged()
                    onDateSelected(weekDays[position])
                }
            }
        }
        fun bind(weekDay: WeekDay ,isSelected:Boolean){
            dayName.text=weekDay.day
            dateNumber.text=weekDay.date.toString()
            itemView.setBackgroundResource(
                if(isSelected) R.drawable.bg_selected_date else android.R.color.transparent
            )
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeekDayViewHolder {
        val view=LayoutInflater.from(parent.context).inflate(R.layout.item_week_day, parent, false)
        return WeekDayViewHolder(view)
    }

    override fun getItemCount(): Int {
            return weekDays.size
    }

    override fun onBindViewHolder(holder: WeekDayViewHolder, position: Int) {
        holder.bind(weekDays[position], position == selectedPosition)


    }
}
