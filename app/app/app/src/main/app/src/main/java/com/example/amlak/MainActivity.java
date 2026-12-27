package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        Button btnAds = findViewById(R.id.btnAds);
        Button btnAdd = findViewById(R.id.btnAdd);

        btnAds.setOnClickListener(v ->
            Toast.makeText(this,
                "بخش آگهی‌های املاک به‌زودی فعال می‌شود",
                Toast.LENGTH_SHORT).show()
        );

        btnAdd.setOnClickListener(v ->
            Toast.makeText(this,
                "بخش ثبت آگهی به‌زودی فعال می‌شود",
                Toast.LENGTH_SHORT).show()
        );
    }
}
