package com.example.lab1.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lab1.ViewModels.AnimalViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.Cards.AnimalCard
import com.example.lab1.Cards.JewelCard
import com.example.lab1.Cards.RoomCard
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Customer
import com.example.lab1.Model.Jewel
import com.example.lab1.Model.Order
import com.example.lab1.Model.RoomModel
import com.example.lab1.R
import com.example.lab1.Repositories.AnimalRepository
import com.example.lab1.Repositories.AppRepository
import com.example.lab1.util.toEntity

@Composable
fun AnimalScreen(
    modifier: Modifier,
    viewModel: AnimalViewModel = viewModel(),
    repository: AnimalRepository,
    onGreetingPageClick: () -> Unit
){

    var isCreatingAnimal by remember { mutableStateOf(false) }
    var editingAnimal by remember { mutableStateOf<AnimalModel?>(null) }
    val dataList by viewModel.appLiveList.observeAsState(emptyList())
    val allCages = dataList.filterIsInstance<CageModel>()
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LaunchedEffect(Unit) {
                viewModel.addAllLocalData()
                viewModel.getAllData()
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.background),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(
                    items = dataList, key = { item ->
                        "${item::class}${item.id}"
                    }) { item ->
                    when (item) {
                        is AnimalModel -> AnimalCard(
                            animal = item,
                            onDeleteClick =
                                { viewModel.deleteAnimal(item) },
                            onUpdateClick = { editingAnimal = item })

                        is CageModel -> {}
                        is RoomModel -> RoomCard(
                            room = item,
                            cages = allCages.filter { it.room.id == item.id })
                        is Jewel -> JewelCard(modifier,item)
                        is Customer -> {}
                        is Order -> {}
                    }
                }
            }
        }
        FloatingActionButton(
            onClick = { isCreatingAnimal = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.create),
                contentDescription = "Додати",
                tint = MaterialTheme.colorScheme.primary
            )
        }
        FloatingActionButton(
            onClick = {android.util.Log.d("LAB1_DEBUG", "FAB clicked")
                viewModel.loadAllDataFromApiToDb()
            },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.api),
                contentDescription = "Додати",
                tint = MaterialTheme.colorScheme.primary
            )
        }
        if (isCreatingAnimal || editingAnimal != null) {
            CreateRedactWindow(
                initialAnimal = editingAnimal,
                availableCages = allCages,
                onDismiss = {
                    isCreatingAnimal = false
                    editingAnimal = null
                },
                onSave = { savedAnimal ->
                    if (editingAnimal != null) {
                        viewModel.updateAnimal(savedAnimal)
                    } else {
                        viewModel.addAnimals(listOf(savedAnimal))
                    }
                    isCreatingAnimal = false
                    editingAnimal = null
                }
            )
        }
    }
}