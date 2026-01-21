package com.abzarandisheh.app.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.abzarandisheh.app.LocalAppContainer
import com.abzarandisheh.app.R
import com.abzarandisheh.app.presentation.CarPartsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen() {
    val container = LocalAppContainer.current
    val vm: CarPartsViewModel = viewModel(factory = CarPartsViewModelFactory(container))
    val state by vm.uiState.collectAsStateWithLifecycle()

    val parts = state.filtered
    val count = parts.size
    val min = parts.minOfOrNull { it.priceToman }
    val max = parts.maxOfOrNull { it.priceToman }
    val avg = if (parts.isEmpty()) null else parts.sumOf { it.priceToman } / parts.size

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.price_analytics)) }) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Based on your current list (search filter applies).",
                style = MaterialTheme.typography.bodyMedium,
            )

            StatCard(title = "Items", value = count.toString())
            StatCard(title = "Minimum Price", value = min?.let { formatToman(it) } ?: "—")
            StatCard(title = "Average Price", value = avg?.let { formatToman(it) } ?: "—")
            StatCard(title = "Maximum Price", value = max?.let { formatToman(it) } ?: "—")

            Spacer(Modifier.height(4.dp))
            Text(
                text = "Tip: Use the search on the Catalog tab to analyze a subset (e.g., Brakes).",
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Composable
private fun StatCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

private fun formatToman(value: Long): String {
    return value.toString().reversed().chunked(3).joinToString(",").reversed() + " T"
}