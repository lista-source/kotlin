package com.example.hospitalmanagementsystem.ui.theme.screens.splash

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.hospitalmanagementsystem.R
import com.example.hospitalmanagementsystem.navigation.ROUTE_LOGIN
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun SplashScreen(navController: NavController) {


    val infiniteTransition = rememberInfiniteTransition(label = "bg")

    val color1 by infiniteTransition.animateColor(
        initialValue = Color(0xFF00897B),
        targetValue = Color(0xFF2575FC),
        animationSpec = infiniteRepeatable(
            tween(3000),
            RepeatMode.Reverse
        ), label = "c1"
    )

    val color2 by infiniteTransition.animateColor(
        initialValue = Color(0xFF004D40),
        targetValue = Color(0xFF607D8B),
        animationSpec = infiniteRepeatable(
            tween(3000),
            RepeatMode.Reverse
        ), label = "c2"
    )

    val gradient = Brush.verticalGradient(listOf(color1, color2))


    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            tween(900, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ), label = "pulse"
    )

    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(900),
            RepeatMode.Reverse
        ), label = "glow"
    )


    var textVisible by remember { mutableStateOf(false) }


    LaunchedEffect(true) {
        delay(1200)
        textVisible = true
        delay(1800)
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        Image(
            painter = painterResource(id = R.drawable.peters),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.1f)
        )


        Canvas(modifier = Modifier.fillMaxSize()) {
            repeat(25) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.05f),
                    radius = Random.nextFloat() * 6f + 2f,
                    center = Offset(
                        x = Random.nextFloat() * size.width,
                        y = Random.nextFloat() * size.height
                    )
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Box(contentAlignment = Alignment.Center) {


                Box(
                    modifier = Modifier
                        .size(170.dp)
                        .scale(pulseScale)
                        .alpha(glowAlpha)
                        .background(
                            Color.White.copy(alpha = 0.15f),
                            shape = CircleShape
                        )
                )


                Image(
                    painter = painterResource(id = R.drawable.one),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(120.dp)
                        .scale(pulseScale)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            Text(
                text = "Hospital Management System",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.alpha(if (textVisible) 1f else 0f)
            )

            Spacer(modifier = Modifier.height(6.dp))


            Text(
                text = "Care • Efficiency • Trust",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.alpha(if (textVisible) 1f else 0f)
            )
        }
    }
}