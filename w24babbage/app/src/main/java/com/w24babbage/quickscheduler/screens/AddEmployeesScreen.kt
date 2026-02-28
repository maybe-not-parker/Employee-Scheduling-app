package com.w24babbage.quickscheduler.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.plcoding.realmguide.RealmViewModel
import com.w24babbage.quickscheduler.models.EmployeeRole
import com.w24babbage.quickscheduler.ui.theme.QuickSchedulerTheme
import com.w24babbage.quickscheduler.viewModels.AddEmployeeViewModel
import com.w24babbage.quickscheduler.viewModels.EmployeesViewModel

val addEmployeeviewModel = AddEmployeeViewModel()
val bottomPadding = 10.dp
val switchEndPadding = 20.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun addEmployeeScreen(realmvm: RealmViewModel, dismiss: () -> Unit) {
    mainContent(dismiss = {
        realmvm.insertEmployee(
            firstName = addEmployeeviewModel.firstName,
            lastName = addEmployeeviewModel.lastName,
            sunMorning = addEmployeeviewModel.sunMorning,
            sunEvening = addEmployeeviewModel.sunAfternoon,
            monMorning = addEmployeeviewModel.monMorning,
            monEvening = addEmployeeviewModel.monAfternoon,
            tueMorning = addEmployeeviewModel.tueMorning,
            tueEvening = addEmployeeviewModel.tueAfternoon,
            wedMorning = addEmployeeviewModel.wedMorning,
            wedEvening = addEmployeeviewModel.wedAfternoon,
            thuMorning = addEmployeeviewModel.thuMorning,
            thuEvening = addEmployeeviewModel.thuAfternoon,
            friMorning = addEmployeeviewModel.friMorning,
            email = addEmployeeviewModel.email,
            phone = addEmployeeviewModel.phoneNumber,
            isActive = addEmployeeviewModel.isActive,
            isTrained = addEmployeeviewModel.friMorning,
            friEvening = addEmployeeviewModel.friAfternoon,
            satMorning = addEmployeeviewModel.satMorning,
            satEvening = addEmployeeviewModel.satAfternoon,
            opener = addEmployeeviewModel.opener,
            closer = addEmployeeviewModel.closer
        )
        dismiss()
    }, back = dismiss)

}

@Composable
fun mainContent(dismiss: () -> Unit, back: () -> Unit) {
    val configuration = LocalConfiguration.current

    val screenHeight = configuration.screenHeightDp
    val screenWidth = configuration.screenWidthDp
    Column(
        Modifier
            .padding()
            .padding(all = 15.dp)
            .fillMaxWidth()
//                .verticalScroll(rememberScrollState())

        ) {
        TextButton(onClick = back) {
            Icon(Icons.Outlined.ArrowBackIosNew, contentDescription = "Back",
                modifier = Modifier
            )
        }
        Column(
            Modifier
                .padding()
                .padding(all = 15.dp)
                .fillMaxWidth()
                .height((screenHeight * 0.68).dp)
                .verticalScroll(rememberScrollState())

        ) {
            firstNameTextField(onValueChange = { addEmployeeviewModel.updateFirstName(it) })
            lastNameTextField(onValueChange = { addEmployeeviewModel.updateLastName(it) })
            emailNameTextField(onValueChange = { addEmployeeviewModel.updateEmail(it)})
            phoneTextField(onValueChange = { addEmployeeviewModel.updatePhone(it)})
            Row(Modifier.fillMaxWidth()) {
//                trainedToggle(onValueChange = { })
                activeToggle(onValueChange = { addEmployeeviewModel.updateIsActive(it) })
                openerToggle(onValueChange = { addEmployeeviewModel.updateOpener(it) })
                closerToggle(onValueChange = { addEmployeeviewModel.updateCloser(it) })
            }
            availabilityPicker()
        }

        Button(
            onClick = {
                if (addEmployeeviewModel.isValidForm) {
                    dismiss()
                }
            },
            enabled = addEmployeeviewModel.isValidForm,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .absolutePadding(15.dp, 15.dp, 15.dp, 80.dp)
        ) {
            Text(text = "Add Member",
                style = MaterialTheme.typography.labelSmall,
                fontSize = 20.sp)
        }
    }
}

@Composable
fun firstNameTextField(onValueChange: ((String) -> Unit))  {
    val focusManager = LocalFocusManager.current

    Column(Modifier.padding(bottom = bottomPadding)) {
        Row {
            Text(text = "First Name",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "*", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            OutlinedTextField(
                value = addEmployeeviewModel.firstName,
                onValueChange = {
                    onValueChange(it)
                },
                trailingIcon = {
                    if ((addEmployeeviewModel.isValidFirstName == false && addEmployeeviewModel.firstName.length > 0)) {
                        Icon(Icons.Filled.Error, contentDescription = "",
                            modifier = Modifier
                        )
                    }
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus()}),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                label = {
                    Text(
                        text = "" + ""
                    )
                }
            )
        }
    }
}

@Composable
fun emailNameTextField(onValueChange: ((String) -> Unit))  {
    val focusManager = LocalFocusManager.current

    Column(Modifier.padding(bottom = bottomPadding)) {
        Row {
            Text(text = "Email",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "*", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            OutlinedTextField(
                value = addEmployeeviewModel.email,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus()}),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Email),
                trailingIcon = {
                    if (addEmployeeviewModel.isValidEmail == false && addEmployeeviewModel.email.length > 0) {
                        Icon(Icons.Filled.Error, contentDescription = "",
                            modifier = Modifier
                        )
                    }
                },
                label = {
                    Text(
                        text = "" + ""
                    )
                }
            )
        }
    }
}

@Composable
fun phoneTextField(onValueChange: ((String) -> Unit))  {
    val focusManager = LocalFocusManager.current

    Column(Modifier.padding(bottom = bottomPadding)) {
        Row {
            Text(text = "Phone Number",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "*", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            OutlinedTextField(
                value = addEmployeeviewModel.phoneNumber,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus()}),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Number),
                trailingIcon = {
                    if (addEmployeeviewModel.isValidPhone == false && addEmployeeviewModel.phoneNumber.length > 0) {
                        Icon(Icons.Filled.Error, contentDescription = "",
                            modifier = Modifier
                        )
                    }
                },
                label = {
                    Text(
                        text = "" + ""
                    )
                }
            )
        }
    }
}

@Composable
fun lastNameTextField(onValueChange: ((String) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding)) {
        Row {
            Text(text = "Last Name",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "*", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            OutlinedTextField(
                value = addEmployeeviewModel.lastName,
                onValueChange = {
                    onValueChange(it)
                },
                trailingIcon = {
                    if (addEmployeeviewModel.isValidLastName == false && addEmployeeviewModel.lastName.length > 0) {
                        Icon(Icons.Filled.Error, contentDescription = "",
                            modifier = Modifier
                        )
                    }
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                label = {
                    Text(
                        text = ""
                    )
                }
            )
        }
    }
}

@Composable
fun trainedToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding, end = 5.dp)) {
        Row {
            Text(text = "Trained",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            Switch(
                checked = addEmployeeviewModel.isTrained,
                onCheckedChange = {
                    addEmployeeviewModel.updateIsTrained(it)
                }
            )
        }
    }
}

@Composable
fun activeToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding, end = 5.dp).padding(start = 10.dp)) {
        Row {
            Text(text = "Active",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            Switch(
                checked = addEmployeeviewModel.isActive,
                onCheckedChange = {
                    addEmployeeviewModel.updateIsActive(it)
                }
            )
        }
    }
}

@Composable
fun openerToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding, end = 5.dp).padding(horizontal = 50.dp)) {
        Row {
            Text(text = "Opener",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            Switch(
                checked = addEmployeeviewModel.opener,
                onCheckedChange = {
                    addEmployeeviewModel.updateOpener(it)
                }
            )
        }
    }
}

@Composable
fun closerToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding, end = 5.dp)) {
        Row {
            Text(text = "Closer",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
            Text(text = "", color = Color.Red,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp)
        }
        Row(Modifier.padding(bottom = bottomPadding)) {
            Switch(
                checked = addEmployeeviewModel.closer,
                onCheckedChange = {
                    addEmployeeviewModel.updateCloser(it)
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun roleMenue() {
    val focusManager = LocalFocusManager.current

    ExposedDropdownMenuBox(
        expanded = addEmployeeviewModel.roleMenueIsExpanded,
        onExpandedChange = { addEmployeeviewModel.updateRoleMenueIsExpanded(input = it)}
    ) {
        TextField(
            value = addEmployeeviewModel.role,
            onValueChange = {},
            readOnly = true,
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addEmployeeviewModel.roleMenueIsExpanded)
            },
            label = {
                    Text(
                        text = "Role"
                    )
            },
            colors = ExposedDropdownMenuDefaults.textFieldColors(),
            modifier = Modifier
                .menuAnchor()
                .padding(bottom = bottomPadding)
        )

        ExposedDropdownMenu(
            expanded = addEmployeeviewModel.roleMenueIsExpanded,
            onDismissRequest = { addEmployeeviewModel.updateRoleMenueIsExpanded(input = false)}) {
            for (role: EmployeeRole in EmployeeRole.values()) {
                roleDropDown(item = role.toString())
            }
        }
    }
}

@Composable
fun roleDropDown(item: String) {
    DropdownMenuItem(
        text = {
               Text(
                   text = item
               )
               },
        onClick = { addEmployeeviewModel.updateRole(item) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun availabilityPicker() {

    for (day in addEmployeeviewModel.daysMap.keys) {
        addAvailability(
            day = day,
            name = addEmployeeviewModel.daysMap[day]!!.name
        )
    }
}

@Composable
fun addAvailability(day: Int, name: String) {
    val focusManager = LocalFocusManager.current

    Row(Modifier.padding(bottom = 20.dp)) {
        Text(
            modifier = Modifier.weight(1f),//padding(bottom = 20.dp),
            text = "\n${name}    ",
            style = MaterialTheme.typography.labelSmall,
            fontSize = 18.sp
        )


            Column(Modifier.padding(end = switchEndPadding)) {
                Text(text = "Morning",
                    //modifier = Modifier.align(alignment = Alignment.End),
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 18.sp)
                Switch(
                    checked = addEmployeeviewModel.morningFor(day),
                    //modifier = Modifier.align(alignment = Alignment.End),
                    onCheckedChange = {
                        addEmployeeviewModel.updateTimeFor(day = day, morning = it, afterNoon = addEmployeeviewModel.afterNoonFor(day))
                    }
                )
            }

            Column(Modifier.padding(start = switchEndPadding)) {
                Text(text = "Afternoon",
                   // modifier = Modifier.align(alignment = Alignment.End),
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 18.sp)
                Switch(
                    checked = addEmployeeviewModel.afterNoonFor(day),
                  //  modifier = Modifier.align(alignment = Alignment.End),
                    onCheckedChange = {
                        addEmployeeviewModel.updateTimeFor(day = day, morning = addEmployeeviewModel.morningFor(day = day), afterNoon = it)
                    }
                )
            }

    }
}

@Preview(showBackground = true)
@Composable
fun AddEmployeePreview() {
    QuickSchedulerTheme {
        Column() {
//            addEmployeeScreen(vm = EmployeesViewModel()) {
//
//            }
        }
    }
}