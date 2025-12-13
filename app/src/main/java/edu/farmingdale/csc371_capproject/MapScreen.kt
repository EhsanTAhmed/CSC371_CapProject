package edu.farmingdale.csc371_capproject

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.unit.Dp

// Simple data holder for map markers
data class TrailMarker(
    val name: String,
    val x: Dp,
    val y: Dp
)

@Composable
fun MapScreen(
    db: AppDatabase,
    nav: NavController,
    user: String
) {
    // Create trails if they don't exist
    val trails = listOf(
        TrailMarker("Sunken Meadow State Park", 420.dp, 300.dp),
        TrailMarker("Caumsett State Park", 250.dp, 240.dp),
        TrailMarker("Cold Spring Harbor Trail", 360.dp, 270.dp),
        TrailMarker("Bethpage State Park", 180.dp, 360.dp),
        TrailMarker("Montauk Point Trail", 620.dp, 260.dp)
    )

    trails.forEach {
        db.trailDao().insertTrail(TrailEntity(it.name, null))
    }

    var selectedTrail by remember { mutableStateOf<TrailMarker?>(null) }

    val horizontalScroll = rememberScrollState()
    val verticalScroll = rememberScrollState()

    Box {

        // Zoomed + Scrollable Map
        Box(
            modifier = Modifier
                .fillMaxSize()
                .horizontalScroll(horizontalScroll)
                .verticalScroll(verticalScroll)
        ) {
            Box(
                modifier = Modifier
                    .size(900.dp, 600.dp) // BIGGER THAN SCREEN
            ) {
                Image(
                    painter = painterResource(R.drawable.li_map),
                    contentDescription = "Long Island Map",
                    modifier = Modifier.fillMaxSize()
                )

                // Place markers
                trails.forEach { trail ->
                    Image(
                        painter = painterResource(R.drawable.map_marker),
                        contentDescription = trail.name,
                        modifier = Modifier
                            .size(36.dp)
                            .offset(trail.x, trail.y)
                            .clickable {
                                selectedTrail = trail
                            }
                    )
                }
            }
        }

        // Preview popup
        selectedTrail?.let { trail ->
            val ratings = db.ratingDao().getRatings(trail.name)
            val medianRating = median(ratings)

            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .clickable {
                        nav.navigate("details/${trail.name}/$user")
                    },
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(trail.name, fontSize = 18.sp)

                    Text(
                        text = "Rating: %.1f / 5.0".format(medianRating)
                    )

                    Text(
                        text = "Tap for details",
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
