package com.hellotractor.notes.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.hellotractor.notes.presentation.databinding.FragmentNotesBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class NotesFragment: Fragment() {

    private lateinit var binding: FragmentNotesBinding
    private lateinit var adapter: NotesAdapter
    private val viewModel: NotesViewModel by viewModels()


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = NotesAdapter()
        binding.notesRecyclerviewId.adapter = adapter

        val options = listOf("Order by Date", "Order by Category")
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, options)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerOrder.adapter = spinnerAdapter

        binding.spinnerOrder.setSelection(0)
        binding.spinnerOrder.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                p0: AdapterView<*>?,
                p1: View?,
                p2: Int,
                p3: Long
            ) {
                val orderType = when (p2) {
                    0 -> OrderType.DATE
                    1 -> OrderType.CATEGORY
                    else -> OrderType.DATE
                }
                viewModel.handleEvent(Event.ChangeSpinnerOrder(orderType))
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
            }

        }

        observeViewModel()
    }

    private fun observeViewModel(){
        observeState()
        observeSideEffect()
    }

    private fun observeState(){
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->

                    binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                    binding.notesRecyclerviewId.visibility = if (!state.isLoading && !(state.notes.isEmpty()))
                        View.VISIBLE else View.GONE

                    binding.errorText.visibility = if (!state.isLoading && state.errorMessage != null)
                        View.VISIBLE else View.GONE

                    binding.emptyText.visibility = if (!state.isLoading && state.notes.isEmpty() &&
                        state.errorMessage == null) View.VISIBLE else View.GONE

                    adapter.submitList(state.notes)
                }
            }
        }
    }

    private fun observeSideEffect(){
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is SideEffect.ShowToastError -> {
                            Toast.makeText(requireContext(), effect.errorMessage, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }



}