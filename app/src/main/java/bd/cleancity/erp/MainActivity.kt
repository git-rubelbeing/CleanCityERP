package bd.cleancity.erp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF00695C)
private val TealDark = Color(0xFF004D40)
private val Page = Color(0xFFF4F7F6)
private val Ink = Color(0xFF172522)
private val Muted = Color(0xFF52635F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CleanCityApp() }
    }
}

@Composable
fun CleanCityApp() {
    var showDashboard by remember { mutableStateOf(false) }
    val colors = lightColorScheme(
        primary = Teal,
        onPrimary = Color.White,
        secondary = TealDark,
        background = Page,
        surface = Color.White,
        onSurface = Ink,
        onBackground = Ink
    )

    MaterialTheme(colorScheme = colors) {
        Surface(modifier = Modifier.fillMaxSize(), color = Page) {
            if (showDashboard) {
                DashboardScreen(onBack = { showDashboard = false })
            } else {
                WelcomeScreen(onStart = { showDashboard = true })
            }
        }
    }
}

@Composable
private fun WelcomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Page).padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("CleanCity ERP", color = TealDark, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(
            "বর্জ্য সংগ্রহ, গ্রাহক ব্যবস্থাপনা ও সার্ভিস বিলিং",
            color = Muted,
            fontSize = 17.sp,
            lineHeight = 26.sp
        )
        Spacer(Modifier.height(28.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("প্রাথমিক অ্যাপ প্রস্তুত", color = TealDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(
                    "এটি CleanCity ERP-এর প্রথম Android সংস্করণ। এখন আপনি প্রাথমিক ড্যাশবোর্ড দেখতে পারবেন। গ্রাহক, বিল, পেমেন্ট ও ডেটা Sync-এর পূর্ণ কার্যক্রম পরবর্তী ধাপে যুক্ত হবে।",
                    color = Ink,
                    fontSize = 16.sp,
                    lineHeight = 25.sp
                )
                Text("সংযোগ: Offline-ready shell", color = Muted, fontSize = 14.sp)
                Text("মুদ্রা: BDT   •   ভাষা: বাংলা / English", color = Muted, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(28.dp))
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal)
        ) {
            Text("শুরু করুন", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
        Text("প্রাথমিক সংস্করণ • আরও ফিচার নির্মাণাধীন", color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun DashboardScreen(onBack: () -> Unit) {
    val modules = listOf(
        "গ্রাহক ও ভবন" to "Customer & Property",
        "বিল ও পেমেন্ট" to "Billing & Payments",
        "দৈনিক সংগ্রহ" to "Door-to-door Collection",
        "অভিযোগ" to "Complaints",
        "কর্মী ও উপস্থিতি" to "HR & Attendance",
        "বর্জ্য ব্যবস্থাপনা" to "Waste Management",
        "যানবাহন" to "Fleet",
        "রিপোর্ট" to "Reports"
    )
    Column(
        modifier = Modifier.fillMaxSize().background(Page).padding(20.dp)
    ) {
        Text("CleanCity ERP", color = TealDark, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("অফিস ড্যাশবোর্ড", color = Muted, fontSize = 16.sp)
        Spacer(Modifier.height(18.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TealDark)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("স্বাগতম!", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(
                    "এটি প্রাথমিক ড্যাশবোর্ডের নমুনা। তালিকার মডিউলগুলো এখনো পূর্ণ কার্যকর করা হয়নি।",
                    color = Color.White,
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("মডিউলসমূহ", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(modules) { module ->
                Card(
                    modifier = Modifier.fillMaxWidth().height(105.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(12.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(module.first, color = TealDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(5.dp))
                        Text(module.second, color = Muted, fontSize = 11.sp)
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("আগের পেজে ফিরুন", fontSize = 16.sp)
        }
    }
}
