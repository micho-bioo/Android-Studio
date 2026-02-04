package com.drizzy.rentify.model

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.drizzy.rentify.data.tenant

class TenantViewModel : ViewModel() {

    private val _tenantData = MutableLiveData<tenant?>()
    val tenantData: LiveData<tenant?> get() = _tenantData

    private val database = FirebaseDatabase.getInstance().reference

    fun loadTenantData(userId: String) {
        val userRef = database.child("Users").child(userId)

        userRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tenant = snapshot.getValue(tenant::class.java)
                Log.d("TenantViewModel", "Loaded tenant data: $tenant")
                _tenantData.value = tenant
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("TenantViewModel", "Error loading tenant data: ${error.message}")
                _tenantData.value = null
            }
        })
    }
}

