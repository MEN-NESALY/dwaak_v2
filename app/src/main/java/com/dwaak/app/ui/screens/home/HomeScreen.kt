package com.dwaak.app.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import com.dwaak.app.ui.components.DrugCard
import com.dwaak.app.ui.components.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onDrugClick: (String) -> Unit,
    onScanClick: () -> Unit,
    onPrescriptionsClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val drugs by viewModel.drugs.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("دواك 👋", fontWeight = FontWeight.Bold)
                        Text(
                            "مساعدك الطبي الذكي",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ExtendedFloatingActionButton(
                    onClick = onPrescriptionsClick,
                    icon = { Icon(Icons.Default.Description, null) },
                    text = { Text("الوصفات") }
                )
                ExtendedFloatingActionButton(
                    onClick = onScanClick,
                    icon = { Icon(Icons.Default.CameraAlt, null) },
                    text = { Text("سكانر") },
                    containerColor = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            SearchBar(
                query = searchQuery,
                onQueryChange = viewModel::onSearchQueryChanged
            )

            if (drugs.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("ما لقينا حتى دواء 🔍")
                }
            } else {
                LazyColumn {
                    items(drugs) { drug ->
                        DrugCard(
                            drug = drug,
                            onClick = { onDrugClick(drug.barcode) }
                        )
                    }
                }
            }
        }
    }
}
