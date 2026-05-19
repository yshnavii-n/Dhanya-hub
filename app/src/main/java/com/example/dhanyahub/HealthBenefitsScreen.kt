package com.example.dhanyahub

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HealthBenefitsScreen() {
    val benefits = listOf(
        HealthBenefit("Navane", "Good for Diabetics", stringResource(id = R.string.health_fact_navane)),
        HealthBenefit("Sajje", "Rich in Iron", "Pearl millet is known for its high iron content, helping prevent anemia and boosting energy."),
        HealthBenefit("Baragu", "Gluten-Free", "Proso millet is naturally gluten-free and easy to digest, perfect for people with gluten sensitivity.")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(id = R.string.health_benefits),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(benefits) { benefit ->
                HealthBenefitCard(benefit)
            }
        }
    }
}

@Composable
fun HealthBenefitCard(benefit: HealthBenefit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = benefit.milletName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = benefit.benefit,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = benefit.fact,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
