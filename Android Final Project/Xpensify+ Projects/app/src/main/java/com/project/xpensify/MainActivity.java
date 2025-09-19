package com.project.xpensify;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Toast;



import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Keep your existing insets code
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔥 Initialize Firestore
        // Firestore instance
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // 🔥 Test: Add dummy data to Firestore
        Map<String, Object> expense = new HashMap<>();
        expense.put("name", "Coffee");
        expense.put("amount", 5);

        db.collection("expenses")
                .add(expense)
                .addOnSuccessListener(documentReference -> {
                    Log.d("FirestoreTest", "Expense added with ID: " + documentReference.getId());
                    Toast.makeText(MainActivity.this, "Expense added!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Log.w("FirestoreTest", "Error adding expense", e);
                    Toast.makeText(MainActivity.this, "Error adding expense!", Toast.LENGTH_SHORT).show();
                });
    }
}
