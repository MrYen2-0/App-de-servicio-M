package com.yuen.mtgcatalogo.features.cartas.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCollectionScreen(
    collection: List<Card>,
    onBack: () -> Unit,
    onDelete: (String) -> Unit,
    onUpdateNotes: (String, String) -> Unit
) {
    val darkBg = Color(0xFF1A1A2E)
    val cardBg = Color(0xFF16213E)
    val accentColor = Color(0xFFE94560)

    var editingCardId by remember { mutableStateOf<String?>(null) }
    var editNotes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("⭐ Mi Colección (${collection.size})", color = Color.White)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkBg)
            )
        },
        containerColor = darkBg
    ) { padding ->
        if (collection.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("📦", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "Tu colección está vacía.\nBusca cartas y agrégalas.",
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(collection) { card ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Imagen pequeña
                        AsyncImage(
                            model = card.imageUrl,
                            contentDescription = card.name,
                            modifier = Modifier
                                .width(70.dp)
                                .height(100.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        // Info
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                card.name,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                card.type,
                                color = Color.Gray,
                                fontSize = 12.sp,
                                maxLines = 1
                            )
                            if (card.notes.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    "📝 ${card.notes}",
                                    color = Color(0xFFAABBCC),
                                    fontSize = 12.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            // Editar notas
                            if (editingCardId == card.id) {
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = editNotes,
                                    onValueChange = { editNotes = it },
                                    placeholder = { Text("Escribe una nota...", fontSize = 12.sp) },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = accentColor,
                                        unfocusedBorderColor = Color(0xFF333366),
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        cursorColor = accentColor
                                    ),
                                    singleLine = true
                                )
                                Row {
                                    TextButton(onClick = {
                                        onUpdateNotes(card.id, editNotes)
                                        editingCardId = null
                                    }) {
                                        Text("Guardar", color = accentColor)
                                    }
                                    TextButton(onClick = { editingCardId = null }) {
                                        Text("Cancelar", color = Color.Gray)
                                    }
                                }
                            }
                        }

                        // Botones de acción
                        Column {
                            IconButton(onClick = {
                                editingCardId = card.id
                                editNotes = card.notes
                            }) {
                                Icon(
                                    Icons.Default.Edit,
                                    contentDescription = "Editar notas",
                                    tint = Color(0xFF4FC3F7)
                                )
                            }
                            IconButton(onClick = { onDelete(card.id) }) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = accentColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}