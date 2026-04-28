package com.example.hospitalmanagementsystem.ui.theme.screens.register

import android.widget.Toast
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.hospitalmanagementsystem.R
import com.example.hospitalmanagementsystem.data.AuthViewModel
import com.example.hospitalmanagementsystem.navigation.ROUTE_LOGIN




@Composable
fun RegisterScreen(navController: NavController) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpassword by remember { mutableStateOf("") }
    var phonenumber by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val authViewModel: AuthViewModel = viewModel()

    val isEmailValid = email.contains("@") && email.contains(".")
    val passwordsMatch = password == confirmpassword

    val passwordStrength = when {
        password.length < 6 -> "Weak"
        password.length < 10 -> "Medium"
        else -> "Strong"
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bg")
    val animColor1 by infiniteTransition.animateColor(
        initialValue = Color(0xFF00897B),
        targetValue = Color(0xFF2575FC),
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "c1"
    )
    val animColor2 by infiniteTransition.animateColor(
        initialValue = Color(0xFF004D40),
        targetValue = Color(0xFF607D8B),
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "c2"
    )

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(animColor1, animColor2)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        Image(
            painter = painterResource(id = R.drawable.peters),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.1f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.one),
                contentDescription = null,
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .border(3.dp, Color.White, CircleShape)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                "Create Account",
                fontSize = 28.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {

                Column(modifier = Modifier.padding(20.dp)) {

                    // USERNAME
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        leadingIcon = {
                            Icon(Icons.Default.Person, null, tint = Color(0xFF00897B))
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // EMAIL
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        isError = email.isNotEmpty() && !isEmailValid,
                        label = { Text("Email") },
                        leadingIcon = {
                            Icon(Icons.Default.Email, null, tint = Color(0xFF00897B))
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (!isEmailValid && email.isNotEmpty()) {
                        Text("Invalid email", color = Color.Red, fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // PASSWORD
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        label = { Text("Password") },
                        leadingIcon = {
                            Icon(Icons.Default.Lock, null, tint = Color(0xFF00897B))
                        },
                        trailingIcon = {
                            Icon(
                                if (passwordVisible) Icons.Default.Check else Icons.Default.Star,
                                null,
                                modifier = Modifier.clickable { passwordVisible = !passwordVisible },
                                tint = Color(0xFF00897B)
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text("Strength: $passwordStrength", fontSize = 12.sp, color = Color.Gray)

                    Spacer(modifier = Modifier.height(10.dp))

                    // CONFIRM PASSWORD
                    OutlinedTextField(
                        value = confirmpassword,
                        onValueChange = { confirmpassword = it },
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        label = { Text("Confirm Password") },
                        leadingIcon = {
                            Icon(Icons.Default.Check, null, tint = Color(0xFF00897B))
                        },
                        trailingIcon = {
                            Icon(
                                if (confirmPasswordVisible) Icons.Default.Check else Icons.Default.Star,
                                null,
                                modifier = Modifier.clickable { confirmPasswordVisible = !confirmPasswordVisible },
                                tint = Color(0xFF00897B)
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (!passwordsMatch && confirmpassword.isNotEmpty()) {
                        Text("Passwords do not match", color = Color.Red, fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // PHONE
                    OutlinedTextField(
                        value = phonenumber,
                        onValueChange = {
                            phonenumber = if (it.startsWith("0")) "+254${it.drop(1)}" else it
                        },
                        label = { Text("Phone Number") },
                        leadingIcon = {
                            Icon(Icons.Default.Phone, null, tint = Color(0xFF00897B))
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // REGISTER BUTTON
                    Button(
                        onClick = {
                            if (!isEmailValid) {
                                Toast.makeText(context, "Enter valid email", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            if (!passwordsMatch) {
                                Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            isLoading = true

                            authViewModel.signup(
                                username,
                                email,
                                password,
                                confirmpassword,
                                phonenumber,
                                navController,
                                context
                            )
                            navController.navigate(ROUTE_LOGIN)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isLoading,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00897B)
                        )
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Text("Register")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row {
                        Text("Already have an account?")
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            "Login Here",
                            color = Color(0xFF00897B),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                navController.navigate(ROUTE_LOGIN)
                            }
                        )
                    }
                }
            }
        }
    }
}
