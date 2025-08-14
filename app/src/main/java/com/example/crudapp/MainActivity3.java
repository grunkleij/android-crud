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

    Button upbtn,scrollbtn;
    EditText uid, uname, upass;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        // Initialize database
        db = openOrCreateDatabase("studentdb1", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT, pass TEXT)");

        // Initialize views
        uid = findViewById(R.id.upid);
        uname = findViewById(R.id.upname);
        upass = findViewById(R.id.uppass);
        upbtn = findViewById(R.id.update); // ✅ THIS WAS MISSING
        scrollbtn = findViewById(R.id.scrollp);

        scrollbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
                startActivity(intent);
            }
        });

        upbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = uid.getText().toString();
                String name = uname.getText().toString();
                String pass = upass.getText().toString();

                try {
                    String query = "UPDATE students SET name = '" + name + "', pass = '" + pass + "' WHERE id = " + id;
                    db.execSQL(query);
                    Toast.makeText(MainActivity3.this, "Updated successfully", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(MainActivity3.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
