package com.example.free;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    //Attribute
    //Event Source
    Button clickMeButton;

    Button addNoteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );

            return insets;
        });

        clickMeButton = findViewById(R.id.button1);
        addNoteButton = findViewById(R.id.button2);
        //  clickMeButton.setOnApplyWindowInsetsListener(new View().);
        clickMeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                System.out.println("click");
                Intent clickMe = new Intent(MainActivity.this, ClickActivity.class);
                startActivity(clickMe);
            }
        });
        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent addNote = new Intent(MainActivity.this, AddNoteActivity.class);
                startActivity(addNote);
            }
        });


        /*User user1 = new User();
        user1.setUserId("6812247018");
        user1.setUsername("PHAT");
        user1.setEmail("phat@gmail.com");
        user1.setPassword("123456");
        user1.login();
        TextNote note1 = new TextNote();
        note1.setTitle("LAB4");
        note1.setCreatedDate("20/07/2026");
        note1.setContent("Class");
        CheckListNote list1 = new CheckListNote();
        list1.setTitle("Task PHAT");
        list1.setCreatedDate("20/07/2026");
        list1.addItem("Program");
        list1.getSummary();
        UserNote userNote1 = new UserNote();
        userNote1.setUser(user1);
        userNote1.setNote(note1);
        userNote1.showNote();

         */
    }

}