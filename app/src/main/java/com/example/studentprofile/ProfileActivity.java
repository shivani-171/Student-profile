package com.example.studentprofile;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvName, tvClass, tvRollNo, tvEmail, tvPhone;
    Button btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvName = findViewById(R.id.tvName);
        tvClass = findViewById(R.id.tvClass);
        tvRollNo = findViewById(R.id.tvRollNo);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        btnEdit = findViewById(R.id.btnEdit);

        // Get data from EditProfileActivity
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String studentClass = intent.getStringExtra("class");
        String rollNo = intent.getStringExtra("rollNo");
        String email = intent.getStringExtra("email");
        String phone = intent.getStringExtra("phone");

        if (name != null) tvName.setText(name);
        if (studentClass != null) tvClass.setText("Class: " + studentClass);
        if (rollNo != null) tvRollNo.setText("Roll No: " + rollNo);
        if (email != null) tvEmail.setText("Email: " + email);
        if (phone != null) tvPhone.setText("Phone: " + phone);

        btnEdit.setOnClickListener(v -> {
            Intent editIntent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            editIntent.putExtra("name", name);
            editIntent.putExtra("class", studentClass);
            editIntent.putExtra("rollNo", rollNo);
            editIntent.putExtra("email", email);
            editIntent.putExtra("phone", phone);
            startActivity(editIntent);
        });
    }
}