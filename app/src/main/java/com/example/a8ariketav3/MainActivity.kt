package com.example.a8ariketav3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.data.Txakurra
import com.example.a8ariketa.data.txakurrakKargatu
import com.example.adibidematerialdesign.ui.theme.AdibideMaterialDesignTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdibideMaterialDesignTheme {
                TxakurrakAPP()
            }
        }
    }
}

@Composable
fun TxakurrakAPP() {
    val context = LocalContext.current
    val txakurrak = remember { txakurrakKargatu(context) }

    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(txakurrak) { txakurra ->
                TxakurraItem(txakurra)
            }
        }
    }
}

@Composable
fun TxakurraItem(txakurra: Txakurra) {
    var zabalduta by remember { mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioHighBouncy,  // errebote handia
                    stiffness = Spring.StiffnessHigh                // gogortasun handia
                )
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            TxakurraIcon(txakurra.irudia)

            TxakurraInformazioa(
                izena = txakurra.izena,
                adina = txakurra.adina,
                deskribapena = txakurra.deskribapena,
                zabalduta = zabalduta,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f)
            )

            IconButton(onClick = { zabalduta = !zabalduta }) {
                Icon(
                    imageVector = if (zabalduta) Icons.Filled.ExpandLess
                    else Icons.Filled.ExpandMore,
                    contentDescription = if (zabalduta) "Itxi" else "Zabaldu"
                )
            }
        }
    }
}

@Composable
fun TxakurraIcon(@DrawableRes irudia: Int) {
    Image(
        painter = painterResource(irudia),
        contentDescription = "Txakurraren argazkia",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
    )
}

@Composable
fun TxakurraInformazioa(
    izena: String,
    adina: Int,
    deskribapena: String,
    zabalduta: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = izena, style = MaterialTheme.typography.displayMedium)
        Text(text = "$adina urte", style = MaterialTheme.typography.bodyLarge)
        if (zabalduta) {
            Text(text = deskribapena, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AdibideMaterialDesignTheme {
        TxakurrakAPP()
    }
}