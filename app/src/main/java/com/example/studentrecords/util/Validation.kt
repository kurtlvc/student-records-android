
package com.example.studentrecords.util

fun validateStudent(
    name: String,
    course: String,
    yearText: String
): String? {

    // Check if student name is empty
    if (name.isBlank()) {
        return "Name cannot be empty."
    }

    // Check if course is empty
    if (course.isBlank()) {
        return "Course cannot be empty."
    }

    // Convert year text into a number
    val year = yearText.toIntOrNull()

    // Check if year is between 1 and 5
    if (year == null || year !in 1..5) {
        return "Year level must be a number from 1 to 5."
    }

    // No errors found
    return null
}
