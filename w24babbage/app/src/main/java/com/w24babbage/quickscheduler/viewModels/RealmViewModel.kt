package com.plcoding.realmguide

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.w24babbage.quickscheduler.models.Employee
import com.w24babbage.quickscheduler.models.Schedule
import com.w24babbage.quickscheduler.screens.addEmployeeviewModel
import com.w24babbage.quickscheduler.screens.addScheduleViewModel
import com.w24babbage.quickscheduler.screens.updateEmployeeViewModel
import io.realm.kotlin.UpdatePolicy
import io.realm.kotlin.ext.query
import io.realm.kotlin.ext.realmListOf
import io.realm.kotlin.types.RealmList
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class RealmViewModel: ViewModel() {

    private val realm = MyApplication.realm

    val members = realm
        .query<Employee>()
        .asFlow()
        .map { results ->
            results.list.toList()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            emptyList()
        )
    val scheduleMembers = realm
        .query<Schedule>()
        .asFlow()
        .map { results ->
            results.list.toList()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            emptyList()
        )

    fun insertEmployee(
        firstName: String,
        lastName: String,
        sunMorning: Boolean,
        sunEvening: Boolean,
        monMorning: Boolean,
        monEvening: Boolean,
        tueMorning: Boolean,
        tueEvening: Boolean,
        wedMorning: Boolean,
        wedEvening: Boolean,
        thuMorning: Boolean,
        thuEvening: Boolean,
        email: String,
        phone: String,
        isActive: Boolean,
        isTrained: Boolean,
        friMorning: Boolean,
        friEvening: Boolean,
        satMorning: Boolean,
        satEvening: Boolean,
        opener: Boolean,
        closer: Boolean
    ) {
        viewModelScope.launch {
            realm.write {
                val employee = Employee().apply {
                    this.firstName = firstName
                    this.lastName = lastName
                    this.sunMorning = sunMorning
                    this.sunEvening = sunEvening
                    this.email = email
                    this.phoneNumber = phone
                    this.isActive = isActive
                    this.isTrained = isTrained
                    this.monMorning = monMorning
                    this.monEvening = monEvening
                    this.opener = opener
                    this.closer = closer
                    this.tueMorning = tueMorning
                    this.tueEvening = tueEvening
                    this.wedMorning = wedMorning
                    this.wedEvening = wedEvening
                    this.thuMorning = thuMorning
                    this.thuEvening = thuEvening
                    this.friMorning = friMorning
                    this.friEvening = friEvening
                    this.satMorning = satMorning
                    this.satEvening = satEvening
                }

                copyToRealm(employee, updatePolicy = UpdatePolicy.ALL)
            }
        }
    }

    fun updateEmployee(
        firstName: String,
        lastName: String,
        sunMorning: Boolean,
        sunEvening: Boolean,
        monMorning: Boolean,
        monEvening: Boolean,
        tueMorning: Boolean,
        tueEvening: Boolean,
        wedMorning: Boolean,
        wedEvening: Boolean,
        thuMorning: Boolean,
        thuEvening: Boolean,
        email: String,
        phone: String,
        isActive: Boolean,
        isTrained: Boolean,
        friMorning: Boolean,
        friEvening: Boolean,
        satMorning: Boolean,
        satEvening: Boolean,
        opener: Boolean,
        closer: Boolean
    ) {
        viewModelScope.launch {
            realm.write {
                val liveEmployee = query<Employee>("_id == $0", updateEmployeeViewModel.selectedEmployee!!._id).find().first()
                liveEmployee.firstName = firstName
                liveEmployee.lastName = lastName
                liveEmployee.sunMorning = sunMorning
                liveEmployee.sunEvening = sunEvening
                liveEmployee.email = email
                liveEmployee.phoneNumber = phone
                liveEmployee.isActive = isActive
                liveEmployee.isTrained = isTrained
                liveEmployee.monMorning = monMorning
                liveEmployee.monEvening = monEvening
                liveEmployee.tueMorning = tueMorning
                liveEmployee.tueEvening = tueEvening
                liveEmployee.wedMorning = wedMorning
                liveEmployee.wedEvening = wedEvening
                liveEmployee.thuMorning = thuMorning
                liveEmployee.thuEvening = thuEvening
                liveEmployee.friMorning = friMorning
                liveEmployee.friEvening = friEvening
                liveEmployee.opener = opener
                liveEmployee.closer = closer
                liveEmployee.satMorning = satMorning
                liveEmployee.satEvening = satEvening
//                copyToRealm(liveEmployee, updatePolicy = UpdatePolicy.ALL)
            }
        }
    }
    fun insertSchedule(
        //opener1: String,
        opener1: Employee?,
        opener2: Employee?,
        closer1: Employee?,
        closer2: Employee?,
        extra1: Employee?,
        extra2: Employee?,
        date: Int,
        month: Int,
        busyDay: Boolean,
        weekend1: Employee?,
        weekend2: Employee?,
        isBlue: Boolean

    ){
        viewModelScope.launch{
            realm.write {
                val tempOpener1 = opener1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempOpener2 = opener2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempCloser1 = closer1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempCloser2 = closer2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempExtra1 = extra1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempExtra2 = extra2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempWeekend1 = weekend1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempWeekend2 = weekend2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}

                val schedule = Schedule().apply{
                    this.opener1 = tempOpener1
                    this.opener2 = tempOpener2
                    this.closer1 = tempCloser1
                    this.closer2 = tempCloser2
                    this.extra1 = tempExtra1
                    this.extra2 = tempExtra2
                    this.date = date
                    this.month = month
                    this.busyDay = busyDay
                    this.weekend1 = tempWeekend1
                    this.weekend2 = tempWeekend2
                    this.isBlue = isBlue
                }
                copyToRealm(schedule, updatePolicy = UpdatePolicy.ALL)
            }
        }
    }
    fun updateSchedule(
        opener1: Employee?,
        //opener1: String,
        opener2: Employee?,
        closer1: Employee?,
        closer2: Employee?,
        extra1: Employee?,
        extra2: Employee?,
        date: Int,
        month: Int,
        busyDay: Boolean,
        weekend1: Employee?,
        weekend2: Employee?,
        isBlue: Boolean
    ){
        viewModelScope.launch{
            realm.write{
                val liveSchedule = query<Schedule>("_id == $0", addScheduleViewModel.selectedDate!!._id).find().first()
                val tempOpener1 = opener1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempOpener2 = opener2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempCloser1 = closer1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempCloser2 = closer2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempExtra1 = extra1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempExtra2 = extra2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempWeekend1 = weekend1?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}
                val tempWeekend2 = weekend2?.let{query<Employee>("_id == $0", it._id).find().firstOrNull()}

                liveSchedule.opener1 = tempOpener1
                liveSchedule.opener2 = tempOpener2
                liveSchedule.closer1 = tempCloser1
                liveSchedule.closer2 = tempCloser2
                liveSchedule.extra1 = tempExtra1
                liveSchedule.extra2 = tempExtra2
                liveSchedule.date = date
                liveSchedule.month = month
                liveSchedule.busyDay = busyDay
                liveSchedule.weekend1 = tempWeekend1
                liveSchedule.weekend2 = tempWeekend2
                liveSchedule.isBlue = isBlue
            }
        }
    }

}