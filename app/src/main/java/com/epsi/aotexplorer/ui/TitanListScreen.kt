package com.epsi.aotexplorer.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.epsi.aotexplorer.model.UiState
import com.epsi.aotexplorer.ui.components.ErrorView
import com.epsi.aotexplorer.ui.components.LoadingView
import com.epsi.aotexplorer.ui.components.TitanCard
import com.epsi.aotexplorer.viewmodel.TitanViewModel

@Composable
fun TitanListScreen(
    viewModel: TitanViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Les 9 Titans",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 4.dp)
        )

        when (val state = uiState) {
            is UiState.Loading -> LoadingView()
            is UiState.Error -> ErrorView(
                message = state.message,
                onRetry = viewModel::load
            )
            is UiState.Success -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(state.data, key = { it.id }) { titan ->
                    TitanCard(titan = titan)
                }
            }
        }
    }
}
