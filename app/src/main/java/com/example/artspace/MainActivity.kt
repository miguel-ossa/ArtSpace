package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ArtSpaceApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtSpaceApp() {
    var result by remember { mutableStateOf(1) }
    val imageResource = when (result) {
        1 -> R.drawable.mapa1444d
        2 -> R.drawable.building
        3 -> R.drawable.cat
        4 -> R.drawable.guitar
        else -> R.drawable.tv
    }
    val imageDescResource = when (result) {
        1 -> R.string.image_desc_1
        2 -> R.string.image_desc_2
        3 -> R.string.image_desc_3
        4 -> R.string.image_desc_4
        else -> R.string.image_desc_5
    }
    val titleResource = when (result) {
        1 -> R.string.title_desc_1
        2 -> R.string.title_desc_2
        3 -> R.string.title_desc_3
        4 -> R.string.title_desc_4
        else -> R.string.title_desc_5
    }
    val detailResource = when (result) {
        1 -> R.string.detail_desc_1
        2 -> R.string.detail_desc_2
        3 -> R.string.detail_desc_3
        4 -> R.string.detail_desc_4
        else -> R.string.detail_desc_5
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Art Space", fontWeight = FontWeight.Bold
                    )
                }, colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.tertiaryContainer),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Imagen y texto en la parte superior
                Column(modifier = Modifier.weight(1f)) {

                    ShowImageAndText(
                        drawableResourceId = imageResource,
                        contentDescriptionResourceId = imageDescResource,
                        titleResourceId = titleResource,
                        detailResourceId = detailResource
                    )
                }

                // Fila de botones
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp), // Espacio arriba/abajo de los botones
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        enabled = result > 1,
                        onClick = {
                            result--
                        }, modifier = Modifier
                            .width(120.dp)
                            .height(50.dp)
                    ) { Text("Previous") }
                    Button(
                        enabled = result < 5,
                        onClick = {
                            result++
                        }, modifier = Modifier
                            .width(120.dp)
                            .height(50.dp)
                    ) { Text("Next") }
                }
            }
        }
    }
}

@Composable
fun ShowImageAndText(
    drawableResourceId: Int,
    contentDescriptionResourceId: Int,
    titleResourceId: Int,
    detailResourceId: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 1.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //Spacer(Modifier.weight(0.5f))
        Image(
            painter = painterResource(drawableResourceId),
            contentDescription = stringResource(contentDescriptionResourceId),
            modifier = Modifier
                .padding(bottom = 30.dp)
                .size(512.dp),
            contentScale = androidx.compose.ui.layout.ContentScale.FillBounds
        )
        Text(
            text = stringResource(titleResourceId),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(detailResourceId),
            style = MaterialTheme.typography.bodyLarge,
            //modifier = Modifier.padding(bottom = 30.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ArtSpaceApp()
    }
}