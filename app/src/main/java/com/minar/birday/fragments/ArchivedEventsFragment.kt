package com.minar.birday.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.minar.birday.activities.MainActivity
import com.minar.birday.adapters.FavoritesAdapter
import com.minar.birday.databinding.FragmentArchivedEventsBinding
import com.minar.birday.utilities.addNavbarClearance
import com.minar.birday.viewmodels.MainViewModel


// The only place where the archived events are listed. Their details are the usual ones
class ArchivedEventsFragment : Fragment() {
    private val mainViewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: FavoritesAdapter
    private lateinit var act: MainActivity
    private var _binding: FragmentArchivedEventsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        adapter = FavoritesAdapter(
            onItemClick = { position -> showDetails(position) },
            onItemLongClick = { position -> showDetails(position) }
        )
        act = activity as MainActivity
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArchivedEventsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recycler = binding.archivedRecycler
        recycler.adapter = adapter
        // Add insets
        recycler.addNavbarClearance()

        mainViewModel.getArchivedEvents().observe(viewLifecycleOwner) { events ->
            adapter.submitList(events)
            binding.noArchived.isVisible = events.isEmpty()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Reset the binding to null to follow the best practice
        _binding = null
    }

    private fun showDetails(position: Int) {
        // Return if there was a navigation, useful to avoid double tap on two events
        if (findNavController().currentDestination?.label != "fragment_archived_events")
            return
        act.vibrate()
        val action = ArchivedEventsFragmentDirections
            .actionArchivedEventsFragmentToDetailsFragment(adapter.getItem(position), position)
        findNavController().navigate(action)
    }
}
