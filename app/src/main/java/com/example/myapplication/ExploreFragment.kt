package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentExploreBinding
import com.example.myapplication.databinding.FragmentHomeBinding


class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.cardFreeFood.setOnClickListener {
            val intent = Intent(requireContext(), FreeFoodActivity::class.java)
            startActivity(intent)
        }

        binding.cardFreeNonFood.setOnClickListener{
            val intent = Intent(requireContext(), NonFreeFoodActivity::class.java)
            startActivity(intent)
        }

        binding.cardWanted.setOnClickListener{
            val intent = Intent(requireContext(), WantedActivity::class.java)
            startActivity(intent)
        }
    }


}