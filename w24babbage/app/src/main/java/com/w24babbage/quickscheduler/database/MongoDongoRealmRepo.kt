package com.w24babbage.quickscheduler.database

import android.util.Log
import com.w24babbage.quickscheduler.models.Employee
import com.w24babbage.quickscheduler.models.Schedule
import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.mongodb.kbson.ObjectId

class MongoDongoRealmRepo(val realm: Realm) : MongoRepository{
    override fun getData(): Flow<List<Schedule>> {
        return realm.query<Schedule>().asFlow().map { it.list}
    }

    override fun filterData(name: String): Flow<List<Schedule>> {
        return realm.query<Schedule>(query = "name CONTAINS[c] $0", name).asFlow().map { it.list }
    }

    override suspend fun insertSchedule(schedule: Schedule) {
        realm.write { copyToRealm(schedule) }
    }

    override suspend fun updateSchedule(schedule: Schedule) {
        realm.write {
            val queriedPerson = query<Schedule>(query = "_id == $0", schedule._id).first().find()
            queriedPerson?.date = schedule.date
        }
    }

    override suspend fun deleteSchedule(id: ObjectId) {
        realm.write {
            val schedule = query<Schedule>(query = "_id == $0", id).first().find()
            try {
                schedule?.let { delete(it) }
            } catch (e: Exception) {
                Log.d("MongoDongoRealmRepo", "${e.message}")
            }
        }
    }

}