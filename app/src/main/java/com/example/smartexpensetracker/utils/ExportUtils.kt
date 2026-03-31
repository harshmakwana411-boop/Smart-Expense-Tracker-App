package com.example.smartexpensetracker.utils

import android.content.Context
import com.example.smartexpensetracker.data.entity.Expense
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.opencsv.CSVWriter
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.*

object ExportUtils {
    fun exportToCsv(context: Context, expenses: List<Expense>) {
        val csvWriter = CSVWriter(FileWriter(File(context.getExternalFilesDir(null), "expenses.csv")))
        csvWriter.writeNext(arrayOf("ID", "Amount", "Category", "Date", "Notes"))
        expenses.forEach { expense ->
            csvWriter.writeNext(arrayOf(
                expense.id.toString(),
                expense.amount.toString(),
                expense.category,
                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(expense.date)),
                expense.notes ?: ""
            ))
        }
        csvWriter.close()
    }

    fun exportToPdf(context: Context, expenses: List<Expense>) {
        val pdfWriter = PdfWriter(File(context.getExternalFilesDir(null), "expenses.pdf"))
        val pdfDocument = PdfDocument(pdfWriter)
        val document = Document(pdfDocument)
        document.add(Paragraph("Expense Report"))
        val table = Table(5)
        table.addHeaderCell("ID")
        table.addHeaderCell("Amount")
        table.addHeaderCell("Category")
        table.addHeaderCell("Date")
        table.addHeaderCell("Notes")
        expenses.forEach { expense ->
            table.addCell(expense.id.toString())
            table.addCell(expense.amount.toString())
            table.addCell(expense.category)
            table.addCell(SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(expense.date)))
            table.addCell(expense.notes ?: "")
        }
        document.add(table)
        document.close()
    }
}