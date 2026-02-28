package com.w24babbage.quickscheduler.database

import android.util.Log
import com.w24babbage.quickscheduler.models.Employee
import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.mongodb.kbson.ObjectId

class RealmRepo(val realm: Realm) : RealmRepository {
    override fun getData(): Flow<List<Employee>> {
        return realm.query<Employee>().asFlow().map { it.list }
    }

    override fun filterData(name: String): Flow<List<Employee>> {
        return realm.query<Employee>(query = "name CONTAINS[c] $0", name).asFlow().map { it.list }
    }

    override suspend fun insertPerson(person: Employee) {
        realm.write { copyToRealm(person) }
    }

    override suspend fun updatePerson(person: Employee) {
        realm.write {
            var queriedPerson = query<Employee>(query = "_id == $0", person._id).first().find()
            queriedPerson = person
        }
    }

    override suspend fun deletePerson(id: ObjectId) {
        realm.write {
            val person = query<Employee>(query = "_id == $0", id).first().find()
            try {
                person?.let { delete(it) }
            } catch (e: Exception) {
                Log.d("RealmRepo", "${e.message}")
            }
        }
    }
}