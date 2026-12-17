package com.example.bmiapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                BmiScreen()
            }
        }
    }
}

@Composable
fun BmiScreen(
    bmiViewModel: BmiViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Bmi Calculator",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = bmiViewModel.height,
            onValueChange = {
                bmiViewModel.onHeightChange(it)
            },
            label = { Text("Height (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = bmiViewModel.weight,
            onValueChange = {
                bmiViewModel.onWeightChange(it)
            },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Your bmi is ${
                if (bmiViewModel.bmi > 0)
                    "%.2f".format(bmiViewModel.bmi)
                else
                    "-"
            }",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}
