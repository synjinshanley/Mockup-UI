package edu.gvsu.cis.mockupui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.gvsu.cis.mockupui.ui.theme.MockupUITheme

@Composable
fun MockUI(modifier: Modifier = Modifier) {
    val userName: TextFieldState = rememberTextFieldState()
    val password: TextFieldState = rememberTextFieldState()
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier
        .fillMaxSize()) {
        Text("Welcome", modifier = Modifier, fontWeight = FontWeight.Bold)
        OutlinedTextField(state = userName, label = {
            Text("User name")
        })
        OutlinedSecureTextField(state = password, label = {
            Text("Password")
        })
        Row(horizontalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxWidth(0.65f)) {
            Button(onClick = {}) {
                Text(text = "Signin")
            }
            Button(onClick = {}) {
                Text(text = "Signup")
            }
        }

        Spacer(modifier = modifier.weight(1f))
        Text("Designed by Synjin", modifier = modifier.padding(bottom = 1.dp))


    }
}

@Preview(showBackground = true)
@Composable
fun MockUIPreview() {
    MockupUITheme() {
        MockUI()
    }
}