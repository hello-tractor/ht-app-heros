package com.hellotractor.notes.presentation.farms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hellotractor.notes.domain.model.Note
import com.hellotractor.notes.presentation.R
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import android.widget.Toast

class FarmsFragment : Fragment() {

    private val viewModel: FarmsViewModel by viewModels()
    private lateinit var adapter: FarmsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_farms_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner = view.findViewById<Spinner>(R.id.sortSpinner)
        val progress = view.findViewById<ProgressBar>(R.id.progress)
        val message = view.findViewById<TextView>(R.id.message)
    val recycler = view.findViewById<RecyclerView>(R.id.recyclerView)
    val swipe = view.findViewById<androidx.swiperefreshlayout.widget.SwipeRefreshLayout>(R.id.swipeRefresh)

        adapter = FarmsAdapter { note -> onNoteClicked(note) }
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        spinner.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, listOf("Date", "Category")).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        lifecycleScope.launch {
            viewModel.state.collectLatest { state ->

                progress.visibility = if (state.isLoading && state.notes.isEmpty()) View.VISIBLE else View.GONE

                swipe.isRefreshing = state.isLoading && state.notes.isNotEmpty()
                message.visibility = if (state.notes.isEmpty() && !state.isLoading) View.VISIBLE else View.GONE
                message.text = state.errorMessage ?: if (state.notes.isEmpty()) "No farms found" else ""
                adapter.submitList(state.notes)
                spinner.setSelection(if (state.selectedOrder == Order.DATE) 0 else 1)
            }
        }

        spinner.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: View?, position: Int, id: Long) {
                val order = if (position == 0) Order.DATE else Order.CATEGORY
                viewModel.onEvent(FarmsEvent.ChangeOrder(order))
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        })

        swipe.setOnRefreshListener {
            viewModel.onEvent(FarmsEvent.Refresh)
        }
    }

    private fun onNoteClicked(note: Note) {
      
        Toast.makeText(requireContext(), note.title, Toast.LENGTH_SHORT).show()
    }
}
