package com.example.firstassignment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView welcome ,login,name,phone,Email,Address,collage,pass;

    EditText edtname,edtphone,edtEmail,edtAddress,edtcollage,edtpass;

    Button btnlogin;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        welcome = findViewById(R.id.welcome);
        login = findViewById(R.id.login);
        name = findViewById(R.id.name);
        phone = findViewById(R.id.phone);
        Email = findViewById(R.id.Email);
        Address = findViewById(R.id.Address);
        collage =  findViewById(R.id.collage);
        pass = findViewById(R.id.pass);
        edtname = findViewById(R.id.edtname);
        edtphone = findViewById(R.id.edtphone);
        edtEmail = findViewById(R.id.edtEmail);
        edtAddress = findViewById(R.id.edtAddress);
        edtcollage = findViewById(R.id.edtcollage);
        edtpass = findViewById(R.id.edtpass);
        btnlogin = findViewById(R.id.btnlogin);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!edtname.getText().toString().isEmpty()&&
                !edtcollage.getText().toString().isEmpty()&&
                !edtpass.getText().toString().isEmpty()&&
                !edtEmail.getText().toString().isEmpty()&&
                !edtAddress.getText().toString().isEmpty()&&
                !edtphone.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this,
                            "Login Success",
                            Toast.LENGTH_LONG).show();
                } else {

                    Toast.makeText(MainActivity.this,
                            "Login unsucccess",
                            Toast.LENGTH_LONG).show();
                }
            }
        });


    }
}