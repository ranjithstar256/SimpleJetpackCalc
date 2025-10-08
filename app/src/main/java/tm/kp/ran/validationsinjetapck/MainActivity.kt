package tm.kp.ran.validationsinjetapck

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import tm.kp.ran.validationsinjetapck.ui.theme.ValidationsInJetapckTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ValidationsInJetapckTheme {
                CalculatorScreen()
            }
        }
    }
}






@Composable
fun CalculatorScreen() {
    var numberA by remember { mutableStateOf("") }
    var numberB by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf<String?>(null) }
    var result by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Display
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "${numberA} ${operator ?: ""} ${numberB}",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = result ?: "",
                fontSize = 22.sp,
                color = Color.Gray
            )
        }

        // Number pad + operators
        val buttons = listOf(
            listOf("7", "8", "9", "+"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "*"),
            listOf("0", "C", "=", "/")
        )

        Column {
            buttons.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    row.forEach { label ->
                        CalcButton(
                            label = label,
                            modifier = Modifier
                                .weight(1f)
                                .padding(4.dp)
                        ) {
                            when (label) {
                                "C" -> {
                                    numberA = ""
                                    numberB = ""
                                    operator = null
                                    result = null
                                }
                                "+", "-", "*", "/" -> {
                                    if (numberA.isNotEmpty()) operator = label
                                }
                                "=" -> {
                                    if (numberA.isNotEmpty() && numberB.isNotEmpty() && operator != null) {
                                        val a = numberA.toDouble()
                                        val b = numberB.toDouble()
                                        result = when (operator) {
                                            "+" -> (a + b).toString()
                                            "-" -> (a - b).toString()
                                            "*" -> (a * b).toString()
                                            "/" -> if (b != 0.0) (a / b).toString() else "Error"
                                            else -> ""
                                        }
                                    }
                                }
                                else -> {
                                    if (operator == null) numberA += label
                                    else numberB += label
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalcButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(1f)
            .background(Color.Yellow, RoundedCornerShape(8.dp))
            .clickable { onClick() }
    ) {
        Text(
            text = label,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}