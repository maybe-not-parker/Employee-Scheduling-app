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
import com.w24babbage.quickscheduler.viewModels.UpdateEmployeeViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun editEmployeeScreen(realmvm: RealmViewModel, dismiss: () -> Unit) {
    editEmployeemainContent(dismiss = {
        realmvm.updateEmployee(
            firstName = updateEmployeeViewModel.firstName,
            lastName = updateEmployeeViewModel.lastName,
            sunMorning = updateEmployeeViewModel.sunMorning,
            sunEvening = updateEmployeeViewModel.sunAfternoon,
            monMorning = updateEmployeeViewModel.monMorning,
            monEvening = updateEmployeeViewModel.monAfternoon,
            tueMorning = updateEmployeeViewModel.tueMorning,
            tueEvening = updateEmployeeViewModel.tueAfternoon,
            wedMorning = updateEmployeeViewModel.wedMorning,
            wedEvening = updateEmployeeViewModel.wedAfternoon,
            thuMorning = updateEmployeeViewModel.thuMorning,
            email = updateEmployeeViewModel.email,
            phone = updateEmployeeViewModel.phoneNumber,
            isActive = updateEmployeeViewModel.isActive,
            isTrained = updateEmployeeViewModel.isTrained,
            thuEvening = updateEmployeeViewModel.thuAfternoon,
            friMorning = updateEmployeeViewModel.friMorning,
            friEvening = updateEmployeeViewModel.friAfternoon,
            satMorning = updateEmployeeViewModel.satMorning,
            satEvening = updateEmployeeViewModel.satAfternoon,
            opener = updateEmployeeViewModel.opener,
            closer = updateEmployeeViewModel.closer
        )
        dismiss()
    }, back = dismiss)

}

@Composable
fun editEmployeefirstNameTextField(onValueChange: ((String) -> Unit))  {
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
                value = updateEmployeeViewModel.firstName,
                onValueChange = {
                    onValueChange(it)
                },
                trailingIcon = {
                    if (updateEmployeeViewModel.isValidFirstName == false && updateEmployeeViewModel.firstName.length > 0) {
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
fun editEmployeeemailNameTextField(onValueChange: ((String) -> Unit))  {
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
                value = updateEmployeeViewModel.email,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus()}),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Email),
                trailingIcon = {
                    if (updateEmployeeViewModel.isValidEmail == false && updateEmployeeViewModel.email.length > 0) {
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
fun editEmployeephoneTextField(onValueChange: ((String) -> Unit))  {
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
                value = updateEmployeeViewModel.phoneNumber,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus()}),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Number),
                trailingIcon = {
                    if (updateEmployeeViewModel.isValidPhone == false && updateEmployeeViewModel.phoneNumber.length > 0) {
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
fun editEmployeelastNameTextField(onValueChange: ((String) -> Unit))  {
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
                value = updateEmployeeViewModel.lastName,
                onValueChange = {
                    onValueChange(it)
                },
                trailingIcon = {
                    if (updateEmployeeViewModel.isValidLastName == false && updateEmployeeViewModel.lastName.length > 0) {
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
fun editEmployeetrainedToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding)) {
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
                checked = updateEmployeeViewModel.isTrained,
                onCheckedChange = {
                    updateEmployeeViewModel.updateIsTrained(it)
                }
            )
        }
    }
}

@Composable
fun editEmployeeactiveToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding).padding(start = 10.dp)) {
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
                checked = updateEmployeeViewModel.isActive,
                onCheckedChange = {
                    updateEmployeeViewModel.updateIsActive(it)
                }
            )
        }
    }
}

@Composable
fun editEmployeemainContent(dismiss: () -> Unit, back: () -> Unit) {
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
            Icon(
                Icons.Outlined.ArrowBackIosNew, contentDescription = "Back",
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
            editEmployeefirstNameTextField(onValueChange = { updateEmployeeViewModel.updateFirstName(it) })
            editEmployeelastNameTextField(onValueChange = { updateEmployeeViewModel.updateLastName(it) })
            editEmployeeemailNameTextField(onValueChange = { updateEmployeeViewModel.updateEmail((it))})
            editEmployeephoneTextField(onValueChange = { updateEmployeeViewModel.updatePhone((it))})
            Row(Modifier.fillMaxWidth()) {
//                trainedToggle(onValueChange = { })
                editEmployeeactiveToggle(onValueChange = { updateEmployeeViewModel.updateIsActive(it) })
                editEmployeeopenerToggle(onValueChange = { updateEmployeeViewModel.updateOpener(it) })
                editEmployeecloserToggle(onValueChange = { updateEmployeeViewModel.updateCloser(it) })
            }
            editEmployeeavailabilityPicker()
        }

        Button(
            onClick = {
                if (updateEmployeeViewModel.isValidForm) {
                    dismiss()
                }
            },
            enabled = updateEmployeeViewModel.isValidForm,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .absolutePadding(15.dp, 15.dp, 15.dp, 80.dp)
        ) {
            Text(text = "Update Member",
                style = MaterialTheme.typography.labelSmall,
                fontSize = 20.sp)
        }
    }
}

@Composable
fun editEmployeeopenerToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding).padding(horizontal = 50.dp)) {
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
                checked = updateEmployeeViewModel.opener,
                onCheckedChange = {
                    updateEmployeeViewModel.updateOpener(it)
                }
            )
        }
    }
}

@Composable
fun editEmployeecloserToggle(onValueChange: ((Boolean) -> Unit))  {
    val focusManager = LocalFocusManager.current
    Column(Modifier.padding(bottom = bottomPadding)) {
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
                checked = updateEmployeeViewModel.closer,
                onCheckedChange = {
                    updateEmployeeViewModel.updateCloser(it)
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun editEmployeeavailabilityPicker() {

    for (day in updateEmployeeViewModel.daysMap.keys) {
        editEmployeeaddAvailability(
            day = day,
            name = updateEmployeeViewModel.daysMap[day]!!.name
        )
    }
}

@Composable
fun editEmployeeaddAvailability(day: Int, name: String) {
    val focusManager = LocalFocusManager.current

    Row(Modifier.padding(bottom = 20.dp)) {
        Text(
            modifier = Modifier.weight(1f),//padding(bottom = 20.dp),
            text = "\n${name}    ",
            style = MaterialTheme.typography.labelSmall,
            fontSize = 18.sp
        )
        //Spacer(modifier = Modifier.padding(start = 1.dp))

            Column(Modifier.padding(end = switchEndPadding)) {
                Text(text = "Morning",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 18.sp)
                Switch(
                    checked = updateEmployeeViewModel.morningFor(day),
                    onCheckedChange = {
                        updateEmployeeViewModel.updateTimeFor(day = day, morning = it, afterNoon = updateEmployeeViewModel.afterNoonFor(day))
                    }
                )
            }

            Column(Modifier.padding(start = switchEndPadding)) {
                Text(text = "Afternoon",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 18.sp)
                Switch(
                    checked = updateEmployeeViewModel.afterNoonFor(day),
                    onCheckedChange = {
                        updateEmployeeViewModel.updateTimeFor(day = day, morning = updateEmployeeViewModel.morningFor(day = day), afterNoon = it)
                    }
                )
            }

    }
}

@Preview(showBackground = true)
@Composable
fun editEmployeeEmployeePreview() {
    QuickSchedulerTheme {
        Column() {
//            addEmployeeScreen(vm = EmployeesViewModel()) {
//
//            }
        }
    }
}