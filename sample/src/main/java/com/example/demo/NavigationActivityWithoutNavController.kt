package com.example.demo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demo.ui.theme.MyApplicationTheme

class NavigationActivityWithoutNavController : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
//                SearchView()
//                ListScreen(
//                    items = List(20) { "Item #$it" },
//                    onItemClick = { selected ->
//                        Toast.makeText(this, "Clicked: $selected", Toast.LENGTH_SHORT).show()
//                    }
//                )
//                LoginScreen { email, password ->
//                    Toast.makeText(
//                        this,
//                        "Email: $email\nPassword: $password",
//                        Toast.LENGTH_SHORT
//                    ).show()
//                }
                DashboardScreen()
            }
        }
    }
}

// ------------------------------------------------------------
// MAIN APP — WITHOUT NAV CONTROLLER
// ------------------------------------------------------------
@Preview
@Composable
fun AppNavigationScreen() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                item(
                    icon = { Icon(destination.icon, destination.label) },
                    label = { Text(destination.label) },
                    selected = currentDestination == destination,
                    onClick = { currentDestination = destination }
                )
            }
        }
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
        ) { inner ->
            Modifier.padding(inner)
            when (currentDestination) {
                AppDestinations.HOME -> HomeScreen()
                AppDestinations.FAVORITES -> FavoritesScreen()
                AppDestinations.PROFILE -> ProfileScreen()
            }
        }
    }
}

@Preview
@Composable
fun SearchView() {
    var searchText by remember { mutableStateOf("") }
    val country = listOf("India", "Pakistan", "America", "Japan", "England")
    val countryList = if (searchText.isEmpty()) country else country.filter { it.contains(searchText) }
    Scaffold { inner ->
        Column(modifier = Modifier.padding(inner)) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                label = { Text("Search") },
                value = searchText,
                onValueChange = { searchText = it })
            LazyColumn {
                items(countryList) {
                    Text(it, modifier = Modifier.padding(12.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun GreetingScreen() {
    var name by remember { mutableStateOf("") }
    var greeting by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = greeting.ifEmpty { "Enter your name below" },
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(24.dp))

            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your name") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { greeting = "Hello, $name!" }) {
                Text("Say Hello")
            }
        }
    }
}


@Composable
fun ListScreen(
    items: List<String>,
    onItemClick: (String) -> Unit
) {
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(items) { item ->
                ListItemRow(
                    text = item,
                    onClick = { onItemClick(item) }
                )
                Divider()
            }
        }
    }
}

@Composable
fun ListItemRow(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
fun LoginScreen(
    onLoginClick: (email: String, password: String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val isValid = email.isNotBlank() && password.isNotBlank()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { onLoginClick(email, password) },
                enabled = isValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    
    // Success callback
    val onSuccess: io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess = 
        io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadSuccess { message ->
            // Optional: Show success toast for debugging
            // Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    
    // Error callback
    val onError: io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError = 
        io.github.sumitkdm8.datavisualization.callbacks.OnChartLoadError { error ->
            Toast.makeText(
                context,
                "Error: ${error.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    
    // Use the VizLib DashboardScreen with sample data
    io.github.sumitkdm8.datavisualization.dashboard.DashboardScreen(
        dashboardData = SampleDataProvider.getDashboardData(),
        onSuccess = onSuccess,
        onError = onError
    )
}




