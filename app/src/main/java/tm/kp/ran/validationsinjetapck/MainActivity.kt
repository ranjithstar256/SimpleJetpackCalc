package tm.kp.ran.validationsinjetapck

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ValidationsInJetapckTheme {
                SignUpScreen(){
                    name, email, phone ->
                    // all data valid, do something with it

                }
        /*        var name by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }

                var passw by remember { mutableStateOf("") }
                var cmpw by remember { mutableStateOf("") }

                var emailvalidate by remember { mutableStateOf(false) }
                var namevalidate by remember { mutableStateOf(false) }

                var passwvalidate by remember { mutableStateOf(false) }


                Column(
                    Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = CenterHorizontally
                ) {
                    *//*OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                        },
                        isError = namevalidate
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                        },
                        isError = emailvalidate
                    )*//*
                    OutlinedTextField(
                        value = passw,
                        onValueChange = {
                            passw = it
                        },
                        isError = passwvalidate
                    )
                    OutlinedTextField(
                        value = cmpw,
                        onValueChange = {
                            cmpw = it
                        },
                        isError = passwvalidate
                    )

                    Text(name)

                    Button(onClick = {

                        passwvalidate = passw != cmpw



                    }) {
                        Text("Submit")
                    }


                    emailvalidate = !Patterns.EMAIL_ADDRESS.matcher(email).matches()
                    if (emailvalidate){
                        // email is not valid
                    } else
                    {
                        // email is valid
                    }

                }*/
            }
        }
    }





    @Composable
    fun SignUpScreen(
        modifier: Modifier = Modifier,
        onValidSubmit: (name: String, email: String, phone: String) -> Unit
    ) {
        val focus = LocalFocusManager.current

        var name by rememberSaveable { mutableStateOf("") }
        var email by rememberSaveable { mutableStateOf("") }
        var phone by rememberSaveable { mutableStateOf("") }
        var password by rememberSaveable { mutableStateOf("") }
        var confirm by rememberSaveable { mutableStateOf("") }

        // --- validations ---
        val nameOk = name.trim().length >= 2 && name.any { it.isLetter() }

        val emailOk = EMAIL_REGEX.matches(email.trim())
        // India-style 10 digits (adjust if you want country codes)
        val phoneOk = PHONE_REGEX.matches(phone.trim())
        // Basic: 8+ chars, at least 1 letter & 1 digit
        val pwOk = password.length >= 8 && password.any { it.isDigit() } && password.any { it.isLetter() }

        val confirmOk = confirm == password && confirm.isNotEmpty()

        val allValid = nameOk && emailOk && phoneOk && pwOk && confirmOk

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full name") },
                isError = name.isNotEmpty() && !nameOk,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(onNext = { /* go to next */ })
            )
            if (name.isNotEmpty() && !nameOk) {
                Assistive("Name must be 2+ letters")
            }

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                isError = email.isNotEmpty() && !emailOk,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )
            if (email.isNotEmpty() && !emailOk) {
                Assistive("Enter a valid email")
            }

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it.filter { ch -> ch.isDigit() }.take(10) },
                label = { Text("Phone (10 digits)") },
                isError = phone.isNotEmpty() && !phoneOk,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                )
            )
            if (phone.isNotEmpty() && !phoneOk) {
                Assistive("Enter 10 digit number")
            }

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                isError = password.isNotEmpty() && !pwOk,
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                )
            )
            if (password.isNotEmpty() && !pwOk) {
                Assistive("Min 8 chars with letters & digits")
            }

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = confirm,
                onValueChange = { confirm = it },
                label = { Text("Confirm password") },
                isError = confirm.isNotEmpty() && !confirmOk,
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { focus.clearFocus() })
            )
            if (confirm.isNotEmpty() && !confirmOk) {
                Assistive("Passwords must match")
            }

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = {
                    focus.clearFocus()
                    if (allValid) onValidSubmit(name.trim(), email.trim(), phone.trim())
                },
                enabled = allValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create account")
            }
        }
    }

    @Composable
    private fun Assistive(text: String) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error
        )
    }

    // Simple regexes. Keep them strict enough but not painful.
    private val EMAIL_REGEX =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-g]+\\.[A-Za-z]{2,}\$")

    private val PHONE_REGEX =
        Regex("^\\d{10}\$") // adjust if you want country code logic
}
