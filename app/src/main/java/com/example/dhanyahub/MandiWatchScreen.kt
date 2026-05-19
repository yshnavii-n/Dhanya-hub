package com.example.dhanyahub

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun MandiWatchScreen() {
    val prices = listOf(
        MandiPrice("Davangere", "Navane", 4500.0, "Up", 4600.0, 4200.0),
        MandiPrice("Bengaluru", "Sajje", 3800.0, "Down", 4000.0, 3700.0),
        MandiPrice("Mysuru", "Baragu", 5200.0, "Up", 5300.0, 4900.0),
        MandiPrice("Hubballi", "Navane", 4400.0, "Down", 4550.0, 4300.0)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(id = R.string.mandi_watch),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(prices) { price ->
                MandiPriceCard(price)
            }
        }
    }
}

@Composable
fun MandiPriceCard(price: MandiPrice) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = price.city, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                Text(text = price.millet, style = MaterialTheme.typography.bodyMedium)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "₹${price.currentPrice}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (price.trend == "Up") Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = if (price.trend == "Up") Color.Green else Color.Red
                    )
                    Text(
                        text = stringResource(id = R.string.trend),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Text(
                    text = "${stringResource(id = R.string.high)}: ₹${price.high7Days} | ${stringResource(id = R.string.low)}: ₹${price.low7Days}",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
