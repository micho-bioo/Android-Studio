package com.drizzy.rentify.model

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import com.drizzy.rentify.data.apartment
import com.google.firebase.database.FirebaseDatabase

class ApartmentAddViewModel : ViewModel() {
    private val database = FirebaseDatabase.getInstance().reference.child("Apartments")

    fun addApartment(name: String, number: String, location: String, rent: String, context: Context) {
        if (name.isBlank() || number.isBlank() || location.isBlank() || rent == null) {
            Toast.makeText(context, "Please fill all fields correctly.", Toast.LENGTH_LONG).show()
            return
        }

        val apartment = apartment(name, number, location, rent)
        val newRef = database.push()
        newRef.setValue(apartment).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Apartment added successfully!", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}