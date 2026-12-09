package bd.cleancity.erp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

private data class ErpModule(
    val title: String,
    val english: String,
    val description: String,
    val actions: List<String>
)

private val erpModules = listOf(
    ErpModule("গ্রাহক ও ভবন", "Customer & Property", "ভবন, ফ্ল্যাট, গ্রাহক এবং সার্ভিস অ্যাকাউন্ট ব্যবস্থাপনা।", listOf("গ্রাহক তালিকা", "নতুন গ্রাহক", "ভবন ও ফ্ল্যাট")),
    ErpModule("বিল ও পেমেন্ট", "Billing & Payments", "মাসিক বিল, বকেয়া, আংশিক পেমেন্ট এবং রসিদ ব্যবস্থাপনা।", listOf("বিলের তালিকা", "পেমেন্ট গ্রহণ", "বকেয়া রিপোর্ট")),
    ErpModule("দৈনিক সংগ্রহ", "Door-to-door Collection", "দৈনিক রুট, কর্মী অ্যাসাইনমেন্ট এবং সংগ্রহের অবস্থা।", listOf("আজকের কাজ", "রুট ও দায়িত্ব", "মিসড সংগ্রহ")),
    ErpModule("অভিযোগ", "Complaints", "অভিযোগ গ্রহণ, যাচাই, দায়িত্ব প্রদান, সমাধান ও ফিডব্যাক।", listOf("নতুন অভিযোগ", "চলমান অভিযোগ", "বন্ধ / পুনরায় খোলা")),
    ErpModule("কর্মী ও উপস্থিতি", "HR & Attendance", "কর্মী, শিফট, উপস্থিতি, ছুটি এবং বেতন ব্যবস্থাপনা।", listOf("কর্মী তালিকা", "উপস্থিতি", "ছুটি ও বেতন")),
    ErpModule("বর্জ্য ব্যবস্থাপনা", "Waste Management", "বর্জ্যের ধরন, পরিমাণ, সংগ্রহ এবং স্থানান্তরের রেকর্ড।", listOf("বর্জ্য রেকর্ড", "বর্জ্যের ধরন", "স্থানান্তর রেকর্ড")),
    ErpModule("যানবাহন", "Fleet", "যানবাহন, চালক, রুট, জ্বালানি ও রক্ষণাবেক্ষণ।", listOf("যানবাহন তালিকা", "ট্রিপ রেকর্ড", "মেইনটেন্যান্স")),
    ErpModule("রিপোর্ট", "Reports", "বিলিং, সংগ্রহ, কর্মী, বর্জ্য এবং আর্থিক প্রতিবেদন।", listOf("দৈনিক রিপোর্ট", "বকেয়া রিপোর্ট", "সংগ্রহ রিপোর্ট"))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CleanCityApp() }
    }
}

@Composable
fun CleanCityApp() {
    var showDashboard by remember { mutableStateOf(false) }
    var selectedModule by remember { mutableStateOf<ErpModule?>(null) }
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
            when {
                selectedModule != null -> ModuleScreen(
                    module = selectedModule!!,
                    onBack = { selectedModule = null }
                )
                showDashboard -> DashboardScreen(
                    onBack = { showDashboard = false },
                    onModuleClick = { selectedModule = it }
                )
                else -> WelcomeScreen(onStart = { showDashboard = true })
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
        Text("বর্জ্য সংগ্রহ, গ্রাহক ব্যবস্থাপনা ও সার্ভিস বিলিং", color = Muted, fontSize = 17.sp)
        Spacer(Modifier.height(28.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("CleanCity ERP প্রস্তুত", color = TealDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(
                    "শুরু করুন চাপলে অফিস ড্যাশবোর্ড খুলবে। এটি প্রাথমিক সংস্করণ; তথ্য সংরক্ষণ, বিলিং ও Sync-এর পূর্ণ ফিচার ধাপে ধাপে যুক্ত হচ্ছে।",
                    color = Ink, fontSize = 16.sp, lineHeight = 25.sp
                )
                Text("সংযোগ: Offline-ready shell", color = Muted, fontSize = 14.sp)
                Text("মুদ্রা: BDT  •  ভাষা: বাংলা / English", color = Muted, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(28.dp))
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal)
        ) { Text("শুরু করুন", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
    }
}

@Composable
private fun DashboardScreen(onBack: () -> Unit, onModuleClick: (ErpModule) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Page)
            .verticalScroll(rememberScrollState()).padding(20.dp)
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
                    "যে মডিউলটি খুলতে চান সেটিতে চাপ দিন। প্রতিটি মডিউলের আলাদা স্ক্রিন ও মেনু আছে।",
                    color = Color.White, fontSize = 14.sp, lineHeight = 21.sp
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("মডিউলসমূহ", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        erpModules.chunked(2).forEach { rowModules ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowModules.forEach { module ->
                    Card(
                        modifier = Modifier.weight(1f).height(126.dp)
                            .clickable { onModuleClick(module) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(13.dp),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(module.title, color = TealDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(7.dp))
                            Text(module.english, color = Muted, fontSize = 11.sp)
                            Spacer(Modifier.height(7.dp))
                            Text("খুলতে চাপ দিন  ›", color = Teal, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                if (rowModules.size == 1) Spacer(Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
        }
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) { Text("আগের পেজে ফিরুন", fontSize = 16.sp) }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ModuleScreen(module: ErpModule, onBack: () -> Unit) {
    var message by remember { mutableStateOf<String?>(null) }
    Column(
        modifier = Modifier.fillMaxSize().background(Page)
            .verticalScroll(rememberScrollState()).padding(20.dp)
    ) {
        Text("CleanCity ERP", color = TealDark, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Text(module.title, color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(module.english, color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(18.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("এই মডিউল", color = TealDark, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(module.description, color = Ink, fontSize = 16.sp, lineHeight = 25.sp)
            }
        }
        Spacer(Modifier.height(20.dp))
        Text("মেনু", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        module.actions.forEach { action ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
                    .clickable { message = "$action ফিচারটি পরবর্তী ডেভেলপমেন্ট ধাপে যুক্ত হবে।" },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(17.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(action, color = TealDark, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text("খুলুন  ›", color = Teal, fontSize = 14.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            "নোট: এই সংস্করণে মডিউল নেভিগেশন চালু হয়েছে। প্রকৃত ডেটা যোগ/সম্পাদনা, ডেটাবেস ও Sync এখনো যুক্ত হয়নি।",
            color = Muted, fontSize = 13.sp, lineHeight = 20.sp
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) { Text("ড্যাশবোর্ডে ফিরুন", fontSize = 16.sp) }
    }

    if (message != null) {
        AlertDialog(
            onDismissRequest = { message = null },
            title = { Text("ফিচার নোট") },
            text = { Text(message!!) },
            confirmButton = {
                TextButton(onClick = { message = null }) { Text("ঠিক আছে") }
            }
        )
    }
}
