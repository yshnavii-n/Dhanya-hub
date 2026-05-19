package com.example.dhanyahub

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeLabScreen() {
    var searchQuery by remember { mutableStateOf("") }
    val allRecipes = listOf(
        Recipe(1, "Navane Payasa", "Navane", "https://www.archanaskitchen.com/images/archanaskitchen/1-Author/Jyothi_Rajesh/Foxtail_Millet_Payasam_Navane_Akki_Payasa_Recipe.jpg", listOf("Wash millet", "Boil with milk", "Add jaggery")),
        Recipe(2, "Sajje Rotti", "Sajje", "https://img-global.cpcdn.com/recipes/5144b6c311681966/680x482cq70/sajje-rotti-pearl-millet-flatbread-recipe-main-photo.jpg", listOf("Mix flour", "Knead dough", "Roast on tawa")),
        Recipe(3, "Baragu Khichdi", "Baragu", "https://i.ytimg.com/vi/6t-RkL8S5oU/maxresdefault.jpg", listOf("Sauté veggies", "Add millet", "Pressure cook")),
    )

    val filteredRecipes = allRecipes.filter { it.name.contains(searchQuery, ignoreCase = true) || it.milletType.contains(searchQuery, ignoreCase = true) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(id = R.string.recipe_lab),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            placeholder = { Text(stringResource(id = R.string.search_recipes)) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            colors = OutlinedTextFieldDefaults.colors()
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(filteredRecipes) { recipe ->
                RecipeCard(recipe)
            }
        }
    }
}

@Composable
fun RecipeCard(recipe: Recipe) {
    var isSaved by remember { mutableStateOf(recipe.isSaved) }
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        onClick = { expanded = !expanded }
    ) {
        Column {
            AsyncImage(
                model = recipe.imageUrl,
                contentDescription = recipe.name,
                modifier = Modifier.fillMaxWidth().height(180.dp),
                contentScale = ContentScale.Crop
            )
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = recipe.name, style = MaterialTheme.typography.titleLarge)
                    Text(text = recipe.milletType, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                }
                IconButton(onClick = { isSaved = !isSaved }) {
                    Icon(
                        imageVector = if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = stringResource(id = R.string.save),
                        tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                    )
                }
            }
            if (expanded) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text(text = "Steps:", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                    recipe.steps.forEachIndexed { index, step ->
                        Text(text = "${index + 1}. $step", style = MaterialTheme.typography.bodySmall)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
