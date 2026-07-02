package com.example.a212127_arfan_dr_nazatul_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview



data class TransportItem(val name: String, val icon: ImageVector)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TransitAppUI()
            }
        }
    }
}

@Composable
fun TransitAppUI() {

    Box(modifier = Modifier.fillMaxSize()) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {

        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            Surface(
                color = Color.Red,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = Color(0xFF1976D2))
                            Spacer(modifier = Modifier.width(16.dp))
                            Text("Get Me Somewhere", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Home, contentDescription = "Home", tint = Color(0xFF1976D2))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Get Me Home", color = Color.DarkGray)
                        }

                    }

                    Spacer(modifier = Modifier.height(16.dp))


                    TransportGridRow(
                        listOf(
                            TransportItem("All", Icons.Default.Apps),
                            TransportItem("Walk", Icons.Default.DirectionsWalk),
                            TransportItem("Maps", Icons.Default.Map),
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))


                    TransportGridRow(
                        listOf(
                            TransportItem("Bus", Icons.Default.DirectionsBus),
                            TransportItem("MRT", Icons.Default.DirectionsSubway),
                            TransportItem("LRT", Icons.Default.Tram),
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))


                    Text("Trip Stats", color = Color.White, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = Color.Green,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Eco", tint = Color.White)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Track CO2 savings with ", color = Color.White, fontWeight = FontWeight.Bold)
                            Surface(color = Color.Transparent, border = BorderStroke(1.dp, Color.White), shape = CircleShape) {
                                Text(" GO ", color = Color.White, modifier = Modifier.padding(4.dp), fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }


            Surface(
                color = Color(0xFF388E3C),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(Icons.Default.Info, contentDescription = "Info", tint = Color.White)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("You're outside our coverage", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("See all cities >", color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}


@Composable
fun TransportGridRow(items: List<TransportItem>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        items.forEach { item ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Box(
                    modifier = Modifier
                        .background(Color(0xFF388E3C), RoundedCornerShape(8.dp))
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(item.icon, contentDescription = item.name, tint = Color.White)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(item.name, color = Color.White, fontSize = 12.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TransitAppUIPreview() {

    MaterialTheme {
        TransitAppUI()
    }
}