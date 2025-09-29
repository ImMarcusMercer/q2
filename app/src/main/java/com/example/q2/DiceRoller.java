package com.example.q2;

import static android.view.View.GONE;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class DiceRoller extends AppCompatActivity {

    private Spinner spinner;
    private TextView score;
    private Button roll_dice;
    private int dice_count=4, roll1=1,roll2=1,roll3=1, roll4=1;
    private final Random rng = new Random();
    private ImageView image1, image2, image3, image4;
    private final int[] diceDrawables = {
            R.drawable.dice1,
            R.drawable.dice2,
            R.drawable.dice3,
            R.drawable.dice4,
            R.drawable.dice5,
            R.drawable.dice6
    };
    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dice_roller);

        spinner= findViewById(R.id.my_spinner);
        roll_dice=findViewById(R.id.roll_dice);
        score=findViewById(R.id.score_holder);

        image1=findViewById(R.id.dice_holder_1);
        image2=findViewById(R.id.dice_holder_2);
        image3=findViewById(R.id.dice_holder_3);
        image4=findViewById(R.id.dice_holder_4);

        adjust_dice(dice_count);
        applyRoll();
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.spinner_choices,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                int count=Integer.parseInt(selectedItem);
                dice_count=count;
                Toast.makeText(DiceRoller.this, "Selected:"+count, Toast.LENGTH_SHORT).show();

                adjust_dice(count);
                applyRoll();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        roll_dice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                image1.animate().rotationBy(360f).setDuration(250).start();
                image2.animate().rotationBy(-360f).setDuration(250).start();
                image3.animate().rotationBy(360f).setDuration(250).start();
                image4.animate().rotationBy(360f).setDuration(250).start();
                rollDice();
                applyRoll();
                showScore();
            }
        });
    }

    private void showScore(){
        if(dice_count>=1){
            score.setText("Score: "+roll1);
        }
        if(dice_count==2){
            score.setText("Score: "+(roll2+roll3));
        }
        if(dice_count>=3){
            score.setText("Score: "+(roll1+roll2+roll3));
        }
        if(dice_count==4){
            score.setText("Score: "+(roll1+roll2+roll3+roll4));
        }
    }
    private void rollDice() {
        if (dice_count >= 1) roll1 = rng.nextInt(6) + 1;
        if (dice_count == 2) {
            roll2 = rng.nextInt(6) + 1;
            roll3 = rng.nextInt(6) + 1;
        };
        if (dice_count >= 3) roll3 = rng.nextInt(6) + 1;
        if (dice_count == 4) roll4 = rng.nextInt(6) + 1;
    }

    public void adjust_dice(int count) {
        image1.setVisibility(View.VISIBLE);
        image2.setVisibility(View.VISIBLE);
        image3.setVisibility(View.VISIBLE);
        image4.setVisibility(View.VISIBLE);

        if (count == 1) {
            image2.setVisibility(GONE);
            image3.setVisibility(GONE);
            image4.setVisibility(GONE);
        } else if (count == 2) {
            image1.setVisibility(GONE);
            image4.setVisibility(GONE);
        } else if (count == 3) {
            image4.setVisibility(GONE);
        }
    }

    private void applyRoll() {
        int n = Math.max(1, Math.min(6, roll1));
        int x = Math.max(1, Math.min(6, roll2));
        int y = Math.max(1, Math.min(6, roll3));
        int z = Math.max(1, Math.min(6, roll4));


        image1.setImageResource(diceDrawables[n - 1]);
        image2.setImageResource(diceDrawables[x - 1]);
        image3.setImageResource(diceDrawables[y - 1]);
        image4.setImageResource(diceDrawables[z - 1]);


    }
}
