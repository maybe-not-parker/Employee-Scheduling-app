package com.plcoding.realmguide

import android.app.Application
import com.w24babbage.quickscheduler.models.Employee
import com.w24babbage.quickscheduler.models.Schedule
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

class MyApplication: Application() {

    companion object {
        lateinit var realm: Realm
    }

    override fun onCreate() {
        super.onCreate()
        realm = Realm.open(
            configuration = RealmConfiguration.create(
                schema = setOf(
                    Employee::class, Schedule::class
                )
            )
        )
    }
}