package com.fixwale.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.fixwale.app.navigation.Routes
import com.fixwale.app.auth.Auth
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.ktx.Firebase
import com.google.firebase.auth.ktx.auth
import java.util.concurrent.TimeUnit

@Composable
fun LoginScreen(nav: NavHostController) {
    var phone by remember { mutableStateOf(TextFieldValue("")) }
    var codeSentId by remember { mutableStateOf<String?>(null) }
    var otp by remember { mutableStateOf(TextFieldValue("")) }
    var info by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("FixWale Login", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone (+91...) or leave blank for Google") })
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                override fun onVerificationCompleted(cred) { Firebase.auth.signInWithCredential(cred).addOnSuccessListener { nav.navigate(Routes.ONBOARD) } }
                override fun onVerificationFailed(e) { info = e.message ?: "Failed" }
                override fun onCodeSent(verificationId: String, token: PhoneAuthProvider.ForceResendingToken) { codeSentId = verificationId; info = "OTP sent" }
            }
            val options = PhoneAuthOptions.newBuilder(Auth.auth)
                .setPhoneNumber(phone.text)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(null)
                .setCallbacks(callbacks)
                .build()
            PhoneAuthProvider.verifyPhoneNumber(options)
        }) { Text("Send OTP") }
        if (codeSentId != null) {
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = otp, onValueChange = { otp = it }, label = { Text("Enter OTP") })
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                val cred = PhoneAuthProvider.getCredential(codeSentId!!, otp.text)
                Firebase.auth.signInWithCredential(cred).addOnSuccessListener { nav.navigate(Routes.ONBOARD) }
            }) { Text("Verify & Continue") }
        }
        Spacer(Modifier.height(8.dp))
        Text(info)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { /* Optional: Google Sign-In later */ nav.navigate(Routes.ONBOARD) }) { Text("Continue without OTP (debug)") }
    }
}

@Composable
fun OnboardingScreen(nav: NavHostController) {
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var pincode by remember { mutableStateOf(TextFieldValue("")) }
    var isProvider by remember { mutableStateOf(false) }
    Column(Modifier.padding(16.dp)) {
        Text("Onboarding", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = pincode, onValueChange = { pincode = it }, label = { Text("Pin Code") })
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = isProvider, onCheckedChange = { isProvider = it })
            Text("I am a service provider")
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = { nav.navigate(Routes.HOME) }) { Text("Finish") }
    }
}

