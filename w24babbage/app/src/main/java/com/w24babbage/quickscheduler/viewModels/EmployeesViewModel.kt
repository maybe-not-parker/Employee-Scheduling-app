package com.w24babbage.quickscheduler.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.w24babbage.quickscheduler.models.Employee

class EmployeesViewModel: ViewModel() {

    var employees by mutableStateOf(emptyList<Employee>())
        private set

    fun addEmployee(employee: Employee) {
        employees = employees + employee
    }

    fun  updateWithDB(employee: Employee) {
        employees = employees + employee
    }
    fun updateEmployee(employee: Employee) {
        var idx = 0
        for (mem in employees) {
            if (mem._id == employee._id) {
                employees = employees - mem
                employees = employees + employee
                break
            }
            idx += 1
        }

    }
}