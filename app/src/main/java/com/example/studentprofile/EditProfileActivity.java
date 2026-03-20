package com.example.studentprofile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText etName, etClass, etEmail, etRollNo, etPhone;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etName = findViewById(R.id.etName);
        etClass = findViewById(R.id.etClass);
        etEmail = findViewById(R.id.etEmail);
        etRollNo = findViewById(R.id.etRollNo);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        // Get data from ProfileActivity
        Intent intent = getIntent();
        etName.setText(intent.getStringExtra("name"));
        etClass.setText(intent.getStringExtra("class"));
        etEmail.setText(intent.getStringExtra("email"));
        etRollNo.setText(intent.getStringExtra("rollNo"));
        etPhone.setText(intent.getStringExtra("phone"));

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String studentClass = etClass.getText().toString();
                String email = etEmail.getText().toString();
                String rollNo = etRollNo.getText().toString();
                String phone = etPhone.getText().toString();

                Intent intent = new Intent(EditProfileActivity.this, ProfileActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("class", studentClass);
                intent.putExtra("email", email);
                intent.putExtra("rollNo", rollNo);
                intent.putExtra("phone", phone);
                startActivity(intent);

                finish();
            }
        });
    }
}
