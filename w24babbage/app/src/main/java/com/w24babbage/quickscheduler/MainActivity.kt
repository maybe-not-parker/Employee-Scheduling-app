package com.w24babbage.quickscheduler

//import AppDatabase
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.w24babbage.quickscheduler.ui.theme.QuickSchedulerTheme
import com.w24babbage.quickscheduler.screens.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
//import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.w24babbage.quickscheduler.viewModels.EmployeesViewModel
import com.w24babbage.quickscheduler.ui.theme.QuickSchedulerTheme
import androidx.activity.viewModels
import androidx.activity.viewModels
import androidx.compose.material3.Scaffold
//import androidx.hilt.navigation.compose.hiltViewModel
//import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.plcoding.realmguide.RealmViewModel
import com.w24babbage.quickscheduler.viewModels.ScheduleViewModel
//import com.w24babbage.quickscheduler.viewModels.DBVM
import kotlinx.coroutines.withContext
//import androidx.hilt.navigation.compose.hiltViewModel
//import dagger.hilt.android.AndroidEntryPoint


class MainActivity : ComponentActivity() {
    val realmvm: RealmViewModel by viewModels()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tabItems = listOf(
            TabItem(
                title = "Calender",
                unselectedIcon = Icons.Outlined.DateRange,
                selectedIcon = Icons.Filled.DateRange
            ),
            TabItem(
                title = "Home",
                unselectedIcon = Icons.Outlined.Home,
                selectedIcon = Icons.Filled.Home
            ),
            TabItem(
                title = "Members",
                unselectedIcon = Icons.Outlined.AccountCircle,
                selectedIcon = Icons.Filled.AccountCircle
            )
        )
        setContent {
            QuickSchedulerTheme {
//                val viewModel: RealmViewModel = hiltViewModel()
//                val data by viewModel.data
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    var selectedTab by remember {
                        mutableIntStateOf(1)
                    }
                    Scaffold (bottomBar = {
                        NavigationBar {
                            tabItems.forEachIndexed { index, tabItem ->
                                NavigationBarItem(
                                    selected = selectedTab == index,
                                    onClick = { selectedTab = index},
                                    label = { Text(text = tabItem.title)},
                                    icon = {
                                        Icon(
                                            imageVector = if(index == selectedTab){
                                                tabItem.selectedIcon
                                            } else tabItem.unselectedIcon, contentDescription = tabItem.title
                                        )
                                    }
                                )
                            }
                        }
                    }
                    ){
                        Box(modifier = Modifier.fillMaxSize(),

                            contentAlignment = Alignment.Center)

                        {
                            when(selectedTab){
                                0 -> ScheduleScreen(realvm = realmvm) //Calender window (1st option)
                                1 -> MainScreenPreview() //Home window (2nd option)
                                2 -> employeesScreen(realvm = realmvm) //Members window (3rd option)
                                else -> {
                                    Text(text = "ERROR 101") //No mans land how did you even get here?
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
data class TabItem(
    val title: String,
    val unselectedIcon: ImageVector,
    val selectedIcon: ImageVector
)
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuickSchedulerTheme {
        Greeting("Android")
    }
}