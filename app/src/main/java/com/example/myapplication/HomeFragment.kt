package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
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

        binding.add.setOnClickListener{
            val intent = Intent(requireContext(), AddActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}





