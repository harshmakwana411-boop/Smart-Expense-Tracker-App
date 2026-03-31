# Smart Expense Tracker App

A modern Android application for tracking daily expenses with features like receipt scanning via OCR, data visualization, and export options.

## Features

- Add, edit, delete expenses with categories
- Monthly and weekly expense tracking
- Pie chart for category-wise expenses
- OCR feature to scan receipts and extract amount, date, and vendor
- Export expenses to PDF and CSV
- Dark mode support
- Clean MVVM architecture with Room database

## Tech Stack

- Language: Kotlin
- Architecture: MVVM
- Database: Room
- Libraries: MPAndroidChart, ML Kit, iText, OpenCSV
- UI: Material Design

## Setup Instructions

1. Clone the repository
2. Open in Android Studio
3. Build and run on device/emulator

## APK Build Instructions

1. In Android Studio, go to Build > Build Bundle(s)/APK(s) > Build APK(s)
2. Locate the APK in app/build/outputs/apk/debug/

## Sample Data

The app starts with an empty database. Add expenses manually or use the OCR feature to scan receipts.