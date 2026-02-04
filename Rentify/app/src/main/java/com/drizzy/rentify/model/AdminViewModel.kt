package com.drizzy.rentify.model

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.drizzy.rentify.data.AdminSummary
import com.google.firebase.database.FirebaseDatabase

class AdminViewModel : ViewModel() {
    private val database = FirebaseDatabase.getInstance().reference

    private val _adminSummary = MutableLiveData<AdminSummary>()
    val adminSummary: LiveData<AdminSummary> get() = _adminSummary

    init {
        loadAdminSummary()
    }

    private fun loadAdminSummary() {
        database.child("Summary").get().addOnSuccessListener { snapshot ->
            val summary = snapshot.getValue(AdminSummary::class.java)
            summary?.let { _adminSummary.postValue(it) }
        }.addOnFailureListener {
            Log.e("Firebase", "Failed to fetch admin data", it)
        }
    }
}