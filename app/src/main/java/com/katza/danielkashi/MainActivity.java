    package com.katza.danielkashi;

    import static android.view.View.INVISIBLE;
    import static android.view.View.VISIBLE;

    import android.annotation.SuppressLint;
    import android.graphics.Color;
    import android.os.Bundle;
    import android.view.View;
    import android.widget.Button;
    import android.widget.CompoundButton;
    import android.widget.EditText;
    import android.widget.ImageView;
    import android.widget.TextView;
    import android.widget.Toast;
    import android.animation.ObjectAnimator;
    import androidx.activity.EdgeToEdge;
    import androidx.annotation.NonNull;
    import androidx.appcompat.app.AppCompatActivity;
    import androidx.core.graphics.Insets;
    import androidx.core.view.ViewCompat;
    import androidx.core.view.WindowInsetsCompat;

    public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

        private Button guess,reset,start,plus10,plus1,minus10,minus1;
        private TextView NumGuessed;
        private int num ,count=0;
        private TextView counterguess,hint,hotcold;
        private View mainLayout;
        private ImageView crown;

        private EditText minimum,maximum;

        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main);

            minimum=findViewById(R.id.minimum);
            maximum=findViewById(R.id.maximum);
            NumGuessed = findViewById(R.id.numGuessed);
            counterguess = findViewById(R.id.counterguess);
            mainLayout = findViewById(R.id.main);
            hint = findViewById(R.id.hint);
            crown = findViewById(R.id.crown);
            hotcold=findViewById(R.id.hotcold);






            guess=findViewById(R.id.guess);

            guess.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("SuspiciousIndentation")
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
                        hint.setText("the number is correct");
                        guess.setEnabled(false);
                        plus1.setEnabled(false);
                        plus10.setEnabled(false);
                        minus1.setEnabled(false);
                        minus10.setEnabled(false);
                        flashBackgroundSmooth(Color.GREEN);
                        crown.setVisibility(VISIBLE);
                        hotcold.setText("0 \uD83C\uDFC6 well done ");

                    }

                    if (Integer.parseInt(text)>num){
                        int diffrence=Math.abs(Integer.parseInt(text)-num);
                        count++;
                        counterguess.setText(String.valueOf(count));
                        if (count>9){
                            guess.setEnabled(false);
                            plus1.setEnabled(false);
                            plus10.setEnabled(false);
                            minus1.setEnabled(false);
                            minus10.setEnabled(false);
                            hotcold.setText("you ran out of tries");
                        }
                        else{
                            hotcold.setText("the number is too big try a smaller one");

                        if (diffrence>0&&diffrence<=5)
                            hotcold.setText("1-5 \uD83D\uDD25 burning");

                        if (diffrence>=6&&diffrence<=10)
                            hotcold.setText("6-10☀\uFE0F hot");

                        if (diffrence>=11&&diffrence<=20)
                            hotcold.setText("11-20\uD83D\uDCA7 cold");

                        if (diffrence>20)
                            hotcold.setText("above 20 ❄\uFE0F  freezing");
                        }
                        flashBackgroundSmooth(Color.RED);
                    }



                    if (Integer.parseInt(text)<num){
                        int diffrence=Math.abs(Integer.parseInt(text)-num);
                        count++;
                        counterguess.setText(String.valueOf(count));
                        if (count>9){
                            guess.setEnabled(false);
                            plus1.setEnabled(false);
                            plus10.setEnabled(false);
                            minus1.setEnabled(false);
                            minus10.setEnabled(false);
                            hotcold.setText("you ran out of tries");
                        }
                        else{
                            hotcold.setText("the number is too big try a smaller one");

                        if (diffrence>0&&diffrence<=5)
                            hotcold.setText("1-5 \uD83D\uDD25 burning");

                        if (diffrence>=6&&diffrence<=10)
                            hotcold.setText("6-10☀\uFE0F hot");

                        if (diffrence>=11&&diffrence<=20)
                            hotcold.setText("11-20\uD83D\uDCA7 cold");

                        if (diffrence>20)
                            hotcold.setText("above 20 ❄\uFE0F  freezing");
                            hint.setText("the number is too small try a bigger one ");}
                        flashBackgroundSmooth(Color.RED);
                    }


                    }
            });



            reset=findViewById(R.id.reset);
            reset.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    count=0;
                    counterguess.setText(String.valueOf(count));
                    NumGuessed.setText("1");
                    guess.setEnabled(false);
                    NumGuessed.setBackgroundColor(Color.WHITE);
                    guess.setEnabled(false);
                    plus1.setEnabled(false);
                    plus10.setEnabled(false);
                    minus1.setEnabled(false);
                    minus10.setEnabled(false);
                    mainLayout.setBackgroundColor(Color.WHITE);
                    crown.setVisibility(INVISIBLE);
                    hint.setText(" ");
                    hotcold.setText(" ");
                    start.setEnabled(true);
                }
                });

            plus1=findViewById(R.id.plus1);
            plus1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int numguess = Integer.parseInt(NumGuessed.getText().toString().trim());
                    if (numguess>=100)
                        Toast.makeText(MainActivity.this, "num too big cant add 1", Toast.LENGTH_SHORT).show();
                    else NumGuessed.setText(String.valueOf(numguess+1));
                }

            });

            plus10=findViewById(R.id.plus10);
            plus10.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int numguess = Integer.parseInt(NumGuessed.getText().toString().trim());
                    if (numguess>90)
                        Toast.makeText(MainActivity.this, "num too big cant add 10", Toast.LENGTH_SHORT).show();
                    else NumGuessed.setText(String.valueOf(numguess+10));            }
            });


            minus1=findViewById(R.id.minus1);
            minus1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int numguess = Integer.parseInt(NumGuessed.getText().toString().trim());
                    if (numguess<=1)
                        Toast.makeText(MainActivity.this, "number too small cant remove 1", Toast.LENGTH_SHORT).show();
                    else NumGuessed.setText(String.valueOf(numguess-1));            }
            });


            minus10=findViewById(R.id.minus10);
            minus10.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int numguess = Integer.parseInt(NumGuessed.getText().toString().trim());
                    if (numguess<=10)
                        Toast.makeText(MainActivity.this, "number too small cant remove 10", Toast.LENGTH_SHORT).show();
                    else NumGuessed.setText(String.valueOf(numguess-10));            }
            });




            NumGuessed=findViewById(R.id.numGuessed);

            counterguess=findViewById(R.id.counterguess);


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });


            start=findViewById(R.id.startnew);
            start.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    num = (int) (Math.random() * (Integer.parseInt(String.valueOf(maximum.getText())) - Integer.parseInt(String.valueOf(minimum.getText())) + 1)) + Integer.parseInt(String.valueOf(minimum.getText()));
                    count=0;
                    counterguess.setText(String.valueOf(count));
                    NumGuessed.setText(String.valueOf((Integer.parseInt(String.valueOf(maximum.getText()))+Integer.parseInt(String.valueOf(minimum.getText())))/2));
                    guess.setEnabled(true);
                    NumGuessed.setBackgroundColor(Color.WHITE);
                    plus1.setEnabled(true);
                    plus10.setEnabled(true);
                    minus1.setEnabled(true);
                    minus10.setEnabled(true);
                    start.setEnabled(false);
                    reset.setEnabled(true);
                }
            });

        }

        @Override
        public void onClick(View view) {

        }

        @Override
        public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {

        }

        private void flashBackground(int color) {
            mainLayout.setBackgroundColor(color);
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override
                public void run() {
                    mainLayout.setBackgroundColor(Color.WHITE);
                }
            }, 300); // 300 milliseconds = 0.3 seconds flash
        }
        private void flashBackgroundSmooth(int color) {
            ObjectAnimator colorFade = ObjectAnimator.ofArgb(mainLayout, "backgroundColor", color, Color.WHITE);
            colorFade.setDuration(500); // fades back to white over 0.5 seconds
            colorFade.start();
        }

        }

