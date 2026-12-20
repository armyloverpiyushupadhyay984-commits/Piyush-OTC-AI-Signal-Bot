package com.piyush.otcaisignal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val pairs = listOf(
    "EUR/USD OTC", "GBP/USD OTC", "AUD/USD OTC", "USD/JPY OTC",
    "EUR/GBP OTC", "EUR/JPY OTC", "AUD/JPY OTC", "USD/CAD OTC", "NZD/USD OTC"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PiyushSignalApp() }
    }
}

@Composable
fun PiyushSignalApp() {
    var selected by remember { mutableStateOf(pairs.first()) }
    var showInfo by remember { mutableStateOf(false) }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF72D6A0), background = Color(0xFF0B1220), surface = Color(0xFF172235)
    )) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF0B1220)) {
            Column(Modifier.fillMaxSize().padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("PIYUSH OTC AI", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("SIGNAL ASSISTANT · ANDROID", fontSize = 11.sp, color = Color(0xFF9EADC2))
                    }
                    AssistChip(onClick = { showInfo = true }, label = { Text("DEMO MODE") })
                }
                Spacer(Modifier.height(18.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172235)), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("CURRENT SIGNAL", color = Color(0xFF9EADC2), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text("WAITING FOR MARKET DATA", color = Color(0xFFFFD166), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("No live CALL / PUT recommendation", color = Color(0xFFB8C4D6), fontSize = 13.sp)
                        Spacer(Modifier.height(12.dp))
                        HorizontalDivider(color = Color(0xFF334258))
                        Spacer(Modifier.height(10.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Pair: $selected", color = Color.White)
                            Text("Expiry: 1 min", color = Color(0xFF72D6A0), fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("YOUR OTC PAIRS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Tap a pair to select it", color = Color(0xFF9EADC2), fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(7.dp), modifier = Modifier.weight(1f)) {
                    items(pairs) { pair ->
                        val active = selected == pair
                        Card(
                            onClick = { selected = pair },
                            colors = CardDefaults.cardColors(containerColor = if (active) Color(0xFF203B36) else Color(0xFF172235)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(pair, color = Color.White, fontWeight = if (active) FontWeight.Bold else FontWeight.Medium, modifier = Modifier.weight(1f))
                                Text("DATA NEEDED", color = Color(0xFFFFD166), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                Text("Safety: no auto-trading · no guaranteed wins · verify all data", color = Color(0xFF9EADC2), fontSize = 10.sp)
            }
        }
        if (showInfo) {
            AlertDialog(
                onDismissRequest = { showInfo = false },
                title = { Text("About this build") },
                text = { Text("This first build is an Android UI prototype. Quotex OTC live price feed is not connected, so it does not generate fabricated signals. A verified, permitted data source is required before signal analysis can be enabled. Never share your Quotex password or OTP.") },
                confirmButton = { TextButton(onClick = { showInfo = false }) { Text("OK") } }
            )
        }
    }
}
