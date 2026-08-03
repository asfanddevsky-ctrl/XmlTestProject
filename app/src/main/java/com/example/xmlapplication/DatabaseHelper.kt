package com.example.xmlapplication


import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context)
    : SQLiteOpenHelper(context, "StudentDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            "CREATE TABLE students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
    }

    // Save Student
    fun saveStudent(name: String) {

        val db = writableDatabase

        val values = ContentValues()
        values.put("name", name)

        db.insert("students", null, values)
    }

    // Get All Students
    fun getStudents(): String {

        val db = readableDatabase

        val cursor = db.rawQuery("SELECT * FROM students", null)

        var result = ""

        while (cursor.moveToNext()) {

            result += cursor.getString(1) + "\n"

        }

        cursor.close()

        return result
    }
}