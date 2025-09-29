package com.example.q2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainMenu extends AppCompatActivity {
    private Button goto_bmi, goto_dice_roller, quit_button;

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_menu);

        goto_bmi = findViewById(R.id.bmi_calculator);
        goto_dice_roller = findViewById(R.id.dice_roller);
        quit_button = findViewById(R.id.quit_button);

        goto_bmi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goto_calc = new Intent(MainMenu.this, MainActivity.class);
                startActivity(goto_calc);
            }
        });

        goto_dice_roller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goto_roller = new Intent(MainMenu.this, DiceRoller.class);
                startActivity(goto_roller);
            }
        });

        quit_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
                System.exit(0);
            }
        });
    }
}
