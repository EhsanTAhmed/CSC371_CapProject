package edu.farmingdale.csc371_capproject

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun TrailDetailScreen(
    db: AppDatabase,
    trailName: String,
    user: String,
    nav: NavController
) {
    val context = LocalContext.current

    // Get all ratings for this trail
    val ratings = db.ratingDao().getRatings(trailName)
    val medianRating = median(ratings)

    // Current user's rating (0.0 if none)
    var userRating by remember {
        mutableStateOf(
            db.ratingDao().getUserRating(trailName, user)?.rating ?: 0f
        )
    }

    var comment by remember { mutableStateOf("") }
    val comments = db.commentDao().getComments(trailName)

    Column(modifier = Modifier.padding(16.dp)) {

        // 🔙 Back navigation
        Text(
            text = "← Back to Map",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable {
                nav.popBackStack()
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(trailName, fontSize = 24.sp)

        Text(
            text = "Rating: %.1f / 5.0".format(medianRating)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Your Rating: %.1f".format(userRating)
        )

        Slider(
            value = userRating,
            onValueChange = {
                userRating = it
                db.ratingDao().addRating(
                    RatingEntity(
                        trailName = trailName,
                        username = user,
                        rating = it
                    )
                )
            },
            valueRange = 0f..5f,
            steps = 49
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Go to trail?",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(
                            "https://www.google.com/maps/search/?api=1&query=$trailName"
                        )
                    )
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Comments", fontSize = 20.sp)

        comments.forEach {
            Text("• ${it.username}: ${it.comment}")
        }

        TextField(
            value = comment,
            onValueChange = { comment = it },
            label = { Text("Add comment") }
        )

        Button(onClick = {
            db.commentDao().addComment(
                CommentEntity(
                    trailName = trailName,
                    username = user,
                    comment = comment
                )
            )
            comment = ""
        }) {
            Text("Post Comment")
        }
    }
}
fun median(values: List<Float>): Float {
    if (values.isEmpty()) return 0f

    val sorted = values.sorted()
    val mid = sorted.size / 2

    return if (sorted.size % 2 == 0) {
        (sorted[mid - 1] + sorted[mid]) / 2f
    } else {
        sorted[mid]
    }
}