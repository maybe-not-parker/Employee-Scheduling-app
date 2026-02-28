package com.w24babbage.quickscheduler.screens

//import AppDatabase
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.tooling.preview.Preview
import com.w24babbage.quickscheduler.ui.theme.QuickSchedulerTheme
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.w24babbage.quickscheduler.viewModels.EmployeesViewModel
import kotlinx.coroutines.CoroutineScope
import androidx.compose.foundation.lazy.*
import androidx.compose.material.*
import androidx.compose.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.*
import com.w24babbage.quickscheduler.models.Employee
import com.plcoding.realmguide.RealmViewModel
import com.w24babbage.quickscheduler.viewModels.UpdateEmployeeViewModel

val employeesViewModel = EmployeesViewModel()
var updateEmployeeViewModel = UpdateEmployeeViewModel()

//
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun employeesScreen(realvm: RealmViewModel) {

    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(false) }

    val navController = rememberNavController()
    val employees1 by realvm.members.collectAsState()

    // Set up navigation routes
    NavHost(
        navController = navController,
        startDestination = "employees"
    ) {
        composable("employees") {
//            Scaffold(
//                topBar = {
////            TopAppBar(
////                title = { Text(text = "Employees") }
////            )
//                }
//            )
//            {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .padding(bottom = 55.dp)

                ) {
                    Text(text = "Members",
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 25.sp,
                        modifier = Modifier.padding(bottom = 25.dp)
                    )
                    ExtendedFloatingActionButton(
                        text = { Text("Add Member") },
                        icon = { Icon(Icons.Filled.Add, contentDescription = "") },
                        modifier = Modifier.padding(bottom = 15.dp),
                        onClick = {
                            addEmployeeviewModel.prepare()
                            navController.navigate("addemployees")
                        }
                    )
                    Text(text = "Tap on member to update",
                        modifier = Modifier.padding(bottom = 25.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = 18.sp
                    )

                    EmployeeList(employees = employees1, didSelect = {
                        navController.navigate(route = "editemployees")
                    })
                    //Spacer(modifier = Modifier.height(100.dp))
                }
//            }
        }
        composable("addemployees") {
            addEmployeeScreen(realmvm = realvm, dismiss = {
                navController.navigate("employees")
            })
        }

        composable("editemployees") {
            editEmployeeScreen(realmvm = realvm, dismiss = {
                navController.navigate("employees")
                updateEmployeeViewModel
            })

        }
    }
}

@Composable
fun EmployeeList(employees: List<Employee>, didSelect: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(employees) { employee ->
            EmployeeItem(employee = employee, didSelect = {
                updateEmployeeViewModel.updateSelected(employee = employee)
                didSelect()
            })
            Divider(color = Color.Gray, thickness = 1.dp, modifier = Modifier.padding(all = 5.dp))

        }
    }
}

@Composable
fun EmployeeItem(employee: Employee, didSelect: () -> Unit) {
    val days = listOf("SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT")
    TextButton(onClick = { didSelect() },
        shape = RoundedCornerShape(size = 1.dp)
    ) {
        Column(
            modifier = Modifier

        ) {
            Text(
                text = employee.firstName.replaceFirstChar(Char::titlecase) + " " + employee.lastName.replaceFirstChar(Char::titlecase),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 10.dp),
                fontSize = 20.sp
            )
            Row(modifier = Modifier.padding(bottom = 10.dp)) {
                Text(
                    text = if (employee.isActive == true && employee.closer == true && employee.opener == true ) {
                        "Active - Training: Opener & Closer"
                    } else if(employee.isActive == true && employee.opener == true){
                        "Active - Training: Opener"
                    }else if(employee.isActive == true && employee.closer == true){
                        "Active - Training: Closer"
                    }else if(employee.isActive == true && employee.closer != true && employee.opener != true){
                        "Active - Training: None"
                    }else if(employee.isActive != true && employee.closer == true && employee.opener == true){
                        "Not Active - Training: Opener & Closer"
                    }else if(employee.isActive != true && employee.opener == true){
                        "Not Active - Training: Opener"
                    }else if(employee.isActive != true && employee.closer == true){
                        "Not Active - Training: Closer"
                    }else{
                        "Not Active - Training: None"
                                   },
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = 17.sp
                )
            }
            Row {
                Column(modifier = Modifier.padding(top = 25.dp)) {
                    Text(text = "AM", modifier = Modifier.padding(bottom = 5.dp))
                    Text(text = "PM")
                }
                val morningAvailability = listOf<Boolean>(employee.sunMorning, employee.monMorning, employee.tueMorning,
                    employee.wedMorning, employee.thuMorning, employee.friMorning, employee.satMorning)
                val eveningAvailability = listOf<Boolean>(employee.sunEvening, employee.monEvening, employee.tueEvening,
                    employee.wedEvening, employee.thuEvening, employee.friEvening, employee.satEvening)
                for (i in 0..<7) {
                    DaysRow(day = days[i], morning = morningAvailability[i], evening = eveningAvailability[i])
                }
            }
        }
    }

}

@Composable
fun DaysRow(day: String, morning: Boolean, evening: Boolean) {
    val configuration = LocalConfiguration.current

    val screenHeight = configuration.screenHeightDp
    val screenWidth = configuration.screenWidthDp
    Row(
        modifier = Modifier.padding(start = (screenWidth * 0.035).dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = day,
                Modifier
            )
            Text(text = if (morning) "✅" else " ", modifier = Modifier.padding(top = 5.dp))
            Text(text = if (evening) "✅" else " ")

        }

    }
}

@Preview(showBackground = true)
@Composable
fun employeesPreview() {
    QuickSchedulerTheme {
        Column {
//            employeesScreen()
        }
    }
}