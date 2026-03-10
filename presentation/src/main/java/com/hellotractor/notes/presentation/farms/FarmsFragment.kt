package com.hellotractor.notes.presentation.farms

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
import androidx.recyclerview.widget.DividerItemDecoration
import com.hellotractor.notes.presentation.databinding.FragmentFarmsListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FarmsFragment : Fragment() {

    private var _binding: FragmentFarmsListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FarmsViewModel by viewModels()
    private lateinit var adapter: FarmsAdapter
    
    // Flag to prevent the initial spinner selection from triggering a duplicate event
    private var isSpinnerInitialized = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFarmsListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSpinner()
        observeViewModel()

        // Trigger the initial load
        if (savedInstanceState == null) {
            viewModel.setEvent(Event.LoadFarms)
        }
    }

    private fun setupRecyclerView() {
        adapter = FarmsAdapter()
        binding.rvFarms.adapter = adapter
        
        // Add divider
        val dividerItemDecoration = DividerItemDecoration(
            requireContext(),
            DividerItemDecoration.VERTICAL
        )
        binding.rvFarms.addItemDecoration(dividerItemDecoration)
    }

    private fun setupSpinner() {
        val sortOptions = listOf("Date", "Category")
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            sortOptions
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerSort.adapter = spinnerAdapter

        binding.spinnerSort.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (!isSpinnerInitialized) {
                    isSpinnerInitialized = true
                    return
                }

                val orderType = when (position) {
                    0 -> OrderType.DATE
                    1 -> OrderType.CATEGORY
                    else -> OrderType.DATE
                }
                viewModel.setEvent(Event.OnOrderSelected(orderType))
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collectLatest { state ->
                        handleState(state)
                    }
                }
                
                launch {
                    viewModel.effect.collectLatest { effect ->
                        handleEffect(effect)
                    }
                }
            }
        }
    }

    private fun handleState(state: State) {
        // Handle Loading Indicator
        binding.pbLoading.visibility = if (state.isLoading) View.VISIBLE else View.GONE

        // Submit list to adapter
        adapter.submitList(state.notes)

        // Handle Empty / Error State visibility
        when {
            state.errorMessage != null && state.notes.isEmpty() -> {
                binding.tvEmptyErrorState.visibility = View.VISIBLE
                binding.tvEmptyErrorState.text = state.errorMessage
            }
            state.notes.isEmpty() && !state.isLoading -> {
                binding.tvEmptyErrorState.visibility = View.VISIBLE
                binding.tvEmptyErrorState.text = "No farms available."
            }
            else -> {
                binding.tvEmptyErrorState.visibility = View.GONE
            }
        }
        
        // Ensure Spinner aligns with state
        val spinnerPosition = if (state.selectedOrder == OrderType.DATE) 0 else 1
        if (binding.spinnerSort.selectedItemPosition != spinnerPosition) {
            binding.spinnerSort.setSelection(spinnerPosition)
        }
    }

    private fun handleEffect(effect: Effect) {
        when (effect) {
            is Effect.ShowError -> {
                Toast.makeText(requireContext(), effect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
