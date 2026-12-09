package bd.cleancity.erp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CleanCityApp() }
    }
}

@Composable
fun CleanCityApp() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("CleanCity ERP", style = MaterialTheme.typography.headlineMedium)
                Text("অফলাইন-প্রথম বর্জ্য সংগ্রহ ও সার্ভিস বিলিং")
                Card {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("প্রাথমিক অ্যাপ প্রস্তুত", style = MaterialTheme.typography.titleLarge)
                        Text("এটি প্রাথমিক Android shell। এখনো গ্রাহক, বিল, পেমেন্ট বা sync backend যুক্ত হয়নি।")
                        Text("পরবর্তী ধাপ: Room database, login/roles এবং customer/property module.")
                    }
                }
                Text("Connection: Offline-ready shell")
                Text("Currency: BDT")
                Text("Language: বাংলা / English")
                Button(onClick = { /* Feature navigation will be added in the next phase. */ }) {
                    Text("শুরু করুন")
                }
            }
        }
    }
}
