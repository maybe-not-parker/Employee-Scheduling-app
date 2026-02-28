package com.w24babbage.quickscheduler.viewModels

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
//import androidx.room.Room
//import com.w24babbage.quickscheduler.database.MembersDatabase
import com.w24babbage.quickscheduler.models.Employee
import java.lang.reflect.Member
import java.time.DayOfWeek

class AddEmployeeViewModel: ViewModel() {
    var firstName by mutableStateOf("")
        private set
    var lastName by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var phoneNumber by mutableStateOf("")
        private set
    var isTrained by mutableStateOf(value = false)
        private set
    var isActive by mutableStateOf(value = false)
        private set

    var isValidFirstName by mutableStateOf(value=false)

    var isValidForm by mutableStateOf(value=false)

    var isValidLastName by mutableStateOf(value=false)

    var isValidEmail by mutableStateOf(value = false)

    var isValidPhone by mutableStateOf(value = false)

    var role by mutableStateOf("")
        private set

    var roleMenueIsExpanded by mutableStateOf(false)
        private set

    var sunMorning by mutableStateOf(value = false)
        private set
    var sunAfternoon by mutableStateOf(value = false)
        private set
    var monMorning by mutableStateOf(value = false)
        private set

    var monAfternoon by mutableStateOf(value = false)
        private set
    var tueMorning by mutableStateOf(value = false)
        private set
    var tueAfternoon by mutableStateOf(value = false)
        private set
    var wedMorning by mutableStateOf(value = false)
        private set

    var wedAfternoon by mutableStateOf(value = false)
        private set

    var thuMorning by mutableStateOf(value = false)
        private set

    var thuAfternoon by mutableStateOf(value = false)
        private set

    var friMorning by mutableStateOf(value = false)
        private set

    var friAfternoon by mutableStateOf(value = false)
        private set

    var satMorning by mutableStateOf(value = false)
        private set

    var satAfternoon by mutableStateOf(value = false)
        private set

    var opener by mutableStateOf(value = false)
        private set

    var closer by mutableStateOf(value = false)
        private set

    val daysMap = mapOf(
        0 to DayOfWeek.SUNDAY,
        1 to DayOfWeek.MONDAY,
        2 to DayOfWeek.TUESDAY,
        3 to DayOfWeek.WEDNESDAY,
        4 to DayOfWeek.THURSDAY,
        5 to DayOfWeek.FRIDAY,
        6 to DayOfWeek.SATURDAY
    )


    fun updateFirstName(input: String) {
        val nameRegex = "^(?:[a-zA-ZÀ-ÿ'-]+\\s?)?$"
        if (input.matches(nameRegex.toRegex()) && input.length <= 10) {
            firstName = input
        }
        isValidFirstName = firstName.matches(nameRegex.toRegex()) && input.length != 0
        isValidForm = isValidEmail && isValidFirstName && isValidLastName && isValidPhone
    }

    fun updateLastName(input: String) {
        val nameRegex = "^(?:[a-zA-ZÀ-ÿ'-]+\\s?)?$"
        if (input.matches(nameRegex.toRegex()) && input.length <= 10) {
            lastName = input
        }
        isValidLastName = lastName.matches(nameRegex.toRegex()) && input.length != 0
        isValidForm = isValidEmail && isValidFirstName && isValidLastName && isValidPhone
    }



    fun updateRole(input: String) {
        role = input
    }

    fun updateRoleMenueIsExpanded(input: Boolean) {
        this.roleMenueIsExpanded = input
    }

    fun updateOpener(input: Boolean) {
        opener = input
    }

    fun updateCloser(input: Boolean) {
        closer = input
    }

    fun updateTimeFor(day: Int, morning: Boolean, afterNoon: Boolean) {
        if (day == 0) {
            sunMorning = morning
            sunAfternoon = afterNoon
        } else if (day == 1) {
            monMorning = morning
            monAfternoon = afterNoon
        } else if (day == 2) {
            tueMorning = morning
            tueAfternoon = afterNoon
        } else if (day == 3) {
            wedMorning = morning
            wedAfternoon = afterNoon
        } else if (day == 4) {
            thuMorning = morning
            thuAfternoon = afterNoon
        } else if (day == 5) {
            friMorning = morning
            friAfternoon = afterNoon
        } else if (day == 6) {
            satMorning = morning
            satAfternoon = afterNoon
        }
    }

    fun morningFor(day: Int): Boolean {
        if (day == 0) {
            return sunMorning
        }
        if (day == 1) {
            return monMorning
        }
        if (day == 2) {
            return tueMorning
        }
        if (day == 3) {
            return wedMorning
        }
        if (day == 4) {
            return thuMorning
        }
        if (day == 5) {
            return friMorning
        }
        if (day == 6) {
            return satMorning
        }
        return false
    }

    fun afterNoonFor(day: Int): Boolean {
        if (day == 0) {
            return sunAfternoon
        }
        if (day == 1) {
            return monAfternoon
        }
        if (day == 2) {
            return tueAfternoon
        }
        if (day == 3) {
            return wedAfternoon
        }
        if (day == 4) {
            return thuAfternoon
        }
        if (day == 5) {
            return friAfternoon
        }
        if (day == 6) {
            return satAfternoon
        }
        return false
    }

    fun prepare() {
        firstName = ""
        lastName = ""
        sunMorning = false
        sunAfternoon = false
        monMorning = false
        monAfternoon = false
        tueMorning = false
        tueAfternoon = false
        wedMorning = false
        wedAfternoon = false
        thuMorning = false
        thuAfternoon = false
        friMorning = false
        friAfternoon = false
        satMorning = false
        opener = false
        closer = false
        isActive = false
        isTrained = false
        satAfternoon = false
    }

    fun updateIsTrained(input: Boolean) {
        isTrained = input
    }

    fun updateIsActive(input: Boolean) {
        isActive = input
    }

    fun updateEmail(input: String) {
        email = input
        val emailRegex = "^[A-Za-z](.*)([@]{1})(.{1,})(\\.)(.{1,})"
        isValidEmail = email.matches(emailRegex.toRegex())
        isValidForm = isValidEmail && isValidFirstName && isValidLastName && isValidPhone
    }

    fun updatePhone(input: String) {
        phoneNumber = input
        val phoneRegex = "^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$"
        isValidPhone = phoneNumber.toString().matches(phoneRegex.toRegex())
        isValidForm = isValidEmail && isValidFirstName && isValidLastName && isValidPhone
    }

    fun createEmployee(): Employee {
        return Employee(
//            firstName = firstName,
//            lastName = lastName,
//            sunMorning = sunMorning,
//            sunEvening = sunAfternoon,
//            monMorning = monMorning,
//            monEvening = monAfternoon,
//            tueMorning = tueMorning,
//            tueEvening = tueAfternoon,
//            wedMorning = wedMorning,
//            wedEvening = wedAfternoon,
//            thuMorning = thuMorning,
//            thuEvening = thuAfternoon,
//            friMorning = friMorning,
//            friEvening = friAfternoon,
//            satMorning = satMorning,
//            satEvening = satAfternoon
        )
    }
}