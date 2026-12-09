package bd.cleancity.erp

import android.content.Context
import android.os.Bundle
import org.json.JSONArray
import org.json.JSONObject
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF00695C)
private val TealDark = Color(0xFF004D40)
private val Page = Color(0xFFF4F7F6)
private val Ink = Color(0xFF172522)
private val Muted = Color(0xFF52635F)
private val Mint = Color(0xFFE5F4EF)
private val SoftBlue = Color(0xFFEAF1FF)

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

private fun fieldsFor(module: ErpModule, action: String): List<String> = when (module.title) {
    "গ্রাহক ও ভবন" -> if (action.contains("ভবন")) listOf("ভবন / হোল্ডিং নম্বর", "ঠিকানা / এলাকা", "ফ্ল্যাট সংখ্যা") else listOf("গ্রাহকের নাম", "মোবাইল নম্বর", "ভবন / ফ্ল্যাট নম্বর")
    "বিল ও পেমেন্ট" -> if (action.contains("পেমেন্ট")) listOf("গ্রাহক / বিল নম্বর", "টাকার পরিমাণ (BDT)", "পেমেন্ট মাধ্যম") else listOf("গ্রাহক / বিল নম্বর", "বিলের মাস", "টাকার পরিমাণ (BDT)")
    "দৈনিক সংগ্রহ" -> listOf("গ্রাহক / ভবন", "কর্মী / রুট", "সংগ্রহের অবস্থা")
    "অভিযোগ" -> listOf("অভিযোগকারীর নাম", "মোবাইল / ঠিকানা", "অভিযোগের বিবরণ / অবস্থা")
    "কর্মী ও উপস্থিতি" -> if (action.contains("উপস্থিতি")) listOf("কর্মীর নাম / ID", "তারিখ", "উপস্থিতির অবস্থা") else listOf("কর্মীর নাম", "মোবাইল নম্বর", "পদবি / বেতন")
    "বর্জ্য ব্যবস্থাপনা" -> listOf("বর্জ্যের ধরন", "পরিমাণ / ওজন", "এলাকা / গন্তব্য")
    "যানবাহন" -> listOf("গাড়ির নম্বর", "চালক / রুট", "ট্রিপ / জ্বালানি / সার্ভিস তথ্য")
    else -> listOf("রিপোর্টের নাম", "তারিখ / সময়কাল", "মন্তব্য")
}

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
    var selectedAction by remember { mutableStateOf<String?>(null) }
    val colors = lightColorScheme(
        primary = Teal, onPrimary = Color.White, secondary = TealDark,
        background = Page, surface = Color.White, onSurface = Ink, onBackground = Ink,
        tertiary = Color(0xFF3157A4), surfaceVariant = Mint, onSurfaceVariant = Muted
    )
    MaterialTheme(colorScheme = colors) {
        Surface(modifier = Modifier.fillMaxSize(), color = Page) {
            when {
                selectedModule != null && selectedAction != null -> ActionScreen(
                    module = selectedModule!!,
                    action = selectedAction!!,
                    onBack = { selectedAction = null }
                )
                selectedModule != null -> ModuleScreen(
                    module = selectedModule!!,
                    onBack = { selectedModule = null },
                    onActionClick = { selectedAction = it }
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
        Text("CleanCity", color = TealDark, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("বর্জ্য সংগ্রহ, গ্রাহক ব্যবস্থাপনা ও সার্ভিস বিলিং", color = Muted, fontSize = 17.sp)
        Spacer(Modifier.height(28.dp))
        Card(
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("CleanCity প্রস্তুত", color = TealDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(
                    "শুরু করুন চাপলে অফিস ড্যাশবোর্ড খুলবে। এই সংস্করণে মডিউলের ফর্মে তথ্য যোগ, তালিকা দেখা ও মুছে ফেলা যাবে।",
                    color = Ink, fontSize = 16.sp, lineHeight = 25.sp
                )
                Text("স্থানীয় ডিভাইসে অফলাইন ডেটা", color = Muted, fontSize = 14.sp)
                Text("মুদ্রা: BDT  •  ভাষা: বাংলা / English", color = Muted, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(28.dp))
        Button(
            onClick = onStart, modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Teal)
        ) { Text("শুরু করুন", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
    }
}

@Composable
private fun DashboardScreen(onBack: () -> Unit, onModuleClick: (ErpModule) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Page)
            .verticalScroll(rememberScrollState()).padding(20.dp)
    ) {
        Text("CleanCity", color = TealDark, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("অফিস ড্যাশবোর্ড", color = Muted, fontSize = 16.sp)
        Spacer(Modifier.height(18.dp))
        Card(
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TealDark)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("স্বাগতম!", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text("মডিউল খুলে প্রয়োজনীয় তথ্য যোগ করুন। তথ্য এই ফোনে অফলাইনে সংরক্ষিত হবে।", color = Color.White, fontSize = 14.sp, lineHeight = 21.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("মডিউলসমূহ", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        erpModules.chunked(2).forEach { rowModules ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                rowModules.forEach { module ->
                    Card(
                        modifier = Modifier.weight(1f).height(126.dp).clickable { onModuleClick(module) },
                        shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(Modifier.fillMaxSize().padding(13.dp), verticalArrangement = Arrangement.Center) {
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
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp)) {
            Text("আগের পেজে ফিরুন", fontSize = 16.sp)
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ModuleScreen(module: ErpModule, onBack: () -> Unit, onActionClick: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Page)
            .verticalScroll(rememberScrollState()).padding(20.dp)
    ) {
        Text("CleanCity", color = TealDark, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Text(module.title, color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(module.english, color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(18.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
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
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp).clickable { onActionClick(action) },
                colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(17.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(action, color = TealDark, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text("খুলুন  ›", color = Teal, fontSize = 14.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp)) {
            Text("ড্যাশবোর্ডে ফিরুন", fontSize = 16.sp)
        }
    }
}

@Composable
private fun ActionScreen(module: ErpModule, action: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val key = remember(module.title, action) { "records_" + module.title + "_" + action }
    val records = remember(key) { mutableStateListOf<List<String>>().apply { addAll(loadOrSeedRecords(context, key, module, action)) } }
    val labels = fieldsFor(module, action)
    val inputs = remember(key) { mutableStateListOf("", "", "") }
    var validation by remember { mutableStateOf<String?>(null) }
    var deleteIndex by remember { mutableStateOf<Int?>(null) }
    var detailIndex by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().background(Page)
            .verticalScroll(rememberScrollState()).padding(20.dp)
    ) {
        Text("CleanCity", color = TealDark, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(14.dp))
        Text(action, color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(module.title + " • " + module.english, color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(18.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("নতুন তথ্য যোগ করুন", color = TealDark, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("নিচের সংরক্ষিত নমুনা রেকর্ড দেখে ফর্ম পরীক্ষা করুন।", color = Muted, fontSize = 13.sp)
                labels.forEachIndexed { index, label ->
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(label, color = TealDark, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        // Explicitly force both the editable text and its inherited
                        // content style to dark ink; keep the field surface pure white.
                        androidx.compose.runtime.CompositionLocalProvider(
                            androidx.compose.material3.LocalTextStyle provides TextStyle(
                                color = Color(0xFF111111),
                                fontSize = 16.sp
                            ),
                            androidx.compose.material3.LocalContentColor provides Color(0xFF111111)
                        ) {
                            TextField(
                                value = inputs[index],
                                onValueChange = { inputs[index] = it },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = index != 2,
                                textStyle = TextStyle(
                                    color = Color(0xFF111111),
                                    fontSize = 16.sp
                                ),
                                placeholder = {
                                    Text("এখানে লিখুন...", color = Color(0xFF6B7280), fontSize = 16.sp)
                                },
                                colors = TextFieldDefaults.colors(
                                    focusedTextColor = Color(0xFF111111),
                                    unfocusedTextColor = Color(0xFF111111),
                                    disabledTextColor = Color(0xFF6B7280),
                                    errorTextColor = Color(0xFFB3261E),
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    disabledContainerColor = Color(0xFFF3F4F6),
                                    cursorColor = Teal,
                                    focusedIndicatorColor = Teal,
                                    unfocusedIndicatorColor = Teal,
                                    focusedPlaceholderColor = Color(0xFF6B7280),
                                    unfocusedPlaceholderColor = Color(0xFF6B7280)
                                ),
                                shape = RoundedCornerShape(10.dp)
                            )
                        }
                    }
                }
                if (validation != null) Text(validation!!, color = Color(0xFFB3261E), fontSize = 13.sp)
                Button(
                    onClick = {
                        if (inputs.all { it.isNotBlank() }) {
                            val item = inputs.toList()
                            records.add(0, item)
                            saveRecords(context, key, records)
                            for (i in inputs.indices) inputs[i] = ""
                            validation = "তথ্য এই ফোনে সংরক্ষণ হয়েছে।"
                        } else {
                            validation = "সব ঘর পূরণ করুন।"
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = Color.White)
                ) { Text("তথ্য সংরক্ষণ করুন", fontSize = 16.sp, fontWeight = FontWeight.Bold) }
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("সংরক্ষিত তথ্য", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("মোট: ${records.size}", color = Teal, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(8.dp))
        if (records.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Text("এখনো কোনো তথ্য যোগ করা হয়নি। উপরের ফর্ম পূরণ করে সংরক্ষণ করুন।", modifier = Modifier.padding(16.dp), color = Muted)
            }
        } else {
            records.forEachIndexed { index, record ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp).clickable { detailIndex = index },
                    colors = CardDefaults.cardColors(containerColor = if (index % 2 == 0) Color.White else Mint),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(record.firstOrNull().orEmpty().ifBlank { "রেকর্ড #${index + 1}" }, color = TealDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        record.drop(1).take(1).forEach { Text(it, color = Ink, fontSize = 14.sp) }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("বিস্তারিত দেখতে চাপ দিন  ›", color = Teal, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            TextButton(onClick = { deleteIndex = index }) { Text("মুছুন", color = Color(0xFFB3261E)) }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealDark, contentColor = Color.White)) {
            Text("মডিউলে ফিরে যান", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
    }

    if (detailIndex != null) {
        val detailRecord = records.getOrNull(detailIndex!!)
        if (detailRecord != null) {
            AlertDialog(
                onDismissRequest = { detailIndex = null },
                title = { Text("সম্পূর্ণ রেকর্ড", color = TealDark, fontWeight = FontWeight.Bold) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(action, color = Muted, fontSize = 13.sp)
                        detailRecord.forEachIndexed { fieldIndex, value ->
                            Card(colors = CardDefaults.cardColors(containerColor = Mint), shape = RoundedCornerShape(10.dp)) {
                                Column(Modifier.fillMaxWidth().padding(12.dp)) {
                                    Text(labels.getOrElse(fieldIndex) { "তথ্য ${fieldIndex + 1}" }, color = Muted, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                    Spacer(Modifier.height(4.dp))
                                    Text(value.ifBlank { "—" }, color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { detailIndex = null }) { Text("বন্ধ করুন", color = Teal) } },
                dismissButton = { TextButton(onClick = { deleteIndex = detailIndex; detailIndex = null }) { Text("রেকর্ড মুছুন", color = Color(0xFFB3261E)) } }
            )
        }
    }

    if (deleteIndex != null) {
        AlertDialog(
            onDismissRequest = { deleteIndex = null },
            title = { Text("রেকর্ড মুছবেন?") },
            text = { Text("এই ফোনের সংরক্ষিত তালিকা থেকে তথ্যটি মুছে যাবে।") },
            confirmButton = {
                TextButton(onClick = {
                    records.removeAt(deleteIndex!!)
                    saveRecords(context, key, records)
                    deleteIndex = null
                }) { Text("মুছে ফেলুন") }
            },
            dismissButton = { TextButton(onClick = { deleteIndex = null }) { Text("বাতিল") } }
        )
    }
}

private fun loadRecords(context: Context, key: String): List<List<String>> {
    val raw = context.getSharedPreferences("cleancity_local_data", Context.MODE_PRIVATE).getString(key, "[]") ?: "[]"
    return try {
        val array = JSONArray(raw)
        (0 until array.length()).map { index ->
            val row = array.getJSONArray(index)
            (0 until row.length()).map { row.optString(it, "") }
        }
    } catch (_: Exception) { emptyList() }
}

private fun saveRecords(context: Context, key: String, records: List<List<String>>) {
    val array = JSONArray()
    records.forEach { record ->
        val row = JSONArray()
        record.forEach { row.put(it) }
        array.put(row)
    }
    context.getSharedPreferences("cleancity_local_data", Context.MODE_PRIVATE)
        .edit().putString(key, array.toString()).apply()
}

private fun sampleRecord(module: ErpModule, action: String): List<String> = when (module.title) {
    "গ্রাহক ও ভবন" -> if (action.contains("ভবন")) listOf("H-102", "ধানমন্ডি, ঢাকা", "12") else listOf("মোঃ রহিম উদ্দিন", "01712345678", "H-102 / Flat-3A")
    "বিল ও পেমেন্ট" -> if (action.contains("পেমেন্ট")) listOf("INV-2026-001", "1500", "bKash") else listOf("CUS-001 / INV-2026-001", "12-2026", "1500")
    "দৈনিক সংগ্রহ" -> listOf("H-102 / Flat-3A", "করিম / রুট-01", "সংগ্রহ সম্পন্ন")
    "অভিযোগ" -> listOf("মোঃ সালমা বেগম", "01712345678 / ধানমন্ডি", "বর্জ্য সংগ্রহ হয়নি / নতুন")
    "কর্মী ও উপস্থিতি" -> if (action.contains("উপস্থিতি")) listOf("EMP-001 / করিম", "10-12-2026", "উপস্থিত") else listOf("মোঃ করিম", "01812345678", "সংগ্রাহক / 18000")
    "বর্জ্য ব্যবস্থাপনা" -> listOf("গৃহস্থালি", "25 কেজি", "ধানমন্ডি / ট্রান্সফার স্টেশন")
    "যানবাহন" -> listOf("ঢাকা মেট্রো-গ-১২-৩৪৫৬", "চালক: করিম / রুট-01", "ট্রিপ-01 / 500 টাকা / সার্ভিস ঠিক")
    else -> listOf("দৈনিক সংগ্রহ রিপোর্ট", "10-12-2026", "পরীক্ষার নমুনা")
}

private fun loadOrSeedRecords(context: Context, key: String, module: ErpModule, action: String): List<List<String>> {
    val prefs = context.getSharedPreferences("cleancity_local_data", Context.MODE_PRIVATE)
    val saved = loadRecords(context, key)
    val seedFlag = "seeded_" + key
    if (!prefs.getBoolean(seedFlag, false)) {
        val seeded = if (saved.isEmpty()) listOf(sampleRecord(module, action)) else saved
        saveRecords(context, key, seeded)
        prefs.edit().putBoolean(seedFlag, true).apply()
        return seeded
    }
    return saved
}
