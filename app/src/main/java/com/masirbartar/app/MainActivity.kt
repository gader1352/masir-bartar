
package com.masirbartar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102A43)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MasirBartarApp()
            }
        }
    }
}

@Composable
fun MasirBartarApp() {
    var registerMode by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("دهم") }
    var field by remember { mutableStateOf("تجربی") }
    var message by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("مسیر برتر", color = Color.White, fontSize = 32.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "سامانه مشاوره و برنامه‌ریزی تحصیلی",
                color = Color.White
            )
            Spacer(Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        if (registerMode) "درخواست عضویت" else "ورود به حساب کاربری",
                        color = Navy,
                        fontSize = 22.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    if (registerMode) {
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            label = { Text("نام و نام خانوادگی") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = phone,
                            onValueChange = { phone = it },
                            label = { Text("شماره موبایل (اجباری)") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))
                        Text("پایه تحصیلی", color = Navy)

                        ChoiceRow(
                            options = listOf("دهم", "یازدهم", "دوازدهم"),
                            selected = grade,
                            onSelect = { grade = it }
                        )

                        Spacer(Modifier.height(8.dp))
                        Text("رشته تحصیلی", color = Navy)

                        ChoiceRow(
                            options = listOf("ریاضی", "تجربی", "انسانی"),
                            selected = field,
                            onSelect = { field = it }
                        )
                    }

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("نام کاربری") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("رمز عبور") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = {
                            message = if (registerMode) {
                                if (fullName.isBlank() ||
                                    phone.isBlank() ||
                                    username.isBlank() ||
                                    password.isBlank()
                                ) {
                                    "لطفاً همه اطلاعات را تکمیل کنید."
                                } else {
                                    "فرم آماده است؛ اتصال سامانه ثبت‌نام در مرحله بعد انجام می‌شود."
                                }
                            } else {
                                "سامانه ورود در مرحله بعد فعال می‌شود."
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Navy
                        )
                    ) {
                        Text(if (registerMode) "ثبت درخواست عضویت" else "ورود")
                    }

                    TextButton(
                        onClick = {
                            registerMode = !registerMode
                            message = ""
                        }
                    ) {
                        Text(
                            if (registerMode) "بازگشت به صفحه ورود"
                            else "درخواست عضویت جدید",
                            color = Navy
                        )
                    }

                    if (message.isNotBlank()) {
                        Text(
                            message,
                            color = Navy,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(22.dp))
            Text("مدیریت سامانه: استاد رفیعی", color = Color.White)
        }
    }
}

@Composable
fun ChoiceRow(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == option,
                    onClick = { onSelect(option) }
                )
                Text(option, fontSize = 12.sp)
            }
        }
    }
}
