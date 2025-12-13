package com.hellotractor.notes.presentation.farms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FarmsListFragment : Fragment() {

    private val viewModel: FarmsViewModel by viewModels()

    private lateinit var spinner: Spinner
    private lateinit var progress: ProgressBar
    private lateinit var emptyText: TextView
    private lateinit var errorText: TextView
    private lateinit var recycler: RecyclerView
    private val adapter = FarmsAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_farms_list, container, false)
        spinner = view.findViewById(R.id.sort_spinner)
        progress = view.findViewById(R.id.progress)
        emptyText = view.findViewById(R.id.empty_text)
        errorText = view.findViewById(R.id.error_text)
        recycler = view.findViewById(R.id.recycler)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        val items = listOf(getString(R.string.order_by_date), getString(R.string.order_by_category))
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, items)
        spinner.adapter = spinnerAdapter
        spinner.setSelection(0)

        spinner.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val order = when (position) {
                    0 -> OrderType.DATE
                    else -> OrderType.CATEGORY
                }
                viewModel.onEvent(FarmsEvent.ChangeOrder(order))
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        })

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                progress.isVisible = state.isLoading
                adapter.submitList(state.notes)
                emptyText.isVisible = !state.isLoading && state.notes.isEmpty() && state.errorMessage == null
                errorText.isVisible = state.errorMessage != null
                errorText.text = state.errorMessage ?: ""

                // keep spinner selection in sync
                val pos = when (state.selectedOrder) {
                    OrderType.DATE -> 0
                    OrderType.CATEGORY -> 1
                }
                if (spinner.selectedItemPosition != pos) {
                    spinner.setSelection(pos)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.actions.collectLatest { action ->
                when (action) {
                    is FarmsAction.ShowError -> {
                        Snackbar.make(requireView(), action.message, Snackbar.LENGTH_LONG).show()
                    }
                }
            }
        }

        // initial load event (ViewModel already triggers Load in init, but safe to request)
        viewModel.onEvent(FarmsEvent.Load)
    }
}

