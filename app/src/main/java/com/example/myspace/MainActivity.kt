package com.example.myspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    // 记录当前的页面索引：0-Home, 1-What I Can Do, 2-Contact
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Space", fontSize = 20.sp) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFF3EDF7)) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = { Text("Home") },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = { Text("What I Can Do") },
                    icon = { Icon(Icons.Default.Info, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    label = { Text("Contact") },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) }
                )
            }
        }
    ) { innerPadding ->
        // 内容区域
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            when (selectedTab) {
                0 -> HomeScreen { selectedTab = 1 }
                1 -> CapabilityScreen { selectedTab = 2 }
                2 -> ContactScreen { selectedTab = 0 }
            }
        }
    }
}

// --- 页面 1: Home ---
@Composable
fun HomeScreen(onNext: () -> Unit) {
    Text("👋 Hi, I'm Alex", fontSize = 28.sp, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))
    Text("This is my personal space.\nHere you can know who I am.", fontSize = 16.sp)
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = onNext,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4))
    ) {
        Text("What can I do for you?", color = Color.White)
    }
}

// --- 页面 2: What I Can Do ---
@Composable
fun CapabilityScreen(onNext: () -> Unit) {
    Text("🛠️ What I Can Do", fontSize = 28.sp, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))
    Text("I can help with:", fontSize = 16.sp)
    Text("• Drawing", fontSize = 16.sp)
    Text("• Coding", fontSize = 16.sp)
    Text("• Math", fontSize = 16.sp)
    Text("• English", fontSize = 16.sp)
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = onNext,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4))
    ) {
        Text("Contact Me", color = Color.White)
    }
}

// --- 页面 3: Contact ---
@Composable
fun ContactScreen(onNext: () -> Unit) {
    Text("📬 Contact Me", fontSize = 28.sp, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(16.dp))
    Text("Email: alex@email.com", fontSize = 16.sp)
    Text("Phone: 123-456-7890", fontSize = 16.sp)
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = onNext,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4))
    ) {
        Text("Back to Home", color = Color.White)
    }
}