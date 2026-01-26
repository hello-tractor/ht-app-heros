package com.hellotractor.android.notes.ui.farms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.hellotractor.android.notes.R
import com.hellotractor.android.notes.databinding.FragmentFarmsBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import com.hellotractor.notes.domain.models.Note


@AndroidEntryPoint
class FarmsFragment : Fragment(), FarmListListener {

    private var _binding: FragmentFarmsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FarmsViewModel by viewModels()
    private lateinit var farmsAdapter: FarmsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFarmsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSpinner()
        setupSwipeRefresh()
        observeState()
        observeSideEffects()
    }

    private fun setupRecyclerView() {
        farmsAdapter = FarmsAdapter(this)
        binding.recyclerViewFarms.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = farmsAdapter
        }
    }

    private fun setupSpinner() {
        val orderOptions = listOf(
            getString(R.string.order_by_date),
            getString(R.string.order_by_type)
        )

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            orderOptions
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        binding.spinnerSortOrder.adapter = spinnerAdapter
        binding.spinnerSortOrder.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val orderType = when (position) {
                        0 -> OrderType.DATE
                        1 -> OrderType.TYPE
                        else -> OrderType.DATE
                    }
                    viewModel.handleEvent(FarmsEvent.ChangeSortOrder(orderType))
                }

                override fun onNothingSelected(parent: AdapterView<*>?) = Unit
            }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.handleEvent(FarmsEvent.Refresh)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { renderState(it) }
            }
        }
    }

    private fun observeSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { handleSideEffect(it) }
            }
        }
    }

    private fun renderState(state: FarmsState) {
        binding.swipeRefreshLayout.isRefreshing = state.isLoading

        when {
            state.isLoading && state.notes.isEmpty() -> showLoading()
            state.errorMessage != null && state.notes.isEmpty() -> showError(state.errorMessage)
            state.notes.isEmpty() -> showEmptyState()
            else -> showContent(state.notes)
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerViewFarms.visibility = View.GONE
        binding.textViewEmptyState.visibility = View.GONE
        binding.textViewError.visibility = View.GONE
    }

    private fun showContent(notes: List<Note>) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerViewFarms.visibility = View.VISIBLE
        binding.textViewEmptyState.visibility = View.GONE
        binding.textViewError.visibility = View.GONE
        farmsAdapter.submitList(notes)
    }

    private fun showEmptyState() {
        binding.progressBar.visibility = View.GONE
        binding.recyclerViewFarms.visibility = View.GONE
        binding.textViewEmptyState.visibility = View.VISIBLE
        binding.textViewError.visibility = View.GONE
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerViewFarms.visibility = View.GONE
        binding.textViewEmptyState.visibility = View.GONE
        binding.textViewError.visibility = View.VISIBLE
        binding.textViewError.text = message
    }

    private fun handleSideEffect(sideEffect: FarmsSideEffect) {
        when (sideEffect) {
            is FarmsSideEffect.ShowError ->
                Snackbar.make(binding.root, sideEffect.message, Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onFarmSelected(farmid: Long) {
        val farmDetailFragment = FarmDetailFragment.newInstance(farmid)
        val containerId = (view?.parent as? ViewGroup)?.id ?: android.R.id.content
        // Navigate to FarmDetailFragment
        parentFragmentManager.beginTransaction()
            .replace(containerId, farmDetailFragment)
            .addToBackStack("farm_detail")
            .commit()

    }
}
