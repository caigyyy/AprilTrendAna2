package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme
import com.example.apriltrendana.viewmodel.AuthSignUpViewModel

@Composable
fun SignUpScreen(
    viewModel: AuthSignUpViewModel,
    onClose: () -> Unit,
    onGoLogin: () -> Unit,
    onSuccess: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        IconButton(onClick = onClose) {
            Icon(Icons.Default.Close, contentDescription = "Close")
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Create your account", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(
                value = ui.firstName,
                onValueChange = viewModel::onFirstName,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("First Name") },
                singleLine = true,
                isError = ui.firstNameError != null,
                supportingText = { ui.firstNameError?.let { Text(it) } },
            )
            OutlinedTextField(
                value = ui.lastName,
                onValueChange = viewModel::onLastName,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Last Name") },
                singleLine = true,
                isError = ui.lastNameError != null,
                supportingText = { ui.lastNameError?.let { Text(it) } },
            )
            OutlinedTextField(
                value = ui.dateOfBirth,
                onValueChange = viewModel::onDob,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Date of Birth") },
                singleLine = true,
                placeholder = { Text("e.g. 1995-04-12") },
                isError = ui.dobError != null,
                supportingText = { ui.dobError?.let { Text(it) } },
            )
            OutlinedTextField(
                value = ui.email,
                onValueChange = viewModel::onEmail,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = ui.emailError != null,
                supportingText = { ui.emailError?.let { Text(it) } },
            )
            OutlinedTextField(
                value = ui.password,
                onValueChange = viewModel::onPassword,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = ui.passwordError != null,
                supportingText = { ui.passwordError?.let { Text(it) } },
            )
            ui.formError?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { viewModel.submit(onSuccess) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !ui.isLoading,
            ) {
                if (ui.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.dp,
                    )
                } else {
                    Text("Sign Up")
                }
            }
            TextButton(onClick = onGoLogin, modifier = Modifier.fillMaxWidth()) {
                Text("Already have an account? Login")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpPreview() {
    AprilTrendAnaTheme {
        Text("Preview uses runtime ViewModel")
    }
}
