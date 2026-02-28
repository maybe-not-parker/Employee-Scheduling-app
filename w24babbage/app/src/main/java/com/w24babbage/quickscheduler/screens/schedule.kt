
package com.w24babbage.quickscheduler.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Switch
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
//import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.plcoding.realmguide.RealmViewModel
import com.w24babbage.quickscheduler.models.Schedule
import com.w24babbage.quickscheduler.viewModels.ScheduleViewModel
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import com.w24babbage.quickscheduler.models.Employee
import com.plcoding.realmguide.MyApplication
import io.realm.kotlin.ext.query
//import androidx.compose.material.Dialog
//import androidx.compose.ui.window.Dialog
//import androidx.compose.material.Dialog
import java.io.File
import java.time.LocalDate
import android.os.Environment
import java.io.FileOutputStream
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import java.io.IOException
import android.graphics.Color.BLACK
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import java.time.DayOfWeek
import android.graphics.Canvas
import androidx.compose.ui.text.font.FontStyle


//var scheduleViewModel = ScheduleViewModel()
val addScheduleViewModel = ScheduleViewModel()
@Composable
fun ScheduleScreen(realvm: RealmViewModel){
    MainContent(realvm = realvm, saveInsert = { realvm.insertSchedule(
        opener1 = addScheduleViewModel.opener1,
        opener2 = addScheduleViewModel.opener2,
        closer1 = addScheduleViewModel.closer1,
        closer2 = addScheduleViewModel.closer2,
        extra2 = addScheduleViewModel.extra2,
        extra1 = addScheduleViewModel.extra1,
        date = addScheduleViewModel.date,
        month = addScheduleViewModel.month,
        busyDay = addScheduleViewModel.busyDay,
        weekend1 = addScheduleViewModel.weekend1,
        weekend2 = addScheduleViewModel.weekend2,
        isBlue = addScheduleViewModel.isBlue
    ) },
        saveUpdate = {realvm.updateSchedule(
            opener1 = addScheduleViewModel.opener1,
            opener2 = addScheduleViewModel.opener2,
            closer1 = addScheduleViewModel.closer1,
            closer2 = addScheduleViewModel.closer2,
            extra2 = addScheduleViewModel.extra2,
            extra1 = addScheduleViewModel.extra1,
            date = addScheduleViewModel.date,
            month = addScheduleViewModel.month,
            busyDay = addScheduleViewModel.busyDay,
            weekend1 = addScheduleViewModel.weekend1,
            weekend2 = addScheduleViewModel.weekend2,
            isBlue = addScheduleViewModel.isBlue
        )}
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(realvm: RealmViewModel, saveInsert: () -> Unit, saveUpdate: () -> Unit) {

    val scheduleList by realvm.scheduleMembers.collectAsState()
    val employee1 by realvm.members.collectAsState()
    val focusManager = LocalFocusManager.current
    //val navController = rememberNavController()
    var currentMonth by remember { mutableStateOf(YearMonth.now().monthValue) }
    var canGoToPreviousMonth by remember { mutableStateOf(true) }
    var canGoToNextMonth by remember { mutableStateOf(true) }
    var selectedDay by remember { mutableStateOf<Int?>(null) }
    var monthData by remember { mutableStateOf(mutableMapOf<YearMonth, MutableMap<Int, DayInfo>>()) }
    var extraWorkerVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Schedules",
            modifier = Modifier.padding(16.dp),
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 32.sp)
        )

        Row(
            modifier = Modifier.padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    if (currentMonth > 1) {
                        currentMonth -= 1
                        canGoToNextMonth = true
                    } else {
                        canGoToPreviousMonth = false
                    }
                },
                enabled = canGoToPreviousMonth,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text(text = "<-")
            }

            Text(
                text = YearMonth.now().withMonth(currentMonth)
                    .format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                style = TextStyle(fontWeight = FontWeight.Medium, fontSize = 24.sp)
            )

            Button(
                onClick = {
                    if (currentMonth < 12) {
                        currentMonth += 1
                        canGoToPreviousMonth = true
                    } else {
                        canGoToNextMonth = false
                    }
                },
                enabled = canGoToNextMonth,
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(text = "->")
            }
        }

        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf(
                "   S        ",
                "      M        ",
                "      T        ",
                "      W      ",
                "        T      ",
                "        F      ",
                "        S   "
            ).forEach { day ->
                Text(
                    text = day,
                    style = TextStyle(fontWeight = FontWeight.Bold)
                )
            }
        }

        val currentYear = YearMonth.now().year
        val currentYearMonth = YearMonth.of(currentYear, currentMonth)
        val firstDayOfMonth = currentYearMonth.atDay(1).dayOfWeek.value
        val daysInMonth = currentYearMonth.lengthOfMonth()
        val configuration = LocalConfiguration.current

        val screenHeight = configuration.screenHeightDp
        val screenWidth = configuration.screenWidthDp

        val daysList = mutableListOf<Int>()
        if (firstDayOfMonth != 7) {
            daysList.addAll((-firstDayOfMonth + 1) until 1)//blank spaces before calander
        }
        daysList.addAll(1..daysInMonth)

        LazyColumn {
            items(daysList.chunked(7)) { week ->
                LazyRow {
                    items(week) { day ->
                        val dayData =
                            monthData.getOrPut(currentYearMonth) { mutableMapOf() }[day]
                        val isEnabled = day > 0
                        val isBlue = MyApplication.realm
                            .query<Schedule>("date == $0 && month == $1", day, currentMonth).find().firstOrNull()

                        val dayColor = if(isBlue != null && isBlue.isBlue){
                            Color.Blue
                        }
                        else Color.Gray

                        Box(
                            modifier = Modifier
                                .size(56.dp) //size of day
                                .padding(1.dp) //size between days
                                .background(dayColor)
                                .clickable {
                                    if (isEnabled) {
                                        selectedDay = day
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isEnabled) {
                                Text(
                                    text = if (day > 0) "$day" else "",
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }

        }

        //variable and if statement so only previous, current and upcoming months can be edited.
        val editableMonths = YearMonth.now().monthValue -1
        if(currentMonth>=editableMonths) {

            selectedDay?.let { day ->
            val dayData = monthData.getOrPut(currentYearMonth) { mutableMapOf() }
                .getOrPut(day) { DayInfo() }
            var openingWorker1 by remember { mutableStateOf(dayData.openingWorker1) }
            var openingWorker2 by remember { mutableStateOf(dayData.openingWorker2) }
            var closingWorker1 by remember { mutableStateOf(dayData.closingWorker1) }
            var closingWorker2 by remember { mutableStateOf(dayData.closingWorker2) }
            var weekendWorker1 by remember { mutableStateOf(dayData.weekendWorker1) }
            var weekendWorker2 by remember { mutableStateOf(dayData.weekendWorker2) }
            var extraWorker by remember { mutableStateOf(dayData.extraWorker) }
            var busyDay by remember { mutableStateOf(dayData.busyDay) }

            addScheduleViewModel.flushData()
            var flag = 0
            for (employee in scheduleList) {
                if (employee.date == day && employee.month == currentMonth) {
                    addScheduleViewModel.getDayData(employee)
                    flag = 1
                    break
                }
            }

            Box(
                //modifier = Modifier.width(600.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                AlertDialog(
                    modifier =
                    Modifier
                        .size(width = (screenWidth * 0.95).dp, height = (screenHeight * 0.9).dp),


                    onDismissRequest = {
                        selectedDay = null
                    },
                    title = {
                        Text(
                            text = currentYearMonth.atDay(day)
                                .format(DateTimeFormatter.ofPattern("MMMM dd"))
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                addScheduleViewModel.updateDate(day)
                                addScheduleViewModel.updateMonth(currentMonth)
                                /*
                                for (employee in employee1) {
                                    if (employee.firstName == "Xd") {
                                        addScheduleViewModel.updateOpener1(employee)
                                        break
                                    }
                                }*/
                                addScheduleViewModel.checkIfCorrect()
                                if (flag == 0) {
                                    saveInsert()
                                }
                                else if (flag == 1){
                                    saveUpdate()
                                }
                                selectedDay = null
                            },
                            modifier = Modifier
                                //.align(Alignment.End)
                                .padding(end = 8.dp)
                        ) {
                            Text(text = "Save")
                        }
                    },
                    dismissButton = {
                        Button(
                            onClick = {
                                selectedDay = null
                            },
                            modifier = Modifier
                                //.align(Alignment.End)
                                .padding(end = 8.dp)
                        ) {
                            Text(text = "Cancel")
                        }
                    },
                    text = {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .verticalScroll(rememberScrollState())

                        ) {
                            val customTextStyle = TextStyle(
                                fontWeight = FontWeight.Normal,
                                fontSize = 16.sp,
                            )


                            val isWeekend =
                                (firstDayOfMonth + day - 1) % 7 == 0 || (firstDayOfMonth + day - 1) % 7 == 6


                            if (!isWeekend) {
                                Text(
                                    text = "Opening Worker 1",
                                    style = customTextStyle
                                )
                                // Drop-down for opener 1
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member1MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember1MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                        TextField(
                                            value = addScheduleViewModel.opener1?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                            onValueChange = {  },
                                            readOnly = true,
                                            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member1MenueIsExpanded)
                                            },
                                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                            modifier = Modifier
                                                .menuAnchor()
                                                .padding(bottom = bottomPadding)
                                                .fillMaxWidth()
                                        )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member1MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember1MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {
                                        for (employee: Employee in employee1) {
                                            val openerList = listOf<Boolean>(
                                                employee.sunMorning,
                                                employee.monMorning,
                                                employee.tueMorning,
                                                employee.wedMorning,
                                                employee.thuMorning,
                                                employee.friMorning,
                                                employee.satMorning
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value // the day of the week e.g., SUN, MON, TUE
                                            if (employee.isActive && employee.opener && openerList[dayOfWeek % 7] && addScheduleViewModel.opener2 != employee) {
                                                val getEmployee = MyApplication.realm
                                                    .query<Employee>("_id == $0", employee._id).find().first()
                                                

                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = employee.firstName + " " + employee.lastName
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateOpener1(employee)
                                                        addScheduleViewModel.updateMember1MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Opening Worker 2",
                                    style = customTextStyle
                                )
                                // Drop-down for opener 2
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member2MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember2MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                    TextField(
                                        value = addScheduleViewModel.opener2?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                        onValueChange = { },
                                        readOnly = true,
                                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member2MenueIsExpanded)
                                        },
                                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                        modifier = Modifier
                                            .menuAnchor()
                                            .padding(bottom = bottomPadding)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member2MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember2MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {

                                        for (employee: Employee in employee1) {
                                            val openerList = listOf<Boolean>(
                                                employee.sunMorning,
                                                employee.monMorning,
                                                employee.tueMorning,
                                                employee.wedMorning,
                                                employee.thuMorning,
                                                employee.friMorning,
                                                employee.satMorning
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value
                                            if (employee.isActive && openerList[dayOfWeek % 7] && addScheduleViewModel.opener1 != employee) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = name
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateOpener2(employee)
                                                        addScheduleViewModel.updateMember2MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Closing Worker 1",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member3MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember3MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                    TextField(
                                        value = addScheduleViewModel.closer1?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                        onValueChange = {  },
                                        readOnly = true,
                                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member3MenueIsExpanded)
                                        },
                                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                        modifier = Modifier
                                            .menuAnchor()
                                            .padding(bottom = bottomPadding)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member3MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember3MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {
                                        for (employee: Employee in employee1) {
                                            val closerList = listOf<Boolean>(
                                                employee.sunEvening,
                                                employee.monEvening,
                                                employee.tueEvening,
                                                employee.wedEvening,
                                                employee.thuEvening,
                                                employee.friEvening,
                                                employee.satEvening
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value // the day of the week e.g., SUN, MON, TUE
                                            if (employee.isActive && employee.closer && closerList[dayOfWeek % 7] && addScheduleViewModel.closer2 != employee) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = name
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateCloser1(employee)
                                                        addScheduleViewModel.updateMember3MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Closing Worker2",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member4MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember4MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                    TextField(
                                        value = addScheduleViewModel.closer2?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                        onValueChange = {  },
                                        readOnly = true,
                                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member4MenueIsExpanded)
                                        },
                                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                        modifier = Modifier
                                            .menuAnchor()
                                            .padding(bottom = bottomPadding)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member4MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember4MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {
                                        for (employee: Employee in employee1) {
                                            val name = employee.firstName + " " + employee.lastName
                                            val dbName =
                                                employee.firstName + " " + employee.lastName.first()
                                            val closerList = listOf<Boolean>(
                                                employee.sunEvening,
                                                employee.monEvening,
                                                employee.tueEvening,
                                                employee.wedEvening,
                                                employee.thuEvening,
                                                employee.friEvening,
                                                employee.satEvening
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value
                                            if (employee.isActive && closerList[dayOfWeek % 7] && addScheduleViewModel.closer1 != employee) {
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = name
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateCloser2(employee)
                                                        addScheduleViewModel.updateMember4MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                //extraWorkerVisible = addScheduleViewModel.busyDay
                                if (addScheduleViewModel.busyDay) {
                                    Text(
                                        text = "Extra Worker1",
                                        style = customTextStyle,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                    ExposedDropdownMenuBox(
                                        expanded = addScheduleViewModel.member5MenueIsExpanded,
                                        onExpandedChange = {
                                            addScheduleViewModel.updateMember5MenueIsExpanded(
                                                bool = it
                                            )
                                        }
                                    ) {
                                        TextField(
                                            value = addScheduleViewModel.extra1?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                            onValueChange = {  },
                                            readOnly = true,
                                            enabled = addScheduleViewModel.busyDay,
                                            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member5MenueIsExpanded)
                                            },
                                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                            modifier = Modifier
                                                .menuAnchor()
                                                .padding(bottom = bottomPadding)
                                                .fillMaxWidth()
                                        )
                                        ExposedDropdownMenu(
                                            expanded = addScheduleViewModel.member5MenueIsExpanded,
                                            onDismissRequest = {
                                                addScheduleViewModel.updateMember5MenueIsExpanded(
                                                    bool = false
                                                )
                                            }) {
                                            for (employee: Employee in employee1) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                val openerList = listOf<Boolean>(
                                                    employee.sunMorning,
                                                    employee.monMorning,
                                                    employee.tueMorning,
                                                    employee.wedMorning,
                                                    employee.thuMorning,
                                                    employee.friMorning,
                                                    employee.satMorning
                                                )
                                                val closerList = listOf<Boolean>(
                                                    employee.sunEvening,
                                                    employee.monEvening,
                                                    employee.tueEvening,
                                                    employee.wedEvening,
                                                    employee.thuEvening,
                                                    employee.friEvening,
                                                    employee.satEvening
                                                )
                                                val date = LocalDate.of(currentYear, currentMonth, day)
                                                val dayOfWeek = date.dayOfWeek.value
                                                if (employee.isActive && openerList[dayOfWeek % 7] && addScheduleViewModel.opener1 != employee && addScheduleViewModel.opener2 != employee) {
                                                    DropdownMenuItem(
                                                        text = {
                                                            Text(
                                                                text = name
                                                            )
                                                        },
                                                        onClick = {
                                                            addScheduleViewModel.updateExtra1(
                                                                employee
                                                            )
                                                            addScheduleViewModel.updateMember5MenueIsExpanded(
                                                                bool = false
                                                            )
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    Text(
                                        text = "Extra Worker2",
                                        style = customTextStyle,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                    ExposedDropdownMenuBox(
                                        expanded = addScheduleViewModel.member6MenueIsExpanded,
                                        onExpandedChange = {
                                            addScheduleViewModel.updateMember6MenueIsExpanded(
                                                bool = it
                                            )
                                        }
                                    ) {
                                        TextField(
                                            value = addScheduleViewModel.extra2?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                            onValueChange = {  },
                                            readOnly = true,
                                            enabled = addScheduleViewModel.busyDay,
                                            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member6MenueIsExpanded)
                                            },
                                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                            modifier = Modifier
                                                .menuAnchor()
                                                .padding(bottom = bottomPadding)
                                                .fillMaxWidth()
                                        )
                                        ExposedDropdownMenu(
                                            expanded = addScheduleViewModel.member6MenueIsExpanded,
                                            onDismissRequest = {
                                                addScheduleViewModel.updateMember6MenueIsExpanded(
                                                    bool = false
                                                )
                                            }) {
                                            for (employee: Employee in employee1) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                val openerList = listOf<Boolean>(
                                                    employee.sunMorning,
                                                    employee.monMorning,
                                                    employee.tueMorning,
                                                    employee.wedMorning,
                                                    employee.thuMorning,
                                                    employee.friMorning,
                                                    employee.satMorning
                                                )
                                                val closerList = listOf<Boolean>(
                                                    employee.sunEvening,
                                                    employee.monEvening,
                                                    employee.tueEvening,
                                                    employee.wedEvening,
                                                    employee.thuEvening,
                                                    employee.friEvening,
                                                    employee.satEvening
                                                )
                                                val date = LocalDate.of(currentYear, currentMonth, day)
                                                val dayOfWeek = date.dayOfWeek.value
                                                if (employee.isActive && closerList[dayOfWeek % 7] && addScheduleViewModel.closer1 != employee && addScheduleViewModel.closer2 != employee) {
                                                    DropdownMenuItem(
                                                        text = {
                                                            Text(
                                                                text = name
                                                            )
                                                        },
                                                        onClick = {
                                                            addScheduleViewModel.updateExtra2(
                                                                employee
                                                            )
                                                            addScheduleViewModel.updateMember6MenueIsExpanded(
                                                                bool = false
                                                            )
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = "Busy Day",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                Switch(
                                    checked = addScheduleViewModel.busyDay,
                                    onCheckedChange = {
                                        addScheduleViewModel.updateBusyDay(it)
                                        //extraWorkerVisible = addScheduleViewModel.busyDay
                                    },
                                    modifier = Modifier.padding(top = 8.dp)
                                )

                            } else {
                                Text(
                                    text = "Weekend Worker1",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member7MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember7MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                    TextField(
                                        value = addScheduleViewModel.weekend1?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                        onValueChange = {  },
                                        readOnly = true,
                                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member7MenueIsExpanded)
                                        },
                                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                        modifier = Modifier
                                            .menuAnchor()
                                            .padding(bottom = bottomPadding)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member7MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember7MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {
                                        for (employee: Employee in employee1) {
                                            val openerList = listOf<Boolean>(
                                                employee.sunMorning,
                                                employee.monMorning,
                                                employee.tueMorning,
                                                employee.wedMorning,
                                                employee.thuMorning,
                                                employee.friMorning,
                                                employee.satMorning
                                            )
                                            val closerList = listOf<Boolean>(
                                                employee.sunEvening,
                                                employee.monEvening,
                                                employee.tueEvening,
                                                employee.wedEvening,
                                                employee.thuEvening,
                                                employee.friEvening,
                                                employee.satEvening
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value
                                            if (employee.isActive && employee.opener && employee.closer && closerList[dayOfWeek % 7] && openerList[dayOfWeek % 7] && addScheduleViewModel.weekend2 != employee) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = name
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateWeekend1(
                                                            employee
                                                        )
                                                        addScheduleViewModel.updateMember7MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = "Weekend Worker2",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                ExposedDropdownMenuBox(
                                    expanded = addScheduleViewModel.member8MenueIsExpanded,
                                    onExpandedChange = {
                                        addScheduleViewModel.updateMember8MenueIsExpanded(
                                            bool = it
                                        )
                                    }
                                ) {
                                    TextField(
                                        value = addScheduleViewModel.weekend2?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                        onValueChange = {  },
                                        readOnly = true,
                                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member8MenueIsExpanded)
                                        },
                                        colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                        modifier = Modifier
                                            .menuAnchor()
                                            .padding(bottom = bottomPadding)
                                            .fillMaxWidth()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = addScheduleViewModel.member8MenueIsExpanded,
                                        onDismissRequest = {
                                            addScheduleViewModel.updateMember8MenueIsExpanded(
                                                bool = false
                                            )
                                        }) {
                                        for (employee: Employee in employee1) {
                                            val openerList = listOf<Boolean>(
                                                employee.sunMorning,
                                                employee.monMorning,
                                                employee.tueMorning,
                                                employee.wedMorning,
                                                employee.thuMorning,
                                                employee.friMorning,
                                                employee.satMorning
                                            )
                                            val closerList = listOf<Boolean>(
                                                employee.sunEvening,
                                                employee.monEvening,
                                                employee.tueEvening,
                                                employee.wedEvening,
                                                employee.thuEvening,
                                                employee.friEvening,
                                                employee.satEvening
                                            )
                                            val date = LocalDate.of(currentYear, currentMonth, day)
                                            val dayOfWeek = date.dayOfWeek.value
                                            if (employee.isActive && openerList[dayOfWeek % 7] && closerList[dayOfWeek % 7] && addScheduleViewModel.weekend1 != employee) {
                                                val name =
                                                    employee.firstName + " " + employee.lastName
                                                val dbName =
                                                    employee.firstName + " " + employee.lastName.first()
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = name
                                                        )
                                                    },
                                                    onClick = {
                                                        addScheduleViewModel.updateWeekend2(
                                                            employee
                                                        )
                                                        addScheduleViewModel.updateMember8MenueIsExpanded(
                                                            bool = false
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                if (addScheduleViewModel.busyDay) {
                                    Text(
                                        text = "Extra Worker",
                                        style = customTextStyle,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )

                                    ExposedDropdownMenuBox(
                                        expanded = addScheduleViewModel.member9MenueIsExpanded,
                                        onExpandedChange = {
                                            addScheduleViewModel.updateMember9MenueIsExpanded(
                                                bool = it
                                            )
                                        }
                                    ) {
                                        TextField(
                                            value = addScheduleViewModel.extra1?.let{"${it.firstName} ${it.lastName}"}?: "n/a",
                                            onValueChange = {  },
                                            readOnly = true,
                                            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addScheduleViewModel.member9MenueIsExpanded)
                                            },
                                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                                            modifier = Modifier
                                                .menuAnchor()
                                                .padding(bottom = bottomPadding)
                                                .fillMaxWidth()
                                        )
                                        ExposedDropdownMenu(
                                            expanded = addScheduleViewModel.member9MenueIsExpanded,
                                            onDismissRequest = {
                                                addScheduleViewModel.updateMember9MenueIsExpanded(
                                                    bool = false
                                                )
                                            }) {
                                            for (employee: Employee in employee1) {
                                                val openerList = listOf<Boolean>(
                                                    employee.sunMorning,
                                                    employee.monMorning,
                                                    employee.tueMorning,
                                                    employee.wedMorning,
                                                    employee.thuMorning,
                                                    employee.friMorning,
                                                    employee.satMorning
                                                )
                                                val closerList = listOf<Boolean>(
                                                    employee.sunEvening,
                                                    employee.monEvening,
                                                    employee.tueEvening,
                                                    employee.wedEvening,
                                                    employee.thuEvening,
                                                    employee.friEvening,
                                                    employee.satEvening
                                                )
                                                val date = LocalDate.of(currentYear, currentMonth, day)
                                                val dayOfWeek = date.dayOfWeek.value
                                                if (employee.isActive && openerList[dayOfWeek % 7] && closerList[dayOfWeek % 7] && addScheduleViewModel.weekend1 != employee && addScheduleViewModel.weekend2 != employee) {
                                                    val name =
                                                        employee.firstName + " " + employee.lastName
                                                    val dbName =
                                                        employee.firstName + " " + employee.lastName.first()
                                                    DropdownMenuItem(
                                                        text = {
                                                            Text(
                                                                text = name
                                                            )
                                                        },
                                                        onClick = {
                                                            addScheduleViewModel.updateExtra1(
                                                                employee
                                                            )
                                                            addScheduleViewModel.updateMember9MenueIsExpanded(
                                                                bool = false
                                                            )
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = "Busy Day",
                                    style = customTextStyle,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                Switch(
                                    checked = addScheduleViewModel.busyDay,
                                    onCheckedChange = {
                                        addScheduleViewModel.updateBusyDay(it)
                                    },
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        }
                    }
                )
            }

        }}
/*w
        val allIsBlue = MyApplication.realm
            .query<Schedule>("month == $0", currentMonth)
            .find()
            .toList()
        var allDaysBlue = false
        var num = 0
        if(allIsBlue.size == daysInMonth)
        {
            for(tempEmp in allIsBlue)
            {
                if(tempEmp.isBlue){
                    num++
                }
            }
        }
        if(num == daysInMonth){allDaysBlue = true}*/
        var showPrintDialoge by remember { mutableStateOf(false) }

        Button(
            onClick = {
                // Handle button 1 click
                // printScheduleToPDF()
                print(print(realvm, currentMonth))
                showPrintDialoge = true
            },
            modifier = Modifier.padding(top = 16.dp),
            //enabled = allDaysBlue //uncomment after print button works
        ) {
            Text(text = "Print")
        }
        
        if (showPrintDialoge) {
            AlertDialog(onDismissRequest = { showPrintDialoge = false },
                confirmButton = {
                    /*TODO*/ 
                },
                dismissButton = {
                    Button(onClick = { showPrintDialoge = false }) {
                        Text(text = "OK")
                    }
                },
                text = {
                    Text(text = "Schedule printed successfully! Check download folder to view schedule.",
                        fontSize = 18.sp,
                        fontStyle = FontStyle(value = 25)
                    )
                }
            )
        }
        /*
        //remove button eventually (testing)
        Button(
            onClick = {
                for (i in 1 until daysInMonth) {
                    val dayOfWeek = currentYearMonth.atDay(i).dayOfWeek.value
                    if (dayOfWeek == DayOfWeek.SATURDAY.value || dayOfWeek == DayOfWeek.SUNDAY.value) {
                        // Insert weekend-specific data
                        realvm.insertSchedule(
                            opener1 = null,
                            opener2 = null,
                            closer1 = null,
                            closer2 = null,
                            extra2 = null,
                            extra1 = null,
                            date = i,
                            month = currentMonth,
                            busyDay = false,
                            weekend1 = null,
                            weekend2 = null,
                            isBlue = true
                        )
                    } else {
                        // Insert weekday-specific data
                        realvm.insertSchedule(
                            opener1 = null,
                            opener2 = null,
                            closer1 = null,
                            closer2 = null,
                            extra2 = null,
                            extra1 = null,
                            date = i,
                            month = currentMonth,
                            busyDay = false,
                            weekend1 = null,
                            weekend2 = null,
                            isBlue = true
                        )
                    }
                }

            },
            enabled = true
        ){
            Text(text = "insert test data")
        }*/
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun memberDropDown(realvm: RealmViewModel, number: Int) {
//    val focusManager = LocalFocusManager.current
//    val employees = realvm.members.collectAsState()
//
//    ExposedDropdownMenuBox(
//        expanded = addScheduleViewModel.roleMenueIsExpanded,
//        onExpandedChange = { addEmployeeviewModel.updateRoleMenueIsExpanded(input = it)}
//    ) {
//        TextField(
//            value = addEmployeeviewModel.role,
//            onValueChange = {},
//            readOnly = true,
//            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
//            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
//            trailingIcon = {
//                ExposedDropdownMenuDefaults.TrailingIcon(expanded = addEmployeeviewModel.roleMenueIsExpanded)
//            },
//            label = {
//                Text(
//                    text = "Role"
//                )
//            },
//            colors = ExposedDropdownMenuDefaults.textFieldColors(),
//            modifier = Modifier
//                .menuAnchor()
//                .padding(bottom = bottomPadding)
//        )
//
//        ExposedDropdownMenu(
//            expanded = addEmployeeviewModel.roleMenueIsExpanded,
//            onDismissRequest = { addEmployeeviewModel.updateRoleMenueIsExpanded(input = false)}) {
//            for (role: EmployeeRole in EmployeeRole.values()) {
//                roleDropDown(item = role.toString())
//            }
//        }
//    }
//}

@Composable
fun memberDropDownItem() {

}



fun print(realvm: RealmViewModel, currentMonth: Int) {
    val pdfDocument = PdfDocument()
    val pageInfo = PdfDocument.PageInfo.Builder(1100, 800, 1).create() // Adjust height to fit more content
    val paint = Paint().apply {
        color = BLACK
        textSize = 12f
    }
    val paint2 = Paint().apply {
        color = BLACK
        textSize = 16f
    }

    val currentYear = YearMonth.now().year
    val currentYearMonth = YearMonth.of(currentYear, currentMonth)
    val daysInMonth = currentYearMonth.lengthOfMonth()

    var x = 40f
    var y = 100f
    var currentPage: PdfDocument.Page? = null

    // Start the page
    currentPage = pdfDocument.startPage(pageInfo)
    val canvas = currentPage?.canvas ?: return

    // Print the title
    val titlePaint = Paint().apply {
        color = BLACK
        textSize = 33f
        isFakeBoldText = true
    }
    val title = "Schedule for ${currentYearMonth.month.name}"
    val titleWidth = titlePaint.measureText(title)
    val titleX = (pageInfo.pageWidth - titleWidth) / 2f
    // Draw the title text
    canvas.drawText(title, titleX, 60f, titlePaint)

    // Calculate the end position for the underline
    val underlineEndX = titleX + titleWidth +20
    val underlineStartX = ((pageInfo.pageWidth - titleWidth) / 2f)-20
    val underlineY = 65f // Adjust the y-coordinate for the position of the underline

    // Draw the underline
    canvas.drawLine(underlineStartX, underlineY, underlineEndX, underlineY, titlePaint)


    // Get the schedule for the current month
    val scheduleList = MyApplication.realm
        .query<Schedule>("month == $0", currentMonth)
        .find()
        .toList()

    // Loop through each day in the month
    for (day in 1..daysInMonth) {
        // Check if there's a schedule entry for the current day
        val schedule = scheduleList.find { it.date == day }
        //val fix =1
        if (schedule != null) {
            val dayOfWeek = currentYearMonth.atDay(day).dayOfWeek
            val weekday = when (dayOfWeek) {
                DayOfWeek.MONDAY ->    "Monday"
                DayOfWeek.TUESDAY ->   "Tuesday"
                DayOfWeek.WEDNESDAY -> "Wednesday"
                DayOfWeek.THURSDAY ->  "Thursday"
                DayOfWeek.FRIDAY ->    "Friday"
                DayOfWeek.SATURDAY ->  "Saturday"
                DayOfWeek.SUNDAY ->    "Sunday"
            }

            // Print day information
            canvas.drawText("$weekday ${currentYearMonth.month.name.toLowerCase().take(3).capitalize()}. $day", x, y, paint2)
            y += 20 // Adjust vertical spacing

            // Print schedule information
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                if (schedule.opener1?.firstName.isNullOrEmpty() || schedule.opener1?.lastName.isNullOrEmpty()) {
                    canvas.drawText("O1: ", x, y, paint)
                } else {
                    canvas.drawText("O1: ${schedule.opener1?.firstName?.capitalize()} ${schedule.opener1?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val opener1Training = when {
                        schedule.opener1?.opener == true && schedule.opener1?.closer == true -> "(O/C)"
                        schedule.opener1?.opener == true -> "(O)"
                        schedule.opener1?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $opener1Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                if (schedule.opener2?.firstName.isNullOrEmpty() || schedule.opener2?.lastName.isNullOrEmpty()) {
                    canvas.drawText("O2: ", x, y, paint)
                } else {
                    canvas.drawText("O2: ${schedule.opener2?.firstName?.capitalize()} ${schedule.opener2?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val opener2Training = when {
                        schedule.opener2?.opener == true && schedule.opener2?.closer == true -> "(O/C)"
                        schedule.opener2?.opener == true -> "(O)"
                        schedule.opener2?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $opener2Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                if (schedule.closer1?.firstName.isNullOrEmpty() || schedule.closer1?.lastName.isNullOrEmpty()) {
                    canvas.drawText("C1: ", x, y, paint)
                } else {
                    canvas.drawText("C1: ${schedule.closer1?.firstName?.capitalize()} ${schedule.closer1?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val closer1Training = when {
                        schedule.closer1?.opener == true && schedule.closer1?.closer == true -> "(O/C)"
                        schedule.closer1?.opener == true -> "(O)"
                        schedule.closer1?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $closer1Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                if (schedule.closer2?.firstName.isNullOrEmpty() || schedule.closer2?.lastName.isNullOrEmpty()) {
                    canvas.drawText("C2: ", x, y, paint)
                } else {
                    canvas.drawText("C2: ${schedule.closer2?.firstName?.capitalize()} ${schedule.closer2?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val closer2Training = when {
                        schedule.closer2?.opener == true && schedule.closer2?.closer == true -> "(O/C)"
                        schedule.closer2?.opener == true -> "(O)"
                        schedule.closer2?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $closer2Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                if (schedule.weekend1?.firstName.isNullOrEmpty() || schedule.weekend1?.lastName.isNullOrEmpty()) {
                    canvas.drawText("W1: ", x, y, paint)
                } else {
                    canvas.drawText("W1: ${schedule.weekend1?.firstName?.capitalize()} ${schedule.weekend1?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val weekend1Training = when {
                        schedule.weekend1?.opener == true && schedule.weekend1?.closer == true -> "(O/C)"
                        schedule.weekend1?.opener == true -> "(O)"
                        schedule.weekend1?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $weekend1Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                if (schedule.weekend2?.firstName.isNullOrEmpty() || schedule.weekend2?.lastName.isNullOrEmpty()) {
                    canvas.drawText("W2: ", x, y, paint)
                } else {
                    canvas.drawText("W2: ${schedule.weekend2?.firstName?.capitalize()} ${schedule.weekend2?.lastName?.first()?.toUpperCase()}", x, y, paint)

                    // Calculate training abbreviation
                    val weekend2Training = when {
                        schedule.weekend2?.opener == true && schedule.weekend2?.closer == true -> "(O/C)"
                        schedule.weekend2?.opener == true -> "(O)"
                        schedule.weekend2?.closer == true -> "(C)"
                        else -> ""
                    }

                    // Print training abbreviation
                    x += 100 // Move x-coordinate to the right
                    canvas.drawText("- $weekend2Training", x, y, paint)
                    x -= 100 // Reset x-coordinate to the left

                }
                y += 15
            }

// if (!schedule.extra1.isNullOrEmpty()) {
            if (schedule.extra1?.firstName.isNullOrEmpty() || schedule.extra1?.lastName.isNullOrEmpty()) {
                canvas.drawText("E1: ", x, y, paint)
            } else {
                val extra1Training = when {
                    schedule.extra1?.opener == true && schedule.extra1?.closer == true -> "(O/C)"
                    schedule.extra1?.opener == true -> "(O)"
                    schedule.extra1?.closer == true -> "(C)"
                    else -> ""
                }
                canvas.drawText("E1: ${schedule.extra1?.firstName?.capitalize()} ${schedule.extra1?.lastName?.first()?.toUpperCase()}", x, y, paint)
                canvas.drawText("- $extra1Training", x + 100, y, paint)
            }
            y += 15
// }

            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                // if (!schedule.extra2.isNullOrEmpty()) {
                if (schedule.extra2?.firstName.isNullOrEmpty() || schedule.extra2?.lastName.isNullOrEmpty()) {
                    canvas.drawText("E2: ", x, y, paint)
                } else {
                    val extra2Training = when {
                        schedule.extra2?.opener == true && schedule.extra2?.closer == true -> "(O/C)"
                        schedule.extra2?.opener == true -> "(O)"
                        schedule.extra2?.closer == true -> "(C)"
                        else -> ""
                    }
                    canvas.drawText("E2: ${schedule.extra2?.firstName?.capitalize()} ${schedule.extra2?.lastName?.first()?.toUpperCase()}", x, y, paint)
                    canvas.drawText("- $extra2Training", x + 100, y, paint)
                }
                y += 15
            }

        }else{
            val dayOfWeek = currentYearMonth.atDay(day).dayOfWeek
            val weekday = when (dayOfWeek) {
                DayOfWeek.MONDAY ->    "Monday"
                DayOfWeek.TUESDAY ->   "Tuesday"
                DayOfWeek.WEDNESDAY -> "Wednesday"
                DayOfWeek.THURSDAY ->  "Thursday"
                DayOfWeek.FRIDAY ->    "Friday"
                DayOfWeek.SATURDAY ->  "Saturday"
                DayOfWeek.SUNDAY ->    "Sunday"
            }

            // Print day information
            canvas.drawText("$weekday ${currentYearMonth.month.name.toLowerCase().take(3).capitalize()}. $day", x, y, paint2)
            y += 20 // Adjust vertical spacing

            // Print schedule information
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                canvas.drawText("O1: ", x, y, paint)
                y += 15
            }
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                canvas.drawText("O2: ", x, y, paint)
                y += 15
            }
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                canvas.drawText("C1: ", x, y, paint)
                y += 15
            }
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                canvas.drawText("C2: ", x, y, paint)
                y += 15
            }
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                canvas.drawText("W1: ", x, y, paint)
                y += 15
            }
            if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                canvas.drawText("W2: ", x, y, paint)
                y += 15
            }
            // if (!schedule.extra1.isNullOrEmpty()) {
            canvas.drawText("E1: ", x, y, paint)
            y += 15
            // }
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                canvas.drawText("E2: ", x, y, paint)
                y += 15
            }

        }

        val dayOfWeek = currentYearMonth.atDay(day).dayOfWeek

        // Adjust y-coordinate based on weekday/weekend
        if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
            y -= 110 // Weekday
        } else {
            y -= 65 // Weekend
        }

        // Move to the next position

        //x += (pageInfo.pageWidth / 7f)-5 // Move to the next column
        x += (pageInfo.pageWidth / 7f)-10 // Move to where verticle line will be printed
        if(x<1000) {
            canvas.drawLine(x, 110f, x, 750f, paint)//verticle line
        }
        x+= 5f //move to next colum


        if (x >= pageInfo.pageWidth) { // Check if next column exceeds page width
            x = 40f // Move to the beginning of the next row
        }

        if (day % 7 == 0) {
            x = 40f // Move to the beginning of the next row
           // y += 130 // Adjust y-coordinate for the next row
              y += 110 // Adjust y-coordinate for line
            canvas.drawLine(25f, y, 1075f, y, paint)//horizontal line
            y += 20 // Adjust y-coordinate for the next row
        }
    }
    canvas.drawText("Legend: ", 25f, 780f, titlePaint)
    canvas.drawText("O1 = Opener 1 | C1 = Closer 1 | W1= Weekend Worker 1 | E1= Extra Worker 1 | (O) = Opener Training ", 145f, 767f, paint2)
    canvas.drawText("O2 = Opener 2 | C2 = Closer 2 | W2= Weekend Worker 1 | E2= Extra Worker 2 | (C) = Closer   Training ", 145f, 785f, paint2)//(O/C)= opener & closer training
    canvas.drawText("| (O/C)= Opener & Closer training", 840f, 776f, paint2)


    // Finish the page
    pdfDocument.finishPage(currentPage)

    // Directory where the PDF file will be saved
    val directory = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString())

    if (!directory.exists()) {
        directory.mkdirs()
    }

    val filePath = File(directory, "${currentYearMonth.month.name.toLowerCase().capitalize()}Schedule.pdf")

    try {
        pdfDocument.writeTo(FileOutputStream(filePath))
    } catch (e: IOException) {
        e.printStackTrace()
    }
    pdfDocument.close()
}




data class DayInfo(
    val openingWorker1: String = "",
    val openingWorker2: String = "",
    val closingWorker1: String = "",
    val closingWorker2: String = "",
    val weekendWorker1: String = "",
    val weekendWorker2: String = "",
    val extraWorker: String = "",
    val busyDay: Boolean = false
)

//fun dayData(realmvm: RealmViewModel, dismiss: () -> Unit, day: Int, month: Int){
//}
