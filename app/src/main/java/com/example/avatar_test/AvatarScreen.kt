package com.example.avatar_test

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.avatar_test.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    // state untuk tiap komponen wajah
    var showEyes by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }
    var showBrows by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63) // pink/magenta header
                )
            )
        },
        containerColor = Color(0xFFFFC0CB) // background pink

    )
    { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Spacer(modifier = Modifier.height(150.dp))
            // ===== Bagian Avatar (tumpukan gambar) =====
            Box(
                modifier = Modifier.size(250.dp),
                contentAlignment = Alignment.Center
            ) {
                // Kepala
                Image(
                    painter = painterResource(id = R.drawable.kepala),
                    contentDescription = "Kepala",
                    modifier = Modifier
                        .scale(2f)
                        .align(Alignment.Center)
                        .zIndex(0f)
                )

                if (showBrows) {
                    Image(
                        painter = painterResource(id = R.drawable.alis),
                        contentDescription = "Alis",
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(0.8f)
                            .offset(y = (-50).dp)
                            .zIndex(1f)
                    )
                }

                if (showEyes) {
                    Image(
                        painter = painterResource(id = R.drawable.mata),
                        contentDescription = "Mata",
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(0.8f)
                            .offset(y = (-10).dp)
                            .zIndex(2f)
                    )
                }

                if (showNose) {
                    Image(
                        painter = painterResource(id = R.drawable.hidung),
                        contentDescription = "Hidung",
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(0.3f)
                            .offset(y = (120).dp)
                            .zIndex(3f)
                    )
                }

                if (showMouth) {
                    Image(
                        painter = painterResource(id = R.drawable.mulut),
                        contentDescription = "Mulut",
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(0.4f)
                            .offset(y = (220).dp)
                            .zIndex(4f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(150.dp))

            // ===== Semua checkbox dalam satu row =====
            Row(
                horizontalArrangement = Arrangement.spacedBy(0.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = showBrows,
                    onCheckedChange = { showBrows = it },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFF9800))
                )
                Text("Brow")

                Checkbox(
                    checked = showEyes,
                    onCheckedChange = { showEyes = it },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFF9800))
                )
                Text("Eye")

                Checkbox(
                    checked = showNose,
                    onCheckedChange = { showNose = it },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFF9800))
                )
                Text("Nose")

                Checkbox(
                    checked = showMouth,
                    onCheckedChange = { showMouth = it },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFF9800))
                )
                Text("Mouth")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AvatarScreenPreview() {
    MaterialTheme {
        AvatarScreen()
    }
}
