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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(onBack: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var birthYear by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TextButton(onClick = onBack) { Text("Quay lại") }
        Text("Hồ sơ của tôi", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = name,
            onValueChange = { name = it; message = "" },
            label = { Text("Tên hiển thị") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("nameInput"),
        )
        OutlinedTextField(
            value = birthYear,
            onValueChange = { birthYear = it; message = "" },
            label = { Text("Năm sinh") },
            singleLine = true,
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().testTag("yearInput"),
        )
        Button(
            onClick = {
                message = when {
                    !ProfileRules.isValidName(name) -> "Tên không hợp lệ"
                    !ProfileRules.isValidBirthYear(birthYear, CURRENT_YEAR) -> "Bạn phải đủ 13 tuổi"
                    else -> "Đã lưu hồ sơ"
                }
            },
            modifier = Modifier.testTag("saveProfile"),
        ) {
            Text("Lưu")
        }
        Text(message, modifier = Modifier.testTag("profileMessage"))
    }
}

private const val CURRENT_YEAR = 2026
