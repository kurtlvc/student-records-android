package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            val dao = getInstance(context).studentDao()
                            dao.insert(Student(name = "Alice Smith", course = "Mobile Programming 1", yearLevel = 1))
                            dao.insert(Student(name = "Bob Johnson", course = "Information Technology", yearLevel = 2))
                            dao.insert(Student(name = "Charlie Brown", course = "Computer Engineering", yearLevel = 3))
                            dao.insert(Student(name = "Diana Prince", course = "Information Management 2", yearLevel = 4))
                            dao.insert(Student(name = "Evan Wright", course = "Software Engineering", yearLevel = 2))
                        }
                    }
                })
                .build().also { INSTANCE = it }
            }
    }
}
