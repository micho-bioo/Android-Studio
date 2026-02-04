package com.drizzy.rentify.model

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.drizzy.rentify.data.TenantView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class TenantListViewModel : ViewModel() {
    private val database = FirebaseDatabase.getInstance().reference.child("Users")

    private val _tenants = MutableLiveData<List<TenantView>>()
    val tenants: LiveData<List<TenantView>> get() = _tenants

    init {
        loadTenants()
    }

    private fun loadTenants() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tenantList = mutableListOf<TenantView>()
                snapshot.children.forEach { child ->
                    val tenant = child.getValue(TenantView::class.java)
                    tenant?.let { tenantList.add(it) }
                }
                _tenants.postValue(tenantList)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Failed to load tenants", error.toException())
            }
        })
    }
}