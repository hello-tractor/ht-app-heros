package com.hellotractor.android.notes.ui.farms

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.hellotractor.android.notes.R

private const val ARG_FARM_ID = "farm_id"

class FarmDetailFragment : Fragment() {

    private var farmId: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            farmId = it.getLong(ARG_FARM_ID, 0L)
        }

        // TODO: Use farmId to load farm details
        // For now, you can log it to verify it works
        android.util.Log.d("FarmDetailFragment", "Farm ID: $farmId")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_farm_detail, container, false)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment with the provided farm ID.
         *
         * @param farmId The ID of the farm to display details for.
         * @return A new instance of fragment FarmDetailFragment.
         */
        @JvmStatic
        fun newInstance(farmId: Long) =
            FarmDetailFragment().apply {
                arguments = Bundle().apply {
                    putLong(ARG_FARM_ID, farmId)
                }
            }
    }
}