package com.example.contactlist

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.contactlist.model.App
import com.example.contactlist.model.Contact

class MainActivity : AppCompatActivity() {

    private lateinit var rvMain: RecyclerView
    private lateinit var adapter: MainAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val contacts = mutableListOf<Contact>()

        rvMain = findViewById(R.id.rv_main)
        rvMain.layoutManager = LinearLayoutManager(this)
        adapter = MainAdapter(contacts) { contact ->
            showOptionsDialog(contact)
        }
        rvMain.adapter = adapter

        val fab = findViewById<View>(R.id.fab_add)
        fab.setOnClickListener {
            val intent = Intent(this, ContactFormActivity::class.java)
            startActivity(intent)
        }

    }

    override fun onResume() {
        super.onResume()

        Thread {
            val app = application as App
            val contacts = app.db.contactDao().getAll()

            runOnUiThread {
                adapter.updateList(contacts)
            }

        }.start()
    }

    private inner class MainAdapter(
        private val contacts: MutableList<Contact>,
        private val onItemLongClick: (Contact) -> Unit
    ) : RecyclerView.Adapter<MainAdapter.MainViewHolder>() {

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): MainViewHolder {
            val view = layoutInflater.inflate(R.layout.main_item, parent, false)
            return MainViewHolder(view)
        }

        override fun onBindViewHolder(
            holder: MainViewHolder,
            position: Int
        ) {
            val itemCurrent = contacts[position]
            holder.bind(itemCurrent)
        }

        override fun getItemCount(): Int {
            return contacts.size
        }

        private inner class MainViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

            val name: TextView = itemView.findViewById(R.id.tv_name)
            val phone: TextView = itemView.findViewById(R.id.tv_phone)
            val email: TextView = itemView.findViewById(R.id.tv_email)

            fun bind(item: Contact) {
                name.text = item.name
                phone.text = item.phone
                email.text = item.email

                itemView.setOnLongClickListener {
                    onItemLongClick(item)
                    true
                }

            }

        }

        fun updateList(newList: List<Contact>) {
            contacts.clear()
            contacts.addAll(newList)
            notifyDataSetChanged()
        }

    }

    private fun showOptionsDialog(contact: Contact) {
        val options = arrayOf("Editar", "Excluir")
        AlertDialog.Builder(this)
            .setTitle("O que deseja fazer com ${contact.name}?")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> {
                        val intent = Intent(this, ContactFormActivity::class.java)
                        intent.putExtra("contact_id", contact.id)
                        startActivity(intent)
                    }

                    1 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Excluir")
                            .setMessage("Tem certeza que deseja apagar ${contact.name}?")
                            .setPositiveButton("Sim") { _, _ ->
                                deleteContact(contact)
                            }
                            .setNegativeButton("Não", null)
                            .show()
                    }
                }
            }
            .show()
    }

    private fun deleteContact(contact: Contact) {
        Thread {
            val app = application as App
            val dao = app.db.contactDao()
            dao.delete(contact)
            val updatedList = dao.getAll()

            runOnUiThread {
                adapter.updateList(updatedList)

                Toast.makeText(this, "Contato excluído com sucesso!", Toast.LENGTH_SHORT).show()
            }

        }.start()
    }


}