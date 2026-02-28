//package com.w24babbage.quickscheduler.database
//
//import AppDatabase
//import com.w24babbage.quickscheduler.models.Employee
//
//
//class EmployeeRepository(private val database: AppDatabase) {
//
//    suspend fun insertEmployee(employee: Employee) {
//        database.employeeDao().insert(employee)
//    }
//
//    suspend fun getAllEmployees(): List<Employee> {
//        return database.employeeDao().getAllEmployees()
//    }
//
//}
//
