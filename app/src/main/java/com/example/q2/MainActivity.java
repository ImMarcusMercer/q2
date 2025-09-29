package com.example.q2;

import static android.view.View.GONE;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

import java.text.DecimalFormat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Button calculate;
    private EditText height_input, weight_input;

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);

        calculate= findViewById(R.id.calculate_bmi);
        weight_input=findViewById(R.id.weight_input);
        height_input= findViewById(R.id.height_input);



        weight_input.setText("80");
        height_input.setText("1.80");



        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String weight= weight_input.getText().toString();
                String height= height_input.getText().toString();
                calculate_and_show(Double.parseDouble(height), Double.parseDouble(weight));
            }
        });


    }
    private void calculate_and_show(Double height, Double weight)
    {
        double result;
        result=weight/(height*height);
        DecimalFormat convert= new DecimalFormat("#.#");

        AlertDialog.Builder result_dialog=new AlertDialog.Builder(MainActivity.this);
        result_dialog.setTitle("Result");

        String message1="Your BMI: "+Double.parseDouble(convert.format((result)));
        result_dialog.setMessage(message1);
        result_dialog.setNegativeButton("Exit", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        result_dialog.show();
    }
}
