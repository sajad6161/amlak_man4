
package com.example.amlak;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 32, 24, 32);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("املاک من");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(20, 90, 70));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("سامانه خرید، فروش و اجاره املاک");
        subtitle.setTextSize(17);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);

        Button sell = new Button(this);
        sell.setText("ثبت ملک جدید");

        Button search = new Button(this);
        search.setText("جستجوی املاک");

        Button rent = new Button(this);
        rent.setText("املاک اجاره‌ای");

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(sell);
        layout.addView(search);
        layout.addView(rent);

        sell.setOnClickListener(v ->
            Toast.makeText(this, "ثبت ملک", Toast.LENGTH_SHORT).show()
        );

        search.setOnClickListener(v ->
            Toast.makeText(this, "جستجوی املاک", Toast.LENGTH_SHORT).show()
        );

        rent.setOnClickListener(v ->
            Toast.makeText(this, "املاک اجاره‌ای", Toast.LENGTH_SHORT).show()
        );

        setContentView(layout);
    }
}
