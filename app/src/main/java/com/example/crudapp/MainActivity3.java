package com.example.crudapp;

import android.os.Bundle;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.database.Cursor;

import java.util.List;

public class MainActivity3 extends AppCompatActivity {

    Button upbtn;
    EditText uid;
    EditText uname;
    EditText upass;

    SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);


        db = openOrCreateDatabase("studentdb1",MODE_PRIVATE,null);
        db.execSQL("create table if not exists studentS (id INTEGER primary key AUTOINCREMENT, name text, email text, pass text)");

        uid = findViewById(R.id.upid);
        uname = findViewById(R.id.upname);
        upass = findViewById(R.id.uppass);

        upbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id= uid.getText().toString();
                String name = uid.getText().toString();
                String pass = uid.getText().toString();

                String query = "update students set name = '"+name+"', '"+pass+"' where id = "+id;
                db.execSQL(query);

                Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
                startActivity(intent);
            }
        });



    }
}