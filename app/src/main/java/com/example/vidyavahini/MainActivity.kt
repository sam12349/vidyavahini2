package com.example.vidyavahini

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VidyaVahiniApp()
        }
    }
}

@Composable
fun VidyaVahiniApp() {
    var currentRoute by remember { mutableStateOf<String?>(null) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        if (currentRoute == null) {
            RouteSelectionScreen(onRouteSelected = { currentRoute = it })
        } else {
            BusTrackerScreen(routeName = currentRoute!!, onBack = { currentRoute = null })
        }
    }
}

@Composable
fun RouteSelectionScreen(onRouteSelected: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(70.dp), tint = Color(0xFF1B5E20))
        Text("Vidya-Vahini AI", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
        Text("Future of Student Commute", color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        val routes = listOf("Route 101: Rural North", "Route 202: East Village", "Route 305: West Forest")
        routes.forEach { route ->
            Button(
                onClick = { onRouteSelected(route) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(55.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(route)
            }
        }
    }
}

@Composable
fun BusTrackerScreen(routeName: String, onBack: () -> Unit) {
    val context = LocalContext.current

    // Core State Variables
    var lastPingLocation by remember { mutableStateOf("Main Gate") }
    var etaMinutes by remember { mutableStateOf(20) }
    var ecoPoints by remember { mutableStateOf(150) }
    var co2Saved by remember { mutableStateOf(4.2) } // Single source of truth for CO2
    var reachedCollege by remember { mutableStateOf(false) }
    var sosTriggered by remember { mutableStateOf(false) }
    var aiPrediction by remember { mutableStateOf("Bus is on schedule") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Back Button
        TextButton(onClick = onBack) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ArrowBack, contentDescription = null, modifier = Modifier.size(20.dp))
                Text(" Back")
            }
        }

        // Live Dashboard Card
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (sosTriggered) Color(0xFFFFEBEE) else Color(0xFFF1F8E9)
            ),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(routeName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Surface(color = Color(0xFF1B5E20), shape = RoundedCornerShape(16.dp)) {
                        Text("🌱 $ecoPoints Pts", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // DYNAMIC CONTENT: Switches between Tracking, SOS, and Arrived status
                when {
                    sosTriggered -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("PEER SOS ACTIVE", fontWeight = FontWeight.Bold, color = Color.Red, fontSize = 22.sp)
                        }
                        Text("Sharing your coordinates with nearby students.", fontSize = 12.sp, color = Color.DarkGray)
                    }
                    reachedCollege -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("ARRIVED SAFELY", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 22.sp)
                        }
                        Text("Parents have been notified.", fontSize = 14.sp, color = Color.Gray)
                    }
                    else -> {
                        Text("Current Location: $lastPingLocation", color = Color.DarkGray)
                        Text("ETA: $etaMinutes MINS", fontWeight = FontWeight.Bold, color = Color.Red, fontSize = 24.sp)
                    }
                }

                Divider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)

                // UNIQUE FEATURE: Sustainability Display
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Eco, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("CO₂ Saved Today:", fontSize = 12.sp, color = Color(0xFF2E7D32))
                    }
                    // Format to 1 decimal place
                    Text("${"%.1f".format(co2Saved)} kg CO₂", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1B5E20))
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Psychology, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("AI Insight: $aiPrediction", fontSize = 12.sp, color = Color(0xFF1976D2))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Analyze Route Action
        Button(
            onClick = {
                aiPrediction = "Traffic at Bridge. +5 min delay."
                etaMinutes += 5
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF455A64)),
            enabled = !reachedCollege && !sosTriggered
        ) {
            Icon(Icons.Default.Timeline, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Analyze Route with AI")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // SOS Toggle Button
        Button(
            onClick = {
                sosTriggered = !sosTriggered
                if (sosTriggered) {
                    Toast.makeText(context, "SOS Beacon Sent!", Toast.LENGTH_LONG).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (sosTriggered) Color.Gray else Color(0xFFD32F2F)
            ),
            enabled = !reachedCollege
        ) {
            Icon(if (sosTriggered) Icons.Default.Close else Icons.Default.Notifications, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (sosTriggered) "Cancel Beacon" else "Trigger Peer SOS")
        }

        Spacer(modifier = Modifier.weight(1f))

        // BOTTOM CORE ACTIONS
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    lastPingLocation = "Forest Crossing"
                    etaMinutes = 8
                    ecoPoints += 10
                    co2Saved += 0.5 // Now correctly updates the displayed value
                    Toast.makeText(context, "+10 Points & CO2 Saved!", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                enabled = !reachedCollege && !sosTriggered
            ) {
                Text("Ping Bus")
            }

            Button(
                onClick = {
                    reachedCollege = true
                    Toast.makeText(context, "Arrival Confirmed", Toast.LENGTH_LONG).show()
                },
                modifier = Modifier.weight(1f).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
                enabled = !reachedCollege && !sosTriggered
            ) {
                Text("Safe Reach")
            }
        }
    }
}