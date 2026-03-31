package com.example.smartexpensetracker.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smartexpensetracker.data.database.AppDatabase
import com.example.smartexpensetracker.data.dao.ExpenseDao
import com.example.smartexpensetracker.databinding.FragmentHomeBinding
import com.example.smartexpensetracker.repository.ExpenseRepository
import com.example.smartexpensetracker.viewmodel.ExpenseViewModel
import com.example.smartexpensetracker.viewmodel.ExpenseViewModelFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ExpenseViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val repository = ExpenseRepository(AppDatabase.getDatabase(requireContext()).expenseDao())
        viewModel = ViewModelProvider(this, ExpenseViewModelFactory(repository)).get(ExpenseViewModel::class.java)

        // Observe total expenses
        viewModel.getTotalBetweenDates(0, System.currentTimeMillis()).observe(viewLifecycleOwner) { total ->
            binding.totalExpensesText.text = "Total: $${String.format("%.2f", total ?: 0.0)}"
        }

        // List expenses
        val adapter = ExpenseAdapter()
        binding.expenseRecyclerView.adapter = adapter
        binding.expenseRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.allExpenses.observe(viewLifecycleOwner) { expenses ->
            adapter.submitList(expenses)
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}