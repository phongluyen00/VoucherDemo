package com.demo.voucher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(onLoggedIn: (String) -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val prefs = androidx.compose.ui.platform.LocalContext.current.getSharedPreferences("login", android.content.Context.MODE_PRIVATE)
    var fails by rememberSaveable { mutableIntStateOf(prefs.getInt("fails", 0)) }
    androidx.compose.runtime.LaunchedEffect(fails) { prefs.edit().putInt("fails", fails).apply() }
    val notifyLoggedIn = onLoggedIn
    val onLoggedIn: (String) -> Unit = { prefs.edit().clear().apply(); notifyLoggedIn(it) }
    var message by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Đăng nhập", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = email,
            onValueChange = { email = it; message = "" },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("emailInput"),
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it; message = "" },
            label = { Text("Mật khẩu") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth().testTag("passwordInput"),
        )
        Button(
            enabled = !LoginRules.isLocked(fails),
            onClick = {
                when {
                    !LoginRules.isValidEmail(email) -> message = "Email không hợp lệ"
                    !LoginRules.isValidPassword(password) -> message = "Mật khẩu từ 8 ký tự, có chữ và số"
                    password != DEMO_PASSWORD -> {
                        fails++
                        message = "Sai mật khẩu"
                    }
                    else -> onLoggedIn(email.trim())
                }
            },
            modifier = Modifier.testTag("loginButton"),
        ) {
            Text("Đăng nhập")
        }
        Text(if (LoginRules.isLocked(fails)) "Tài khoản đã bị khoá" else message, modifier = Modifier.testTag("loginMessage"))
    }
}

// Mật khẩu mẫu của app demo, không phải tài khoản thật.
private const val DEMO_PASSWORD = "demo1234"
