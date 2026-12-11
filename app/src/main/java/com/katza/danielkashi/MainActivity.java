package com.katza.danielkashi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    private Button guess,reset;
    private EditText NumGuessed;
    private int num ,count=0;
    private TextView counterguess;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

       num=(int)(Math.random()*100)+1;

        guess=findViewById(R.id.guess);

        guess.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v)
            {
                String text = NumGuessed.getText().toString().trim();
                if (text.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a number", Toast.LENGTH_SHORT).show();
                return;
                }

                if (Integer.parseInt(text)==num){
                    count++;
                    counterguess.setText(String.valueOf(count));
                    Toast.makeText(MainActivity.this, "well done the number is right you guessed in "+ count+" times", Toast.LENGTH_LONG).show();
                    guess.setEnabled(false);
                }
                if (Integer.parseInt(text)>num){
                    Toast.makeText(MainActivity.this, "the number is too big try a smaller one", Toast.LENGTH_LONG).show();
                    count++;
                    counterguess.setText(String.valueOf(count));
                }
                if (Integer.parseInt(text)<num){
                    Toast.makeText(MainActivity.this, "the number is too little try a bigger one", Toast.LENGTH_SHORT).show();
                    count++;
                    counterguess.setText(String.valueOf(count));
                }


                }
        });




        reset=findViewById(R.id.reset);
        reset.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                num=(int)(Math.random()*100)+1;
                count=0;
                counterguess.setText(String.valueOf(count));
                NumGuessed.setText(null);
                guess.setEnabled(true);
            }
            });


        NumGuessed=findViewById(R.id.numGuessed);

        counterguess=findViewById(R.id.counterguess);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




    }

    @Override
    public void onClick(View view) {

    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {

    }
    }

