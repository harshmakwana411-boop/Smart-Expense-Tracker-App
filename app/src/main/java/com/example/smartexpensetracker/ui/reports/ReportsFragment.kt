package com.example.smartexpensetracker.ui.reports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.smartexpensetracker.data.database.AppDatabase
import com.example.smartexpensetracker.data.dao.CategoryTotal
import com.example.smartexpensetracker.databinding.FragmentReportsBinding
import com.example.smartexpensetracker.repository.ExpenseRepository
import com.example.smartexpensetracker.utils.ExportUtils
import com.example.smartexpensetracker.viewmodel.ExpenseViewModel
import com.example.smartexpensetracker.viewmodel.ExpenseViewModelFactory
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

class ReportsFragment : Fragment() {

    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ExpenseViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val repository = ExpenseRepository(AppDatabase.getDatabase(requireContext()).expenseDao())
        viewModel = ViewModelProvider(this, ExpenseViewModelFactory(repository)).get(ExpenseViewModel::class.java)

        viewModel.getCategoryTotals().observe(viewLifecycleOwner) { totals ->
            setupPieChart(totals)
        }

        viewModel.allExpenses.observe(viewLifecycleOwner) { expenses ->
            binding.exportPdfButton.setOnClickListener {
                ExportUtils.exportToPdf(requireContext(), expenses)
                Toast.makeText(requireContext(), "PDF exported", Toast.LENGTH_SHORT).show()
            }
            binding.exportCsvButton.setOnClickListener {
                ExportUtils.exportToCsv(requireContext(), expenses)
                Toast.makeText(requireContext(), "CSV exported", Toast.LENGTH_SHORT).show()
            }
        }

        return root
    }

    private fun setupPieChart(totals: List<CategoryTotal>) {
        val entries = totals.map { PieEntry(it.total.toFloat(), it.category) }
        val dataSet = PieDataSet(entries, "Categories")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        val data = PieData(dataSet)
        binding.pieChart.data = data
        binding.pieChart.invalidate()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}