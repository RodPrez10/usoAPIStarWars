package com.example.starwarsapp

import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CharacterScreen()
            }
        }
    }
}

@Composable
fun CharacterScreen() {

    var characters by remember {
        mutableStateOf<List<Character>>(emptyList())
    }

    var loading by remember {
        mutableStateOf(true)
    }

    var error by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {

        try {

            characters =
                RetrofitInstance.api.getCharacters().results

            loading = false

        } catch (e: Exception) {

            error = "Error al cargar personajes"

            loading = false
        }
    }

    Box(
        modifier = Modifier
		.fillMaxSize()
		.background(Color(0xFF121212)),
        contentAlignment = Alignment.Center
    ) {

        when {

            loading -> {
			
				Column(
					horizontalAlignment = Alignment.CenterHorizontally
				){       
				
				CircularProgressIndicator(
					color = Color(0xFFFFD700)
				)

				Spacer(
					modifier = Modifier.height(10.dp)
				)
				Text(
					"Cargando personajes...",
					color = Color(0xFFFFD700)
				)
            }
		}	

            error.isNotEmpty() -> {

                Text(text = error)
            }

					else -> {

				Column {

					Text(
						text = "STAR WARS",
						color = Color(0xFFFFD700),
						style = MaterialTheme.typography.headlineLarge,
						modifier = Modifier.padding(16.dp)
					)

					LazyColumn {

						items(characters) { character ->

							Card(
								colors = CardDefaults.cardColors(
									containerColor = Color(0xFF2A2A2A)
								),

								modifier = Modifier
									.fillMaxWidth()
									.padding(8.dp)
							) {

								Row(
									modifier = Modifier.padding(16.dp),
									verticalAlignment = Alignment.CenterVertically
								) {

									AsyncImage(
										model = getCharacterImage(character.name),
										contentDescription = null,
										modifier = Modifier.size(80.dp)
									)

									Spacer(
										modifier = Modifier.width(16.dp)
									)

									Text(
										text = character.name,
										color = Color(0xFFFFD700)
									)
								}
							}
						}
					}
				}
			}
		}
	}
}


fun getCharacterImage(name: String): String {

    return when (name) {

        "Luke Skywalker" ->
            "https://www.starwarsnewsnet.com/wp-content/uploads/2014/01/20130205225011-Luke_Skywalker11.png"

        "C-3PO" ->
            "https://tooys.mx/media/catalog/product/cache/74c1057f7991b4edb2bc7bdaa94de933/c/3/c3po.jpg"
			
		"R2-D2" ->
            "https://www.lladro.com/media/wysiwyg/landings/r2d2/02.jpg"	
		
		"Darth Vader" ->
            "https://www.latercera.com/resizer/v2/LS6NAJWL4ZA4PMRN4MTK5YYLBE.jpeg?auth=361ee0dc5e5f0316d8af2ce82a9985305610a5eee94bd4d6f175f411f8a1c21a&width=990&focal=643%2C468"

        "Leia Organa" ->
            "https://cdn.artphotolimited.com/images/6718bf5f258c849397f6133d/1000x1000/star-wars-princess-leia-organa.jpg"
			
		"Owen Lars" ->
            "https://rpggamer.org/uploaded_images/OwenLarsHS-SWE.jpg"	
			
		"Beru Whitesun lars" ->
            "https://disneynews.us/wp-content/uploads/2021/04/Beru-Lars-star-wars-300x270.jpg"	
			
		"R5-D4" ->
            "https://lafrikileria.com/209006-large_default/figura-star-wars-the-mandalorian-black-series-r5-d4-15-cm.jpg"	

        "Biggs Darklighter" ->
            "https://cdnb.artstation.com/p/assets/images/images/027/723/549/large/adam-lane-biggsdarklighterdetail-adamlane.jpg?1592360615"

        "Obi-Wan Kenobi" ->
            "https://media.quever.news/p/a18c16eac4fe8d0fbc7ca0a02eee9fe0/adjuntos/374/imagenes/000/043/0000043119/1200x675/smart/alec-guinness-fue-el-encargado-dar-vida-obi-wan-kenobi.jpg"

        else ->
            "https://upload.wikimedia.org/wikipedia/en/6/6f/Star_Wars_Logo.svg"
    }
}