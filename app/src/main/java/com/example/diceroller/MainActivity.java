package com.example.diceroller;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView dice1, dice2;
    private TextView resultText;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dice1 = findViewById(R.id.dice1);
        dice2 = findViewById(R.id.dice2);
        resultText = findViewById(R.id.resultText);
        Button rollButton = findViewById(R.id.rollButton);

        random = new Random();

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice(dice1);
                rollDice(dice2);

                int roll1 = random.nextInt(6) + 1;
                int roll2 = random.nextInt(6) + 1;

                setDiceImage(dice1, roll1);
                setDiceImage(dice2, roll2);

                // 🎨 Change dice color but keep numbers visible
                dice1.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);
                dice2.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);

                // Show result text
                resultText.setText("You rolled: " + roll1 + " and " + roll2);
            }
        });
    }

    private void rollDice(ImageView dice) {
        Animation anim = AnimationUtils.loadAnimation(this, R.anim.shake);
        dice.startAnimation(anim);
    }

    private void setDiceImage(ImageView dice, int roll) {
        switch (roll) {
            case 1: dice.setImageResource(R.drawable.dice1); break;
            case 2: dice.setImageResource(R.drawable.dice2); break;
            case 3: dice.setImageResource(R.drawable.dice3); break;
            case 4: dice.setImageResource(R.drawable.dice4); break;
            case 5: dice.setImageResource(R.drawable.dice5); break;
            case 6: dice.setImageResource(R.drawable.dice6); break;
        }
    }

    private int getRandomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }
}
