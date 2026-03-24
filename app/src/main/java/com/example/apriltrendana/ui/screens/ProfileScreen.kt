package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onAccountAction: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val session by viewModel.session.collectAsStateWithLifecycle()
    val canEditAccount = session.user != null && !session.isGuest

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium)
        if (session.isGuest) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                Text(
                    "You're browsing as a guest. Account tools unlock when you sign in.",
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(40.dp),
                    )
                }
            }
        }
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Profile Display", style = MaterialTheme.typography.titleMedium)
                val user = session.user
                if (user != null) {
                    Text("${user.firstName} ${user.lastName}")
                    Text(user.email, style = MaterialTheme.typography.bodyMedium)
                    if (user.dateOfBirth.isNotBlank()) {
                        Text("DOB: ${user.dateOfBirth}", style = MaterialTheme.typography.bodySmall)
                    }
                } else {
                    Text("Guest mode", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        Text("Account Actions", style = MaterialTheme.typography.titleMedium)
        OutlinedButton(
            onClick = { onAccountAction("Edit Profile (mock)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = canEditAccount,
        ) {
            Text("Edit Profile")
        }
        OutlinedButton(
            onClick = { onAccountAction("Change Password (mock)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = canEditAccount,
        ) {
            Text("Change Password")
        }
        Button(
            onClick = { onAccountAction("Delete Account (mock)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = canEditAccount,
        ) {
            Text("Delete Account")
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}
