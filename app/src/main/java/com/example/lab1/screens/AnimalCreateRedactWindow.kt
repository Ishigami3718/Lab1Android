package com.example.lab1.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.AnimalType
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.RoomModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRedactWindow(
    initialAnimal: AnimalModel? = null,
    availableCages: List<CageModel>,
    onDismiss: () -> Unit,
    onSave: (AnimalModel) -> Unit
) {
    val isEditing = initialAnimal != null

    val availableRooms: List<RoomModel> = remember(availableCages) {
        availableCages
            .map { it.room }
            .distinctBy { it.id }
            .sortedBy { it.number }
    }

    var name by remember(initialAnimal) {
        mutableStateOf(initialAnimal?.name.orEmpty())
    }
    var breed by remember(initialAnimal) {
        mutableStateOf(initialAnimal?.breed.orEmpty())
    }
    var selectedType by remember(initialAnimal) {
        mutableStateOf(initialAnimal?.animalType ?: AnimalType.Cat)
    }

    var selectedRoom by remember(initialAnimal, availableRooms) {
        mutableStateOf(initialAnimal?.cage?.room ?: availableRooms.firstOrNull())
    }

    val cagesInSelectedRoom: List<CageModel> = remember(availableCages, selectedRoom) {
        val roomId = selectedRoom?.id ?: return@remember emptyList()
        availableCages
            .filter { it.room.id == roomId }
            .sortedBy { it.number }
    }

    var selectedCage by remember(initialAnimal, cagesInSelectedRoom) {
        mutableStateOf(
            cagesInSelectedRoom.firstOrNull { it.id == initialAnimal?.cage?.id }
                ?: cagesInSelectedRoom.firstOrNull()
        )
    }

    var roomExpanded by remember { mutableStateOf(false) }
    var cageExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = if (isEditing) "Редагувати тварину" else "Нова тварина")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ім'я") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = breed,
                    onValueChange = { breed = it },
                    label = { Text("Порода") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AnimalType.entries.forEach { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type.label) }
                        )
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = roomExpanded,
                    onExpandedChange = { roomExpanded = it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedRoom?.let { "Кімната #${it.number}" } ?: "Немає кімнат",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Кімната") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = roomExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = roomExpanded,
                        onDismissRequest = { roomExpanded = false }
                    ) {
                        availableRooms.forEach { room ->
                            DropdownMenuItem(
                                text = { Text("Кімната #${room.number}") },
                                onClick = {
                                    selectedRoom = room
                                    val firstCageInRoom = availableCages
                                        .filter { it.room.id == room.id }
                                        .minByOrNull { it.number }
                                    selectedCage = firstCageInRoom
                                    roomExpanded = false
                                }
                            )
                        }
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = cageExpanded && cagesInSelectedRoom.isNotEmpty(),
                    onExpandedChange = {
                        if (cagesInSelectedRoom.isNotEmpty()) cageExpanded = it
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedCage?.let { "Клітка #${it.number}" } ?: "Немає кліток",
                        onValueChange = {},
                        readOnly = true,
                        enabled = cagesInSelectedRoom.isNotEmpty(),
                        label = { Text("Клітка") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = cageExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = cageExpanded,
                        onDismissRequest = { cageExpanded = false }
                    ) {
                        cagesInSelectedRoom.forEach { cage ->
                            DropdownMenuItem(
                                text = { Text("Клітка #${cage.number}") },
                                onClick = {
                                    selectedCage = cage
                                    cageExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val cageToUse = selectedCage ?: return@TextButton
                    val cleanName = name.trim()
                    val cleanBreed = breed.trim()
                    if (cleanName.isEmpty() || cleanBreed.isEmpty()) return@TextButton

                    val updatedHistory = buildList {
                        addAll(initialAnimal?.previousCages.orEmpty())
                        if (isEditing && initialAnimal.cage.id != cageToUse.id) {
                            if (none { it.id == initialAnimal.cage.id }) {
                                add(initialAnimal.cage)
                            }
                        }
                    }

                    onSave(
                        AnimalModel(
                            id = initialAnimal?.id ?: 0,
                            name = cleanName,
                            breed = cleanBreed,
                            animalType = selectedType,
                            cage = cageToUse,
                            previousCages = updatedHistory.ifEmpty { null }
                        )
                    )
                }
            ) {
                Text("Зберегти")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    )
}