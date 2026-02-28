package com.w24babbage.quickscheduler.database

import com.w24babbage.quickscheduler.models.Employee
import com.w24babbage.quickscheduler.models.Schedule
import kotlinx.coroutines.flow.Flow
import org.mongodb.kbson.ObjectId

interface RealmRepository {
    fun getData(): Flow<List<Employee>>
    fun filterData(name: String): Flow<List<Employee>>
    suspend fun insertPerson(person: Employee)
    suspend fun updatePerson(person: Employee)
    suspend fun deletePerson(id: ObjectId)
}

interface MongoRepository{
    fun getData(): Flow<List<Schedule>>
    fun filterData(name:String): Flow<List<Schedule>>
    suspend fun insertSchedule(schedule:Schedule)
    suspend fun updateSchedule(schedule:Schedule)
    suspend fun deleteSchedule(id: ObjectId)
}