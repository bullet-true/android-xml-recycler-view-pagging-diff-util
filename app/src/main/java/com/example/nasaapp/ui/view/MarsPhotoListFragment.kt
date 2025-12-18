package com.example.nasaapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import com.example.nasaapp.R
import com.example.nasaapp.databinding.FragmentMarsPhotoListBinding
import com.example.nasaapp.model.Photo
import com.example.nasaapp.state.MyLoadStateAdapter
import com.example.nasaapp.ui.adapter.MarsPhotoListAdapter
import com.example.nasaapp.ui.viewmodel.MarsPhotoListViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach


class MarsPhotoListFragment : Fragment() {
    private var _binding: FragmentMarsPhotoListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MarsPhotoListViewModel by viewModels()
    private val marsPhotoListAdapter = MarsPhotoListAdapter { photo -> onItemClick(photo) }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMarsPhotoListBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recycler.adapter = marsPhotoListAdapter.withLoadStateFooter(MyLoadStateAdapter())

        binding.swipeRefresh.setOnRefreshListener {
            marsPhotoListAdapter.refresh()
        }

        marsPhotoListAdapter.loadStateFlow.onEach {
            binding.swipeRefresh.isRefreshing = it.refresh == LoadState.Loading
        }.launchIn(viewLifecycleOwner.lifecycleScope)

        viewModel.pagedPhotos.onEach {
            marsPhotoListAdapter.submitData(it)
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }

    private fun onItemClick(item: Photo) {
        val bundle = Bundle().apply {
            putParcelable("photo", item)
        }

        findNavController().navigate(
            R.id.action_marsPhotoListFragment_to_photoDetailFragment,
            bundle
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}