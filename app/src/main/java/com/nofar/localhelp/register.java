package com.nofar.localhelp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import services.DatabaseService;

public class register extends AppCompatActivity {


    EditText etId,etFirstName,etLastName,etPhone,etEmail,etPassword;

   String id, firstName, lastName ,phone ,email,password;

    Button bthReg;

    DatabaseService databaseService;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        databaseService = DatabaseService.getInstance();
        initViews();
    }

    private void initViews() {
    }



}

