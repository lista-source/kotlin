package com.example.hospitalmanagementsystem.ui.theme.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystem.data.AuthViewModel


private val TealDark    = Color(0xFF00695C)
private val TealMedium  = Color(0xFF00897B)
private val TealLight   = Color(0xFFE0F2F1)
private val TealAccent  = Color(0xFF004D40)
private val White       = Color.White
private val TextDark    = Color(0xFF1A1A2E)
private val TextMuted   = Color(0xFF607D8B)


data class QuickAction(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit = {}
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
//    onLogout: () -> Unit = {},
    navController: NavController
) {
    val selectedItem = remember { mutableStateOf(0) }
    val authViewModel: AuthViewModel = viewModel()
    val context = LocalContext.current


    var showLogoutDialog by remember { mutableStateOf(false) }


    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            icon = {
                Icon(
                    Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = null,
                    tint = TealDark
                )
            },
            title = {
                Text(
                    text = "Logout",
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to logout from EduAfya Hospital?",
                    color = TextMuted
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        authViewModel.logout(navController,context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TealDark)
                ) {
                    Text("Logout", color = White)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel", color = TealDark)
                }
            },
            containerColor = White,
            shape = RoundedCornerShape(20.dp)
        )
    }

    Scaffold(
        topBar = {

            TopAppBar(
                title = {
                    Text(
                        text = "EduAfya Hospital",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = White
                    )
                },
                actions = {

                    IconButton(onClick = { showLogoutDialog = true }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                modifier = Modifier.background(
                    Brush.horizontalGradient(listOf(TealAccent, TealMedium))
                )
            )
        },
        bottomBar = {

            NavigationBar(containerColor = TealAccent) {
                listOf(
                    Triple(Icons.Filled.Settings, "Settings", 0),
                    Triple(Icons.Filled.Email,    "Messages", 1),
                    Triple(Icons.Filled.Person,   "Profile",  2)
                ).forEach { (icon, label, index) ->
                    NavigationBarItem(
                        selected = selectedItem.value == index,
                        onClick  = { selectedItem.value = index },
                        icon     = { Icon(icon, contentDescription = label) },
                        label    = { Text(label, fontSize = 11.sp) },
                        colors   = NavigationBarItemDefaults.colors(
                            selectedIconColor   = TealDark,
                            unselectedIconColor = White.copy(alpha = 0.7f),
                            selectedTextColor   = White,
                            unselectedTextColor = White.copy(alpha = 0.7f),
                            indicatorColor      = White
                        )
                    )
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF4F9F9))
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {


            Text(
                text = "Welcome Back 👋",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Text(
                text = "Here's what's happening today",
                fontSize = 14.sp,
                color = TextMuted,
                modifier = Modifier.padding(bottom = 20.dp)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard("120", "Patients",   TealDark,   Modifier.weight(1f))
                StatCard("14",  "Doctors",    TealMedium, Modifier.weight(1f))
                StatCard("8",   "Wards",      TealAccent, Modifier.weight(1f))
            }


            Text(
                text = "Quick Actions",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark,
                modifier = Modifier.padding(bottom = 10.dp)
            )


            val actions = listOf(
                QuickAction("Add Patient",        "Register new patient details",      Icons.Filled.Person, onClick={navController.navigate("add_patient")}),
                QuickAction("View Appointments",  "Check today's schedule and manage appointments",Icons.Filled.DateRange, onClick={navController.navigate("view_patient")}),
                QuickAction("Medical Records",    "Access patient history & files",    Icons.Filled.Email),
                QuickAction("Staff Management",   "Manage doctors & nursing staff",    Icons.Filled.Lock)
            )

            actions.forEach { action ->
                ActionCard(action)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}


@Composable
fun StatCard(value: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        onClick = {},
        modifier = modifier.height(90.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            Text(label, color = White.copy(alpha = 0.85f), fontSize = 12.sp)
        }
    }
}


@Composable
fun ActionCard(action: QuickAction) {
    Card(
        onClick = {action.onClick()},
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(TealLight, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    action.icon,
                    contentDescription = action.title,
                    tint = TealDark,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(action.title, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                Text(action.subtitle, fontSize = 13.sp, color = TextMuted)
            }


        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(rememberNavController())
}