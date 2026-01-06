package com.example.contactlist.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ContactDao {

    @Insert
    fun insert(contact: Contact)

    @Query("SELECT * FROM Contact")
    fun getAll(): List<Contact>

    @Query("SELECT * FROM Contact WHERE id = :id")
    fun getById(id: Int): Contact

    @Delete
    fun delete(contact: Contact)

    @Update
    fun update(contact: Contact)

}