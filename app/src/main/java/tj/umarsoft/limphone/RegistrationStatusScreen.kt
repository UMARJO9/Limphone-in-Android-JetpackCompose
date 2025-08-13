package tj.umarsoft.limphone

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun RegistrationStatusScreen(viewModel: LinphoneViewModel) {
    val status by viewModel.registrationStatus.collectAsState()

    var username by remember { mutableStateOf("1014") }
    var password by remember { mutableStateOf("1014") }
    var domain by remember { mutableStateOf("192.168.43.47") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("SIP Status: $status")

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Username") })
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        OutlinedTextField(value = domain, onValueChange = { domain = it }, label = { Text("ip") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = { viewModel.registerAsterisk(username, password, domain) }) {
            Text("Register")
        }

        Spacer(Modifier.height(16.dp))

        Button(onClick = { viewModel.makeCall("sip:1011@$domain") }) {
            Text("Call")
        }
    }
}