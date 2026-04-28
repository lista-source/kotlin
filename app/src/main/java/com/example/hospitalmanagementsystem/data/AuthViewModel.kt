package com.example.hospitalmanagementsystem.data

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.example.hospitalmanagementsystem.models.UserModel
import com.example.hospitalmanagementsystem.navigation.ROUTE_DASHBOARD
import com.example.hospitalmanagementsystem.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(
        username: String,
        email: String,
        password: String,
        confirmpassword: String,
        phonenumber: String,
        navController: NavController,
        context: Context
    ) {

        // 🔍 VALIDATION
        if (username.isBlank() || email.isBlank() || password.isBlank()
            || confirmpassword.isBlank() || phonenumber.isBlank()
        ) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_LONG).show()
            return
        }

        if (password != confirmpassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(context, "Password must be at least 6 characters", Toast.LENGTH_LONG).show()
            return
        }

        // 🔐 FIREBASE AUTH
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val userId = auth.currentUser?.uid ?: ""

                    val user = UserModel(
                        username = username,
                        email = email,
                        userId = userId,
                        phonenumber = phonenumber
                    )

                    saveUserToDatabase(user, navController, context)

                } else {
                    Log.e("AUTH_ERROR", task.exception?.message.toString())
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Registration failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    private fun saveUserToDatabase(
        user: UserModel,
        navController: NavController,
        context: Context
    ) {

        val dbRef = FirebaseDatabase.getInstance()
            .getReference("Users")
            .child(user.userId)

        dbRef.setValue(user)
            .addOnSuccessListener {
                Toast.makeText(context, "Registered Successfully 🎉", Toast.LENGTH_LONG).show()

                navController.navigate(ROUTE_LOGIN) {
                    popUpTo(0)
                }
            }
            .addOnFailureListener {
                Log.e("DB_ERROR", it.message.toString())
                Toast.makeText(
                    context,
                    "Database Error: ${it.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    fun login(
        email: String,
        password: String,
        navController: NavController,
        context: Context
    ) {

        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Email & Password required", Toast.LENGTH_LONG).show()
            return
        }

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    Toast.makeText(context, "Login Successful ✅", Toast.LENGTH_LONG).show()

                    navController.navigate(ROUTE_DASHBOARD) {
                        popUpTo(0)
                    }

                } else {
                    Log.e("LOGIN_ERROR", task.exception?.message.toString())
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Login failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    fun logout(navController: NavController, context: Context) {
        auth.signOut()
        Toast.makeText(context, "Logged out successfully", Toast.LENGTH_SHORT).show()

        navController.navigate(ROUTE_LOGIN) {
            popUpTo(ROUTE_DASHBOARD) { inclusive = true }
        }
    }
}