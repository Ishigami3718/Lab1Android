package com.example.lab1.screens

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lab1.ViewModels.AnimalViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.Cards.AnimalCard
import com.example.lab1.Cards.SpaceCard
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.SpaceModel
import com.example.lab1.Repositories.AnimalRepository

@Composable
fun AnimalScreen(
    modifier: Modifier,
    viewModel: AnimalViewModel = viewModel(),
    repository: AnimalRepository,
    onGreetingPageClick: () -> Unit
){

    viewModel.setAnimalRepository(repository)
    val currentAnimal by viewModel.CurrentAnimal.collectAsStateWithLifecycle()
    val dataList by viewModel.AllData.collectAsStateWithLifecycle()
    Column(
        modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val animal = currentAnimal
        if(animal != null) {
            Text(
                text = "${viewModel.getLabelText()} ${animal.getName()}",
            )
            Image(
                painter = painterResource(animal.getImage()),
                contentDescription = null,
                modifier = Modifier.size(300.dp)

            )
        }
        Button(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp),
            onClick ={ viewModel.changeAnimal()}
        ){
            Text(
                text = "Наступна порода"
            )
        }
        Button(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp),
            onClick = onGreetingPageClick
        ){
            Text(
                text = "Привітання"
            )
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(
                items = dataList, key = { item -> item.id
                }) { item ->
                when (item) {
                    is AnimalModel -> AnimalCard(animal = item)
                    is SpaceModel -> SpaceCard(space = item)
                }
            }
        }
    }

}