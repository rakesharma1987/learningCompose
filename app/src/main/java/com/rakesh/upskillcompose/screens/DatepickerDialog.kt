package com.rakesh.upskillcompose.screens

import android.util.Log
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun datePickerDialog(
    showDialog: Boolean,
    onDismiss: () -> Unit,
    onDateSelected: (String) -> Unit
) {
    var datePickerState = rememberDatePickerState()

    if (showDialog){
        DatePickerDialog(
            onDismissRequest = {
                 onDismiss()
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selectedDate = datePickerState.selectedDateMillis
                        val date = convertMilliToDateTime(selectedDate)
                        Log.d("SelectedDate: ", "Date: $date")
                        onDateSelected(date)
                        onDismiss()
                    }
                ) {
                    Text("Ok", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        onDismiss()
                    }
                ) {
                    Text("Cancel", color = Color.White)
                }
            }
        ) {
            DatePicker(
                state = datePickerState
            )
        }
    }
}


fun convertMilliToDateTime(milli: Long?): String{
    val formater = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return formater.format(Date(milli!!))
}
