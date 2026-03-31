package com.example.smartexpensetracker.ui.addexpense

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.smartexpensetracker.R
import com.example.smartexpensetracker.data.database.AppDatabase
import com.example.smartexpensetracker.data.entity.Expense
import com.example.smartexpensetracker.databinding.FragmentAddExpenseBinding
import com.example.smartexpensetracker.repository.ExpenseRepository
import com.example.smartexpensetracker.viewmodel.ExpenseViewModel
import com.example.smartexpensetracker.viewmodel.ExpenseViewModelFactory

class AddExpenseFragment : Fragment() {

    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ExpenseViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val repository = ExpenseRepository(AppDatabase.getDatabase(requireContext()).expenseDao())
        viewModel = ViewModelProvider(this, ExpenseViewModelFactory(repository)).get(ExpenseViewModel::class.java)

        findNavController().currentBackStackEntry?.savedStateHandle?.getLiveData<Bundle>("ocr_result")?.observe(viewLifecycleOwner) { bundle ->
            val amount = bundle.getDouble("amount")
            val date = bundle.getLong("date")
            binding.amountEdit.setText(amount.toString())
            binding.datePicker.date = date
        }

        binding.saveButton.setOnClickListener {
            val amount = binding.amountEdit.text.toString().toDoubleOrNull() ?: 0.0
            val category = binding.categorySpinner.selectedItem.toString()
            val date = binding.datePicker.date
            val notes = binding.notesEdit.text.toString()
            val expense = Expense(amount = amount, category = category, date = date, notes = notes)
            viewModel.insert(expense)
            findNavController().navigateUp()
        }

        binding.scanButton.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_add_expense_to_navigation_ocr)
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}