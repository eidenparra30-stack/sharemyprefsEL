package org.baltimorecityschools.sharemyprefsel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    LinearLayout mainScreen;
    Button redBTN, greenBTN, blueBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout main = findViewById(R.id.main);

        Button redBTN = findViewById(R.id.redBTN);
        Button greenBTN = findViewById(R.id.greenBTN);
        Button blueBTN = findViewById(R.id.blueBTN);

        redBTN.setOnClickListener(v -> {
            main.setBackgroundColor(getColor(R.color.red));
        });

        greenBTN.setOnClickListener(v -> {
            main.setBackgroundColor(getColor(R.color.lime));
        });

        blueBTN.setOnClickListener(v -> {
            main.setBackgroundColor(getColor(R.color.blue));
        });
    }
}