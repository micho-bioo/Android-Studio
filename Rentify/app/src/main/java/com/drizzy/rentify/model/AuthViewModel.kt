package com.drizzy.rentify.model

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.drizzy.rentify.navigation.ROUTE_TENANT_HOME
import com.drizzy.rentify.navigation.ROUTE_TENANT_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import java.time.LocalDate

class AuthViewModel(var navController: NavHostController, var context: Context){

    var Auth: FirebaseAuth


    init {
        Auth= FirebaseAuth.getInstance()

    }
    fun signup(
        fullName: String,
        phoneNumber: String,
        houseNumber: String,
        moveInDate: LocalDate,
        email: String,
        password: String
    ) {
        if (fullName.isBlank() || phoneNumber.isBlank() || houseNumber.isBlank() || email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill all required fields.", Toast.LENGTH_LONG).show()
            return
        }

        Auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val userId = Auth.currentUser!!.uid
                val tenant = com.drizzy.rentify.data.tenant(
                    fullName = fullName,
                    houseNumber = houseNumber,
                    phoneNumber = phoneNumber,
                    moveInDate = moveInDate.toString(), // Ensure it's stored as string
                    email = email,
                    password = password,
                    userId = userId
                )

                val regRef = FirebaseDatabase.getInstance().getReference("Users").child(userId)
                regRef.setValue(tenant).addOnCompleteListener { saveTask ->
                    if (saveTask.isSuccessful) {
                        Toast.makeText(context, "Sign up successful!", Toast.LENGTH_LONG).show()
                        navController.navigate(ROUTE_TENANT_HOME)
                    } else {
                        Toast.makeText(context, "${saveTask.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
            } else {
                Toast.makeText(context, "${task.exception?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    fun login(email: String,password: String){
        Auth.signInWithEmailAndPassword(email,password).addOnCompleteListener {

            if (it.isSuccessful){
                Toast.makeText(context,"Succeffully Logged in",Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_TENANT_HOME)
            }else{
                Toast.makeText(context,"${it.exception!!.message}",Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_TENANT_LOGIN)
            }
        }

    }
    fun logout(){
        Auth.signOut()
        navController.navigate(ROUTE_TENANT_LOGIN)
    }
    fun isloggedin():Boolean{
        return Auth.currentUser !=null
    }
}
