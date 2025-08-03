package com.example.appdorami

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment() {

    private lateinit var calendarRecyclerView: RecyclerView
    private lateinit var weekDayAdapter: WeekDayAdapter
    private lateinit var tvMonthYear: TextView
    private lateinit var layoutManager: LinearLayoutManager
    private var allDays = mutableListOf<WeekDay>()
    private val dateFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        calendarRecyclerView = view.findViewById(R.id.weekCalendarRecyclerView)
        tvMonthYear = view.findViewById(R.id.tvMonthYear)

        layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        calendarRecyclerView.layoutManager = layoutManager

        allDays.addAll(generateYearDays())

        weekDayAdapter = WeekDayAdapter(allDays) { selectedDate ->
        }


        calendarRecyclerView.adapter = weekDayAdapter


        calendarRecyclerView.post {
            calendarRecyclerView.scrollToPosition(180)
            updateMonthYear(180)
        }

        calendarRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(rv: RecyclerView, newState: Int) {
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    val center = layoutManager.findFirstVisibleItemPosition()
                    updateMonthYear(center)
                }
            }
        })
    }

    private fun generateYearDays(): List<WeekDay> {
        val list = mutableListOf<WeekDay>()
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -180)

        for (i in 0 until 365) {
            val day = SimpleDateFormat("EEE", Locale.getDefault()).format(calendar.time)
            val date = calendar.get(Calendar.DAY_OF_MONTH)
            val monthYear = dateFormat.format(calendar.time)
            if(i==179){
                list.add(WeekDay(day, date, monthYear, true))
            } else {
                list.add(WeekDay(day, date, monthYear, false))
            }

            calendar.add(Calendar.DAY_OF_YEAR, 1)
        }
        return list
    }

    private fun updateMonthYear(position: Int) {
        if (position in allDays.indices) {
            tvMonthYear.text = allDays[position].monthYear
        }
    }
}
