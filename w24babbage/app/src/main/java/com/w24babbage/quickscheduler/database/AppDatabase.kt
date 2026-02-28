//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//import com.w24babbage.quickscheduler.models.Employee
//import com.w24babbage.quickscheduler.room.EmployeeDao
//
//@Database(entities = [Employee::class], version = 1)
//abstract class AppDatabase : RoomDatabase() {
//
//    abstract fun employeeDao(): EmployeeDao
//
//    companion object {
//        private var INSTANCE: AppDatabase? = null
//
//        fun getDatabase(context: Context): AppDatabase {
//            if (INSTANCE == null) {
//                synchronized(AppDatabase::class.java) {
//                    INSTANCE = Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "employee_database")
//                        .build()
//                }
//            }
//            return INSTANCE!!
//        }
//    }
//}
