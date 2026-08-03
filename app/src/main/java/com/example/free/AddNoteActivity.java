package com.example.free;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteActivity extends AppCompatActivity {

    EditText title;
    EditText content;
    EditText username;
    Button addButton;
    TextView showNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        title = findViewById(R.id.editTextText2);
        content = findViewById(R.id.editTextText3);
        username = findViewById(R.id.editTextUser);
        addButton = findViewById(R.id.button2);
        showNote = findViewById(R.id.textView5);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String strOfTitle = title.getText().toString();
                String strOfContent = content.getText().toString();
                String strOfDate = new Date().toString();
                String strUser = username.getText().toString();

                TextNote note1 = new TextNote();
                note1.setTitle(strOfTitle);
                note1.setContent(strOfContent);
                note1.setTextContent();
                note1.setCreatedDate(strOfDate);

                User user = new User();
                user.setUsername(strUser);

                UserNote userNote = new UserNote();
                userNote.setUser(user);
                userNote.setNote(note1);

                showNote.setText(userNote.showNote());
            }
        });
    }
}