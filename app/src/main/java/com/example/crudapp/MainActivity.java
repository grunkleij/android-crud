package com.example.crudapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.database.sqlite.SQLiteDatabase;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txt;
    EditText mail;
    EditText password;
    Button btn;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn = findViewById( R.id.button);
        txt = findViewById(R.id.editTextText);
        mail = findViewById(R.id.email);
        password = findViewById(R.id.password);
        db = openOrCreateDatabase("studentdb1",MODE_PRIVATE,null);
        db.execSQL("create table if not exists students (id INTEGER primary key AUTOINCREMENT, name text, email text, pass text)");



        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = txt.getText().toString();
                String email = mail.getText().toString();
                String pass = password.getText().toString();
//                Toast.makeText(MainActivity.this, "name \t"+ name+ "\temail\t"+email+ "\t password\t "+pass, Toast.LENGTH_SHORT).show();
                String query = "INSERT INTO students(name, email, pass) VALUES('" + name + "', '" + email + "', '" + pass + "')";
                db.execSQL(query);
                Intent intent = new Intent(MainActivity.this,MainActivity2.class);
                Toast.makeText(MainActivity.this, "Inserted", Toast.LENGTH_SHORT).show();
                startActivity(intent);
            }
        });
    }
}