package com.w24babbage.quickscheduler.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import com.w24babbage.quickscheduler.models.Employee
import com.w24babbage.quickscheduler.models.Schedule
import org.mongodb.kbson.ObjectId

class ScheduleViewModel(): ViewModel() {

    var member1MenueIsExpanded by mutableStateOf(false)
        private set

    var member2MenueIsExpanded by mutableStateOf(false)
        private set

    var member3MenueIsExpanded by mutableStateOf(false)
        private set

    var member4MenueIsExpanded by mutableStateOf(false)
        private set

    var member5MenueIsExpanded by mutableStateOf(false)
        private set

    var member6MenueIsExpanded by mutableStateOf(false)
        private set

    var member7MenueIsExpanded by mutableStateOf(false)
        private set

    var member8MenueIsExpanded by mutableStateOf(false)
        private set

    var member9MenueIsExpanded by mutableStateOf(false)
        private set

    var selectedDate: Schedule? = null
    var opener1: Employee? by mutableStateOf(null)
        private set
    var opener2: Employee? by mutableStateOf(null)
        private set
    var closer1: Employee? by mutableStateOf(null)
        private set
    var closer2: Employee? by mutableStateOf(null)
        private set
    var extra1: Employee? by mutableStateOf(null)
        private set
    var extra2: Employee? by mutableStateOf(null)
        private set
    var date by mutableIntStateOf(0)
        private set
    var month by mutableIntStateOf(0)
        private set
    var busyDay by mutableStateOf(value = false)
        private set
    var weekend1: Employee? by mutableStateOf(null)
        private set
    var weekend2: Employee? by mutableStateOf(null)
        private set
    var isBlue by mutableStateOf(value = false)
        private set


    //fun updateOpener1(input: Employee){ //input: Employee
    fun updateOpener1(input: Employee){
        opener1 = input
    }
    fun updateOpener2(input:Employee){
        opener2 = input
    }
    fun updateCloser1(input:Employee){
        closer1 = input
    }
    fun updateCloser2(input:Employee){
        closer2 = input
    }
    fun updateExtra1(input:Employee){
        extra1 = input
    }
    fun updateExtra2(input:Employee){
        extra2 = input
    }
    fun updateDate(input:Int){
        date = input
    }
    fun updateMonth(input:Int){
        month = input
    }
    fun updateBusyDay(input: Boolean){
        busyDay = input
    }
    fun updateWeekend1(input: Employee){
        weekend1 = input
    }
    fun updateWeekend2(input: Employee){
        weekend2 = input
    }
    fun checkIfCorrect(){
        if (opener1 != null/*.isNotEmpty()*/ && opener2 != null
                    && closer1!= null && closer2!= null &&
                    extra1!= null && extra2!= null &&
                    busyDay
        ) {
            isBlue = true
        } else if (!busyDay &&
                    opener1 != null/*.isNotEmpty()*/ && opener2 != null &&
                    closer1!= null && closer2!= null
        ) {
            isBlue = true
        }
        else if (weekend1!= null && weekend2!= null && extra1!= null && busyDay)
        { isBlue = true }

        else if (!busyDay && weekend1!= null && weekend2!= null)
        { isBlue = true }

        else
        { isBlue = false }
    }
    fun flushData() {
        //opener1 = null
        opener1 = null
        opener2 = null
        closer1 = null
        closer2 = null
        extra1 = null
        extra2 = null
        date = 0
        month = 0
        busyDay = false
        weekend1 = null
        weekend2 = null
        isBlue = false
        member1MenueIsExpanded = false
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember1MenueIsExpanded(bool: Boolean) {
        member1MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember2MenueIsExpanded(bool: Boolean) {
        member2MenueIsExpanded = bool
        member1MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember3MenueIsExpanded(bool: Boolean) {
        member3MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member1MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember4MenueIsExpanded(bool: Boolean) {
        member4MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member1MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember5MenueIsExpanded(bool: Boolean) {
        member5MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member1MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember6MenueIsExpanded(bool: Boolean) {
        member6MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member1MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember7MenueIsExpanded(bool: Boolean) {
        member7MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member1MenueIsExpanded = false
        member8MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember8MenueIsExpanded(bool: Boolean) {
        member8MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member1MenueIsExpanded = false
        member9MenueIsExpanded = false
    }

    fun updateMember9MenueIsExpanded(bool: Boolean) {
        member9MenueIsExpanded = bool
        member2MenueIsExpanded = false
        member3MenueIsExpanded = false
        member4MenueIsExpanded = false
        member5MenueIsExpanded = false
        member6MenueIsExpanded = false
        member7MenueIsExpanded = false
        member8MenueIsExpanded = false
        member1MenueIsExpanded = false
    }

    fun getDayData(schedule: Schedule){
        selectedDate = schedule
        opener1 = schedule.opener1
        opener2 = schedule.opener2
        closer1 = schedule.closer1
        closer2 = schedule.closer2
        extra1 = schedule.extra1
        extra2 = schedule.extra2
        date = schedule.date
        month = schedule.month
        busyDay = schedule.busyDay
        weekend1 = schedule.weekend1
        weekend2 = schedule.weekend2
        isBlue = schedule.isBlue
    }
}
