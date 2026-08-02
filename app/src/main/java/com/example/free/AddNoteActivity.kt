package com.example.free

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Date


class AddNoteActivity : AppCompatActivity() {
    var title: EditText? = null
    var content: EditText? = null
    var addButton: Button? = null
    var showNote: TextView? = null

    var username: EditText? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_add_note)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
        title = findViewById<EditText?>(R.id.editTextText2)
        content = findViewById<EditText?>(R.id.editTextText3)
        addButton = findViewById<Button?>(R.id.button2)
        showNote = findViewById<TextView?>(R.id.textView5)
        username = findViewById(R.id.editTextUser)

        addButton!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View?) {
                val strOfTtitle = title!!.getText().toString()
                val strOfcontent = content!!.getText().toString()
                val strOfDate = Date().toString()
                val strUser = username!!.text.toString()

                val note1 = TextNote()
                note1.setTitle(strOfTtitle)
                note1.setContent(strOfcontent)
                note1.setTextContent()
                note1.setCreatedDate(strOfDate)

                val user = User()
                user.setUsername(strUser)


                val userNote = UserNote()
                userNote.setUser(user)
                userNote.setNote(note1)

                showNote!!.text = userNote.showNote()
            }
        })
    }
}