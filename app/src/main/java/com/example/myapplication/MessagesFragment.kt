package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.FragmentMessagesBinding

class MessagesFragment : Fragment(), ItemListMessageListener {
    private var _binding: FragmentMessagesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMessagesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listMessage = listOf(
            DataMessages(1, "Budi Santoso", "Hai! Saya baru saja posting nasi kotak 2 porsi..."),
            DataMessages(2, "Julian Ezra", "Saya barusan upload kursi gaming bekas..."),
            DataMessages(3, "Marcelino Ivan", "Hallo! Saya mau berbagi mouse gaming..."),
            DataMessages(4, "Evelyne Syahira", "Halo kak! Kami jual bodykit untuk Civic Turbo..."),
            DataMessages(5, "Rafael Dion", "Hallo! Saya mau menawarkan jam tangan Aquarcer 300M..."),
            DataMessages(6, "Vano Ilham Adityo", "Hallo! barang masih bagus ya untuk keyboardnya bisa di ambil langsung..."),
            DataMessages(7, "Calista", "Hallo! Headset masih bagus ya kak bisa diambil langsung..."),
            DataMessages(8, "Muhammad Fadli", "Hallo! Makanannya masih bagus ya kak bisa diambil dilokasi ya..."),
            DataMessages(9, "Leonardo Arya", "Hallo! ready ya kak untuk Monster Energynya..."),
        )

        val adapter = ItemMessagesAdapter(listMessage, this)
        binding.rvItemListMessages.layoutManager = LinearLayoutManager(requireContext())
        binding.rvItemListMessages.adapter = adapter
    }

    override fun onClick(item: DataMessages) {
        val intent = Intent(requireContext(), DetailMessagesActivity::class.java)
        intent.putExtra("message_data", item)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
