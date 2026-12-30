package com.demo.voucher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(email: String, cartCount: Int, onCart: () -> Unit, onProfile: () -> Unit, onLogout: () -> Unit) {
    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Xin chào, ${email.substringBefore("@")}", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = onCart, modifier = Modifier.testTag("openCart")) { Text("Giỏ hàng ($cartCount)") }
        Button(onClick = onProfile, modifier = Modifier.testTag("openProfile")) { Text("Hồ sơ của tôi") }
        TextButton(onClick = onLogout, modifier = Modifier.testTag("logoutButton")) { Text("Đăng xuất") }
    }
}
