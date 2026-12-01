package org.baltimorecityschools.sharemyprefsel;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    SharedPreferences myEL;
    SharedPreferences.Editor myEditor;
    final String spFileName = "org.baltimorecityschools.sharemyprefsel.31a";
    LinearLayout mainScreen;
    Button redBTN, greenBTN, blueBTN;
    int initialColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mainScreen = (LinearLayout) findViewById(R.id.mainScreen);
        redBTN = (Button) findViewById(R.id.redBTN);
        greenBTN = (Button) findViewById(R.id.greenBTN);
        blueBTN = (Button) findViewById(R.id.blueBTN);

        myEL = getSharedPreferences(spFileName, MODE_PRIVATE);
        myEditor = myEL.edit();
        // initialize initialColor
        initialColor = myEL.getInt("COLOR", 0);
        // set background based on initial color
        if (initialColor == R.id.redBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.red));
        } else if (initialColor == R.id.greenBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.lime));
        } else if (initialColor == R.id.blueBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.blue));
        } else {
            mainScreen.setBackgroundColor(getColor(R.color.white));
        }

        redBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.red));
                myEditor.putInt("COLOR", redBTN.getId());
                myEditor.apply();
            }
        });

        greenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.lime));
                myEditor.putInt("COLOR", greenBTN.getId());
                myEditor.apply();
            }
        });

        blueBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.blue));
                myEditor.putInt("COLOR", blueBTN.getId());
                myEditor.apply();
            }
        });
    }
}