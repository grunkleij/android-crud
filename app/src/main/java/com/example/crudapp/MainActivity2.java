package com.example.crudapp;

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

public class MainActivity2 extends AppCompatActivity {

    SQLiteDatabase db;
    Button btn;
    TextView txtv;

    Button delbtn;

    Button upbtn;
    EditText deltext;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        btn = findViewById(R.id.button2);
        txtv = findViewById(R.id.textView);
        delbtn= findViewById(R.id.button3);
        deltext = findViewById(R.id.delname);
        upbtn = findViewById(R.id.upgo);


        db = openOrCreateDatabase("studentdb1",MODE_PRIVATE,null);
        db.execSQL("create table if not exists studentS (id INTEGER primary key AUTOINCREMENT, name text, email text, pass text)");
        refresh();
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                refresh();
            }


        });

        delbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = deltext.getText().toString();
                String query = "delete from students where name = '"+name+"'";
                db.execSQL(query);
                refresh();
            }
        });
        upbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(MainActivity2.this, MainActivity3.class);
                startActivity(intent1);
            }
        });
    }

    public void refresh() {
        StringBuilder result = new StringBuilder();
        Cursor cursor  = db.rawQuery("select * from students", null);
        if(cursor.getCount()==0){
            txtv.setText("No values present");
            return;
        }
        while(cursor.moveToNext()){

            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            String password = cursor.getString(2);

            result.append("id: ").append(id);
            result.append("\tname: ").append(name);
            result.append("\tpassword ").append(password);
            result.append("\n");

        }
        cursor.close();
        txtv.setText(result.toString());
    }
}