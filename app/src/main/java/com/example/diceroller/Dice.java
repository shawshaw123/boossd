package com.example.diceroller;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.Random;

public class Dice extends Fragment {

    private ImageView dice1, dice2, dice3, dice4;
    private TextView resultText;
    private LinearLayout diceRow1, diceRow2;
    private Random random;
    private int numDice = 2; // Default to 2 dice

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dice, container, false);

        // Initialize views
        dice1 = view.findViewById(R.id.dice1);
        dice2 = view.findViewById(R.id.dice2);
        dice3 = view.findViewById(R.id.dice3);
        dice4 = view.findViewById(R.id.dice4);
        resultText = view.findViewById(R.id.resultText);
        diceRow1 = view.findViewById(R.id.dice_row1);
        diceRow2 = view.findViewById(R.id.dice_row2);
        Button rollButton = view.findViewById(R.id.rollButton);
        Spinner diceSpinner = view.findViewById(R.id.diceSpinner);

        random = new Random();

        // Set up spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.dice_numbers,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        diceSpinner.setAdapter(adapter);

        // Handle spinner selection
        diceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                numDice = Integer.parseInt(parent.getItemAtPosition(position).toString());
                updateDiceLayout();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                numDice = 2; // Default
                updateDiceLayout();
            }
        });

        // Set up roll button
        rollButton.setOnClickListener(v -> {
            int[] rolls = new int[numDice];
            int total = 0;
            for (int i = 0; i < numDice; i++) {
                rolls[i] = random.nextInt(6) + 1;
                total += rolls[i];
            }

            // Update dice images and animate
            if (numDice >= 1) {
                rollDice(dice1, rolls[0]);
                dice1.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);
            }
            if (numDice >= 2) {
                rollDice(dice2, rolls[1]);
                dice2.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);
            }
            if (numDice >= 3) {
                rollDice(dice3, rolls[2]);
                dice3.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);
            }
            if (numDice == 4) {
                rollDice(dice4, rolls[3]);
                dice4.setColorFilter(getRandomColor(), android.graphics.PorterDuff.Mode.MULTIPLY);
            }

            // Display result
            StringBuilder result = new StringBuilder("You rolled: ");
            for (int i = 0; i < numDice; i++) {
                result.append(rolls[i]);
                if (i < numDice - 1) result.append(", ");
            }
            result.append(". The Total Dice is: ").append(total); // Append the total
            resultText.setText(result.toString());
            resultText.setText(result.toString());

        });

        // Initialize layout
        updateDiceLayout();

        return view;
    }

    private void rollDice(ImageView dice, int roll) {
        Animation anim = AnimationUtils.loadAnimation(requireContext(), R.anim.shake);
        dice.startAnimation(anim);
        setDiceImage(dice, roll);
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

    private void updateDiceLayout() {
        // Reset all views to GONE
        dice1.setVisibility(View.GONE);
        dice2.setVisibility(View.GONE);
        dice3.setVisibility(View.GONE);
        dice4.setVisibility(View.GONE);
        diceRow1.setVisibility(View.GONE);
        diceRow2.setVisibility(View.GONE);

        switch (numDice) {
            case 1:
                diceRow1.setVisibility(View.VISIBLE);
                dice1.setVisibility(View.VISIBLE);
                break;
            case 2:
                diceRow1.setVisibility(View.VISIBLE);
                dice1.setVisibility(View.VISIBLE);
                dice2.setVisibility(View.VISIBLE);
                break;
            case 3:
                diceRow1.setVisibility(View.VISIBLE);
                diceRow2.setVisibility(View.VISIBLE);
                dice1.setVisibility(View.VISIBLE);
                dice2.setVisibility(View.VISIBLE);
                dice3.setVisibility(View.VISIBLE);
                break;
            case 4:
                diceRow1.setVisibility(View.VISIBLE);
                diceRow2.setVisibility(View.VISIBLE);
                dice1.setVisibility(View.VISIBLE);
                dice2.setVisibility(View.VISIBLE);
                dice3.setVisibility(View.VISIBLE);
                dice4.setVisibility(View.VISIBLE);
                break;
        }
    }
}