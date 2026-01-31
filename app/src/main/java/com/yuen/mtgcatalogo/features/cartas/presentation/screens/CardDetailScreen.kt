package com.yuen.mtgcatalogo.features.cartas.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.yuen.mtgcatalogo.features.cartas.domain.entities.Card

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardDetailScreen(
    card: Card?,
    onBack: () -> Unit,
    onSaveToCollection: (Card) -> Unit
) {
    val darkBg = Color(0xFF1A1A2E)
    val cardBg = Color(0xFF16213E)
    val accentColor = Color(0xFFE94560)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(card?.name ?: "Detalle", color = Color.White) },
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
        if (card == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Carta no encontrada", color = Color.Gray)
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Imagen de la carta
            AsyncImage(
                model = card.imageUrl,
                contentDescription = card.name,
                modifier = Modifier
                    .width(260.dp)
                    .height(370.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Botón agregar a colección
            Button(
                onClick = { onSaveToCollection(card) },
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Agregar a Mi Colección", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Info de la carta
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        card.name,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    if (card.manaCost.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow("Costo de Maná", card.manaCost)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    DetailRow("Tipo", card.type)

                    Spacer(modifier = Modifier.height(8.dp))
                    DetailRow("Rareza", card.rarity)

                    if (card.colors.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow("Colores", card.colors.joinToString(", "))
                    }

                    if (card.power.isNotBlank() && card.toughness.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow("Fuerza / Resistencia", "${card.power} / ${card.toughness}")
                    }

                    if (card.setName.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow("Set", card.setName)
                    }

                    if (card.artist.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow("Artista", card.artist)
                    }

                    if (card.text.isNotBlank()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = Color(0xFF333366))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Texto de la carta", color = Color.Gray, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(card.text, color = Color(0xFFCCCCDD), fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 13.sp)
        Text(
            value,
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}