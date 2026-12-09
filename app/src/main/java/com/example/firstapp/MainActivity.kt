package com.example.firstapp
import android.R.attr.enabled
import androidx.compose.runtime.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.ui.theme.FirstAppTheme
import java.nio.file.WatchEvent
import kotlin.coroutines.coroutineContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstAppTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val pizzaSizes = listOf("Маленькая", "Средняя", "Большая")
    val paymentMethods = listOf("Картой", "Наличными")
    var clientName by remember { mutableStateOf("") }
    var selectedSize by remember { mutableStateOf("Средняя") }
    var withCheese by remember { mutableStateOf(false) }
    var withMushrooms by remember { mutableStateOf(false) }
    var withBacon by remember { mutableStateOf(false) }
    var withDelivery by remember { mutableStateOf(false) }
    var quantity by remember { mutableStateOf(1f) }
    var selectedPayment by remember { mutableStateOf("Картой") }
    var orderMessage by remember { mutableStateOf("") }
    var pizzaPrice = 0
    if (selectedSize == "Маленькая") pizzaPrice = 400
    if (selectedSize == "Средняя") pizzaPrice = 600
    if (selectedSize == "Большая") pizzaPrice = 800
    if (withCheese) pizzaPrice = pizzaPrice + 100
    if (withMushrooms) pizzaPrice = pizzaPrice + 80
    if (withBacon) pizzaPrice = pizzaPrice + 150
    var totalPrice = pizzaPrice * quantity.toInt()
    if (withDelivery) totalPrice = totalPrice + 200
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Pizza House", fontSize = 28.sp)
        Text("Собери свою пиццу")
        OutlinedTextField(
            value = clientName,
            onValueChange = { clientName = it.filter { !it.isDigit() } },
            label = { Text("Имя клиента") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Размер пиццы", fontSize = 20.sp)
        for (pizzaSize in pizzaSizes) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedSize == pizzaSize,
                    onClick = { selectedSize = pizzaSize }
                )
                Text(pizzaSize)
            }
        }
        Text("Дополнительные ингредиенты", fontSize = 20.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = withCheese, onCheckedChange = { withCheese = it })
            Text("Сыр +100 р.")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = withMushrooms, onCheckedChange = { withMushrooms = it })
            Text("Грибы +80 р.")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = withBacon, onCheckedChange = { withBacon = it })
            Text("Бекон +150 р.")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Доставка +200 р.", fontSize = 20.sp)
            Switch(checked = withDelivery, onCheckedChange = { withDelivery = it })
        }
        Text("Количество: ${quantity.toInt()} шт.", fontSize = 20.sp)
        Slider(
            value = quantity,
            onValueChange = { quantity = it },
            valueRange = 1f..10f,
            steps = 8
        )
        Text("Способ оплаты", fontSize = 20.sp)
        for (paymentMethod in paymentMethods) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedPayment == paymentMethod,
                    onClick = { selectedPayment = paymentMethod }
                )
                Text(paymentMethod)
            }
        }
        Text("Итого: $totalPrice р.", fontSize = 28.sp)
        Button(
            onClick = { orderMessage = "$clientName, заказ оформлен!" },
            enabled = clientName != "",
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Оформить заказ")
        }
        OutlinedButton(
            onClick = {
                clientName = ""
                selectedSize = "Средняя"
                withCheese = false
                withMushrooms = false
                withBacon = false
                withDelivery = false
                quantity = 1f
                selectedPayment = "Картой"
                orderMessage = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сбросить")
        }
        Text(orderMessage)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstAppTheme {
        MainScreen()
    }
}