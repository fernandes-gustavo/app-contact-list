package com.example.contactlist

import android.app.Application
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactlist.model.App
import com.example.contactlist.model.Contact

class ContactFormActivity : AppCompatActivity() {

    private lateinit var editName: EditText
    private lateinit var editPhone: EditText
    private lateinit var editEmail: EditText
    private lateinit var btnSave: Button

    private var contactId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_form)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        contactId = intent.getIntExtra("contact_id", 0)

        if (contactId > 0) {
            loadContactData()
        }

        editName = findViewById(R.id.edit_name)
        editPhone = findViewById(R.id.edit_phone)
        editEmail = findViewById(R.id.edit_email)
        btnSave = findViewById(R.id.btn_save_contact)

        editPhone.addTextChangedListener(PhoneMaskWatcher(editPhone))


        btnSave.setOnClickListener {

            if (!validate()) {
                Toast.makeText(this, R.string.validate_error, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val name = editName.text.toString()
            val phone = editPhone.text.toString()
            val email = editEmail.text.toString()

            val contact = Contact(id = contactId, name = name, phone = phone, email = email)

            Thread {
                val app = application as App
                val dao = app.db.contactDao()

                if (contactId > 0) {
                    dao.update(contact)
                } else {
                    dao.insert(contact)
                }
                finish()
            }.start()

        }

    }

    private fun loadContactData() {
        Thread {
            val app = application as App
            val dao = app.db.contactDao()

            val contact = dao.getById(contactId)

            runOnUiThread {
                val editName = findViewById<EditText>(R.id.edit_name)
                val editPhone = findViewById<EditText>(R.id.edit_phone)
                val editEmail = findViewById<EditText>(R.id.edit_email)

                editName.setText(contact.name)
                editPhone.setText(contact.phone)
                editEmail.setText(contact.email)
            }
        }.start()
    }

    fun validate(): Boolean {
        return (editName.text.toString().isNotEmpty()
                && editPhone.text.toString().isNotEmpty())

    }

}