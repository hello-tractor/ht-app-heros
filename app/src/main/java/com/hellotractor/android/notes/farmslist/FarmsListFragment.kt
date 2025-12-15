package com.hellotractor.android.notes.farmslist

import android.os.Bundle
import android.widget.AdapterView
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.hellotractor.android.notes.R
import com.hellotractor.android.notes.databinding.FragmentFarmsListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FarmsListFragment : Fragment(R.layout.fragment_farms_list) {

    private val viewModel: FarmsListViewModel by viewModels()
    private lateinit var binding: FragmentFarmsListBinding
    private val adapter = FarmsAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentFarmsListBinding.bind(view)

        setupRecyclerView()
        setupSpinner()
        observeState()
        observeEffects()

        viewModel.onEvent(FarmsListContract.Event.ScreenLoaded)
    }

    private fun setupRecyclerView() {
        binding.recyclerView.adapter = adapter
    }

    private fun setupSpinner() {
        val options = listOf("Order by Date", "Order by Category")
        binding.spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            options
        )

        binding.spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val order = if (position == 0) {
                        FarmsListContract.OrderType.DATE
                    } else {
                        FarmsListContract.OrderType.CATEGORY
                    }

                    viewModel.onEvent(
                        FarmsListContract.Event.OrderChanged(order)
                    )
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    // no-op
                }
            }

    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                binding.emptyView.visibility = if (!state.isLoading && state.farms.isEmpty() && state.errorMessage == null) View.VISIBLE else View.GONE
                binding.errorView.visibility = if (state.errorMessage != null) View.VISIBLE else View.GONE
                binding.errorView.text = state.errorMessage ?: "Error loading farms"
                binding.recyclerView.visibility = if (state.isLoading || state.errorMessage != null) View.GONE else View.VISIBLE
                adapter.submitList(state.farms)
            }
        }
    }

    private fun observeEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collect { effect ->
                when (effect) {
                    is FarmsListContract.Effect.ShowError ->
                        Toast.makeText(requireContext(), effect.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
