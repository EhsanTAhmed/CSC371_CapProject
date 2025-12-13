package edu.farmingdale.csc371_capproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import androidx.room.Room

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "trailfinders.db"
        ).allowMainThreadQueries().build()

        setContent {
            val nav = rememberNavController()

            NavHost(navController = nav, startDestination = "login") {

                composable("login") {
                    LoginScreen(db, nav)
                }

                composable("register") {
                    RegisterScreen(db, nav)
                }

                composable("map/{user}") {
                    MapScreen(db, nav, it.arguments!!.getString("user")!!)
                }

                composable("details/{trail}/{user}") {
                    TrailDetailScreen(
                        db,
                        it.arguments!!.getString("trail")!!,
                        it.arguments!!.getString("user")!!,
                        nav
                    )
                }
            }
        }
    }
}