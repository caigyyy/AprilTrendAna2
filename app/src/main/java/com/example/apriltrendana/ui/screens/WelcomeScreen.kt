package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apriltrendana.ui.components.TrendAnaLogoRow
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme

@Composable
fun WelcomeScreen(
    onLogIn: () -> Unit,
    onSignUp: () -> Unit,
    onGuest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        TrendAnaLogoRow(modifier = Modifier.padding(top = 32.dp))
        Spacer(modifier = Modifier.weight(1f))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(
                onClick = onLogIn,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Log In")
            }
            Button(
                onClick = onSignUp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Sign Up")
            }
            OutlinedButton(
                onClick = onGuest,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                ),
            ) {
                Text("Continue as Guest")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomePreview() {
    AprilTrendAnaTheme {
        WelcomeScreen(onLogIn = {}, onSignUp = {}, onGuest = {})
    }
}
