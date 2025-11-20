package com.example.twopageapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TwoPageApp()
        }
    }
}

enum class AppScreen {
    Home,
    Contact
}

@Composable
fun TwoPageApp(navController: NavHostController = rememberNavController()) {
    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = AppScreen.Home.name
        ) {
            composable(AppScreen.Home.name) {
                HomeScreen(
                    onContactClick = {
                        navController.navigate(AppScreen.Contact.name)
                    }
                )
            }
            composable(AppScreen.Contact.name) {
                ContactScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        "Honey never spoils.",
        "A day on Venus is longer than a year on Venus.",
        "Octopuses have three hearts.",
        "Bananas are berries, but strawberries aren’t.",
        "Koalas sleep up to 22 hours a day.",
        "Butterflies taste with their feet.",
        "Humans share 60% of their DNA with bananas.",
        "The Eiffel Tower can grow more than 6 inches in the heat.",
        "A snail can sleep for three years.",
        "Sharks existed before trees.",
        "Jellyfish have been around for over 500 million years.",
        "Cows have best friends and get stressed when separated.",
        "There are more stars in the universe than grains of sand on Earth.",
        "Sea turtles can breathe through their butts.",
        "The hottest chili pepper in the world can kill you.",
        "Penguins give each other pebbles as gifts.",
        "A cloud can weigh over a million pounds.",
        "Some cats are allergic to humans.",
        "Sloths can hold their breath longer than dolphins.",
        "An ant can lift up to 50 times its own weight.",
        "Most elephants weigh less than the tongue of a blue whale.",
        "Your tongue print is as unique as your fingerprint.",
        "Goats have rectangular pupils.",
        "Wombat poop is cube-shaped.",
        "The moon has moonquakes.",
        "A group of flamingos is called a flamboyance.",
        "There is a jellyfish that can technically live forever.",
        "Dragonflies have six legs but cannot walk.",
        "Dolphins have names for each other.",
        "A bolt of lightning is five times hotter than the sun.",
        "Tigers have striped skin, not just striped fur.",
        "A day on Mercury is twice as long as its year.",
        "Starfish have no brain or blood.",
        "An ostrich’s eye is bigger than its brain.",
        "Snails have thousands of teeth on their tongue.",
        "Bamboo can grow almost a meter in a single day.",
        "Humans are the only animals that blush.",
        "The longest-living animal is the Greenland shark.",
        "Mosquitoes are the deadliest animals on Earth.",
        "Octopuses can taste with their arms.",
        "A group of crows is called a murder.",
        "The shortest war in history lasted 38 minutes.",
        "The Earth spins faster in the summer.",
        "Horses can't vomit.",
        "Some fish can walk on land.",
        "Caterpillars completely liquefy inside their cocoons.",
        "Rats laugh when you tickle them.",
        "Blue whales have hearts the size of small cars.",
        "The human nose can remember 50,000 different scents.",
        "Trees can communicate with each other through chemicals.",
        "A group of porcupines is called a prickle.",
        "The longest English word is 189,819 letters long.",
        "Turtles can breathe through their shells.",
        "There are more fake flamingos in the world than real ones.",
        "The longest recorded flight of a chicken is 13 seconds.",
        "A giraffe’s tongue is almost two feet long.",
        "You can hear a blue whale’s heartbeat from two miles away.",
        "Cats can’t taste sweetness.",
        "A shrimp’s heart is in its head.",
        "Saturn would float in water if you could find a bathtub big enough.",
        "Some mushrooms can create their own breeze.",
        "Hummingbirds can beat their wings up to 80 times per second.",
        "The loudest animal on Earth is a shrimp.",
        "Sea otters hold hands when they sleep.",
        "An orange is older than the color orange.",
        "The Great Wall of China is not visible from space with the naked eye.",
        "Polar bears have black skin.",
        "A crocodile cannot stick its tongue out."
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Fun Facts",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(items) { item ->
                    Text(
                        text = item,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                    Divider()
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onContactClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Go to Contact Page")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contact") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile_pic),
                contentDescription = "Profile picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(160.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Casey Morgan",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Email: caseymorgan@gmail.com")
            Text(text = "Phone: (212) 555-8294")
        }
    }
}
