package com.example.database_delete;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.database.Cursor;
import android.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    EditText editId, editName, editEmail, editContact;
    Button btnInsert, btnDelete, btnDisplay;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        editId = findViewById(R.id.editTextId);
        editName = findViewById(R.id.editTextName);
        editEmail = findViewById(R.id.editTextEmail);
        editContact = findViewById(R.id.editTextContact);

        btnInsert = findViewById(R.id.btnInsert);
        btnDelete = findViewById(R.id.btnDelete);
        btnDisplay = findViewById(R.id.btnDisplay);

        btnInsert.setOnClickListener(v -> {
            String name = editName.getText().toString();
            String email = editEmail.getText().toString();
            String contact = editContact.getText().toString();

            long result = dbHelper.insertData(name, email, contact);
            if (result != -1) {
                Toast.makeText(MainActivity.this, "Data Inserted", Toast.LENGTH_SHORT).show();
                editId.setText(String.valueOf(result)); // Show new ID
            } else {
                Toast.makeText(MainActivity.this, "Insert Failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            String id = editId.getText().toString();
            if (id.isEmpty()) {
                Toast.makeText(MainActivity.this, "Enter ID to delete", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean result = dbHelper.deleteData(id);
            if (result) {
                Toast.makeText(MainActivity.this, "Data Deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Delete Failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnDisplay.setOnClickListener(v -> {
            Cursor res = dbHelper.getAllData();
            if (res.getCount() == 0) {
                showMessage("Error", "No data found.");
                return;
            }

            StringBuilder buffer = new StringBuilder();
            while (res.moveToNext()) {
                buffer.append("ID: ").append(res.getString(0)).append("\n");
                buffer.append("Name: ").append(res.getString(1)).append("\n");
                buffer.append("Email: ").append(res.getString(2)).append("\n");
                buffer.append("Contact: ").append(res.getString(3)).append("\n\n");
            }

            showMessage("User Data", buffer.toString());
        });
    }

    private void showMessage(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }
}
