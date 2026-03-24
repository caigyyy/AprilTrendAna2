package com.example.apriltrendana.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.apriltrendana.navigation.TrendAnaRoutes

enum class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    Home(TrendAnaRoutes.HOME_GRAPH, "Home", Icons.Default.Home),
    History(TrendAnaRoutes.HISTORY, "History", Icons.Default.History),
    Settings(TrendAnaRoutes.SETTINGS, "Settings", Icons.Default.Settings),
    Profile(TrendAnaRoutes.PROFILE, "Profile", Icons.Default.Person),
}

@Composable
fun TrendAnaBottomBar(
    selected: BottomTab,
    onSelect: (BottomTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier = modifier) {
        BottomTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selected,
                onClick = { onSelect(tab) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
                alwaysShowLabel = true,
            )
        }
    }
}
