package com.example.contactinfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = Color.White) {
                    ContactInfoApp()
                }
            }
        }
    }
}

@Composable
fun ContactInfoApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contact Information",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 30.dp)
        )
        ContactForm()
    }
}

@Composable
fun ContactForm() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var zipCode by remember { mutableStateOf("") }

    var isNameValid by remember { mutableStateOf(true) }
    var isEmailValid by remember { mutableStateOf(true) }
    var isPhoneValid by remember { mutableStateOf(true) }
    var isZipValid by remember { mutableStateOf(true) }

    var submittedInfo by remember { mutableStateOf("") }

    val accentColor = Color(0xFF6200EE)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        NameField(name, isNameValid, accentColor) {
            name = it
            isNameValid = it.length >= 3
        }

        EmailField(email, isEmailValid, accentColor) {
            email = it
            isEmailValid = validateEmail(it)
        }

        PhoneField(phone, isPhoneValid, accentColor) {
            phone = it
            isPhoneValid = validatePhone(it)
        }

        ZipCodeField(zipCode, isZipValid, accentColor) {
            zipCode = it
            isZipValid = validateZip(it)
        }

        val isFormValid =
            isNameValid && isEmailValid && isPhoneValid && isZipValid &&
                    name.isNotBlank() && email.isNotBlank() &&
                    phone.isNotBlank() && zipCode.isNotBlank()

        Button(
            onClick = {
                submittedInfo = "Name: $name\nEmail: $email\nPhone: $phone\nZIP: $zipCode"
            },
            enabled = isFormValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = accentColor,
                disabledContainerColor = Color.LightGray
            )
        ) {
            Text("Submit", fontSize = 18.sp, color = Color.White)
        }

        if (submittedInfo.isNotEmpty()) {
            Text(
                text = submittedInfo,
                color = Color.Black,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun NameField(name: String, valid: Boolean, accent: Color, onValueChange: (String) -> Unit) {
    Column {
        OutlinedTextField(
            value = name,
            onValueChange = onValueChange,
            label = { Text("Full Name") },
            isError = !valid,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = accent,
                focusedLabelColor = accent
            )
        )
        if (!valid && name.isNotEmpty()) {
            Text("Name must be at least 3 characters", color = Color.Red, fontSize = 12.sp)
        }
    }
}

@Composable
fun EmailField(email: String, valid: Boolean, accent: Color, onValueChange: (String) -> Unit) {
    Column {
        OutlinedTextField(
            value = email,
            onValueChange = onValueChange,
            label = { Text("Email Address") },
            isError = !valid,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = accent,
                focusedLabelColor = accent
            )
        )
        if (!valid && email.isNotEmpty()) {
            Text("Invalid email format", color = Color.Red, fontSize = 12.sp)
        }
    }
}

@Composable
fun PhoneField(phone: String, valid: Boolean, accent: Color, onValueChange: (String) -> Unit) {
    Column {
        OutlinedTextField(
            value = phone,
            onValueChange = onValueChange,
            label = { Text("Phone Number") },
            isError = !valid,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = accent,
                focusedLabelColor = accent
            )
        )
        if (!valid && phone.isNotEmpty()) {
            Text("Invalid phone number (10 digits)", color = Color.Red, fontSize = 12.sp)
        }
    }
}

@Composable
fun ZipCodeField(zip: String, valid: Boolean, accent: Color, onValueChange: (String) -> Unit) {
    Column {
        OutlinedTextField(
            value = zip,
            onValueChange = onValueChange,
            label = { Text("ZIP Code") },
            isError = !valid,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = accent,
                focusedLabelColor = accent
            )
        )
        if (!valid && zip.isNotEmpty()) {
            Text("Invalid ZIP code (5 digits)", color = Color.Red, fontSize = 12.sp)
        }
    }
}

// --- Validation Functions ---
fun validateEmail(email: String): Boolean {
    val regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$".toRegex()
    return email.matches(regex)
}

fun validatePhone(phone: String): Boolean {
    val regex = "^[0-9]{10}$".toRegex()
    return phone.matches(regex)
}

fun validateZip(zip: String): Boolean {
    val regex = "^[0-9]{5}$".toRegex()
    return zip.matches(regex)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewContactInfoApp() {
    ContactInfoApp()
}
