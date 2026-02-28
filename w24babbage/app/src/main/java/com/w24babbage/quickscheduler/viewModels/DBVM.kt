//package com.w24babbage.quickscheduler.viewModels
//
//import android.app.Application
//import androidx.compose.runtime.State
////import androidx.compose.runtime.State
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.AndroidViewModel
//import androidx.lifecycle.LiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.w24babbage.quickscheduler.models.Employee
//import kotlinx.coroutines.launch
//
//import androidx.lifecycle.viewModelScope
//import com.w24babbage.quickscheduler.database.EmployeeRepository
//import kotlinx.coroutines.launch
//
//class DBVM(private val repository: EmployeeRepository) : ViewModel() {
//
//    var allEmployees: State<List<Employee>> = mutableStateOf(emptyList())
//
//    init {
//        viewModelScope.launch {
////            val emp = repository.getAllEmployees()
////            for (em in emp) {
////                allEmployees.value = allEmployees.value
////            }
//        }
//    }
//
//    suspend fun getAllEmployees(): List<Employee> {
//        // Optional: If UI needs direct access (less recommended)
//        return repository.getAllEmployees()
//    }
//
//    suspend fun insertEmployee(employee: Employee) {
//        repository.insertEmployee(employee)
//        // Update state after successful insertion (optional)
////        allEmployees.value = repository.getAllEmployees()
//    }
//
//}
