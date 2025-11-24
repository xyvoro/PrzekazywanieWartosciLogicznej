package com.example.przekazywaniewartoscilogicznej;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_SPRAWDZ = "com.example.leekcjaa11.SPRAWDZ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Switch premium = findViewById(R.id.Switch);

        Button button = findViewById(R.id.button);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                boolean switchCheck = premium.isChecked();
                intent.putExtra(EXTRA_SPRAWDZ, switchCheck);

                startActivity(intent);
            }
        });

    }
}