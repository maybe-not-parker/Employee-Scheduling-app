package com.w24babbage.quickscheduler.models

//import androidx.room.*
import androidx.compose.runtime.mutableStateOf
import io.realm.kotlin.ext.realmListOf
import io.realm.kotlin.types.EmbeddedRealmObject
import io.realm.kotlin.types.RealmInstant
import io.realm.kotlin.types.RealmList
import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.Ignore
import io.realm.kotlin.types.annotations.Index
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId
import java.util.UUID

//@Entity(tableName = "employee_table")
class Employee: RealmObject {
//    @io.realm.kotlin.types.annotations.PrimaryKey
    @PrimaryKey
    var _id: ObjectId = ObjectId.invoke()
    var firstName: String = ""
    var lastName: String = ""
    var email: String = ""
    var phoneNumber: String = ""
    var isTrained: Boolean = false
    var isActive: Boolean = false
    var sunMorning: Boolean = false
    var sunEvening: Boolean = false
    var monMorning: Boolean = false
    var monEvening: Boolean = false
    var tueMorning: Boolean = false
    var tueEvening: Boolean = false
    var wedMorning: Boolean = false
    var wedEvening: Boolean = false
    var thuMorning: Boolean = false
    var thuEvening: Boolean = false
    var friMorning: Boolean = false
    var friEvening: Boolean = false
    var satMorning: Boolean = false
    var satEvening: Boolean = false
    var opener: Boolean = false
    var closer: Boolean = false
    @Ignore
    var morningAvailability: List<Boolean> = listOf<Boolean>(sunMorning, monMorning, tueMorning, wedMorning, thuMorning, friMorning, satMorning)
    @Ignore
    var eveningAvailability: List<Boolean> = listOf<Boolean>(sunEvening, monEvening, tueEvening, wedEvening, thuEvening, friEvening, satEvening)
}

class Schedule: RealmObject{
    @PrimaryKey
    var _id: ObjectId = ObjectId.invoke()
    //var opener1: Employee? = null//Employee = Employee()//RealmList<Employee> = realmListOf()
    var opener1: Employee? = null
    var opener2: Employee? = null
    var closer1: Employee? = null
    var closer2: Employee? = null
    var extra1: Employee? = null
    var extra2: Employee? = null
    var date: Int = 0
    var month: Int = 0
    var busyDay: Boolean = false
    var weekend1: Employee? = null
    var weekend2: Employee? = null
    var isBlue: Boolean = false
}