package com.example.informatsia;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Information extends AppCompatActivity {
    private  String name,age,address;
    private ImageView imageView;
    private Button exit;
    private boolean gender2;
    private TextView tvName,tvAge,tvAddress,tvGender;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_information);

        imageView = findViewById(R.id.imageView);
        exit = findViewById(R.id.button4);

        Intent get = getIntent();

        Bitmap bitmap = get.getParcelableExtra("PHOTO");
        imageView.setImageBitmap(bitmap);
        tvName = findViewById(R.id.textView2);
        tvAge = findViewById(R.id.textView3);
        tvAddress = findViewById(R.id.textView4);
        tvGender = findViewById(R.id.textView5);
        name = get.getStringExtra("NAME");
        age = get.getStringExtra("AGE");
        gender2 = get.getBooleanExtra("GENDER", true);
        address = get.getStringExtra("ADDRESS");

        tvName.setText(name);
        tvAddress.setText(address);
        if (gender2) {
            tvGender.setText("female");
        } else {
            tvGender.setText("male");
        }
        tvAge.setText(age);

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Information.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}