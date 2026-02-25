package com.example.patientinformationapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Output - Reg No: 23ITR087");
        setContentView(R.layout.activity_display);

        TextView tv = findViewById(R.id.tvResult);

        String name = getIntent().getStringExtra("name");
        String age = getIntent().getStringExtra("age");
        String phone = getIntent().getStringExtra("phone");
        String date = getIntent().getStringExtra("date");
        tv.setText("Name: " + name +
                "\nAge: " + age +
                "\nPhone: " + phone +
                "\nDate: " + date);
    }
}