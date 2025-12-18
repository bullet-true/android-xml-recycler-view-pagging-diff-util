package com.example.nasaapp.ui.view

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.nasaapp.databinding.FragmentPhotoDetailBinding
import com.example.nasaapp.model.Photo


class PhotoDetailFragment : Fragment() {
    private var _binding: FragmentPhotoDetailBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPhotoDetailBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val photo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable("photo", Photo::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getParcelable("photo")
        }

        photo?.let { setupImage(it) }
    }


    private fun setupImage(photo: Photo) {
        Glide.with(requireContext())
            .load(photo.imgSrc)
            .fitCenter()
            .into(binding.detailImage)

        with(binding) {
            roverName.text = "Rover: ${photo.rover.name}"
            cameraName.text = "Camera: ${photo.camera.fullName}"
            date.text = "Date: ${photo.earthDate}"
            sol.text = "Sol: ${photo.sol}"
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}