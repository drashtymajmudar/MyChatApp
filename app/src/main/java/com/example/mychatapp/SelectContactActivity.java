package com.example.mychatapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;

import Classes.User;

public class SelectContactActivity extends AppCompatActivity {

    Button btnAddContact, btnStartChat;
    EditText etFirstName;
    ContactDatabaseHelper dbInstance;
    User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_contact);

        setReferences();
    }

    private void setReferences() {
        user=(User)getIntent().getSerializableExtra("user");
        btnAddContact = (Button) findViewById(R.id.btnAddContact);
        btnStartChat = (Button) findViewById(R.id.btnStartChat);
        etFirstName = (EditText) findViewById(R.id.etFirstName);
        dbInstance=new ContactDatabaseHelper(this);
    }
}