package com.g.appnav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.g.appnav.ui.theme.AppNavTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNav()

        }
    }
}

@Serializable
object First

@Serializable
data class Second(val title: String)

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(startDestination = First, navController = navController) {
        composable<First> {
            FirstPage(onNavigate = { navController.navigate(Second(title = "Timur")) })
        }
        composable<Second> {
            val title = it.toRoute<Second>().title
            SecondPage(navController, title)
        }
    }
}

@Composable
fun FirstPage(onNavigate: () -> Unit) {
    Scaffold() { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(20.dp)){ Text("First page", modifier = Modifier) }
            Column(
                modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(onClick = { onNavigate() }) {
                    Text("Turn to second page")
                }
            }
        }
    }
}

@Composable
fun SecondPage(nav: NavController, title: String) {
    Scaffold() { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { nav.popBackStack() }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = null
                    )
                }
                Text("Second page")
            }
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = { nav.navigate(First) }, modifier = Modifier
                        .height(60.dp)
                        .width(350.dp)
                ) {
                    Text("Turn to first page", fontSize = 20.sp)
                }

            }
        }
    }
}

