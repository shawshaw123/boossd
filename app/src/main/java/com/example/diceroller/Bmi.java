package com.example.diceroller;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.text.DecimalFormat;

public class Bmi extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bmi, container, false);

        Button button = view.findViewById(R.id.button);
        button.setOnClickListener(v -> calculateBMI(view));

        return view;
    }

    @SuppressLint("SetTextI18n")
    private void calculateBMI(View view) {
        EditText heightText = view.findViewById(R.id.heightInput);
        EditText weightText = view.findViewById(R.id.weightInput);

        String heightStr = heightText.getText().toString().trim();
        String weightStr = weightText.getText().toString().trim();

        // Validate input
        if (heightStr.isEmpty() || weightStr.isEmpty()) {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Input Error")
                    .setMessage("Please enter both height and weight.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        double height = Double.parseDouble(heightStr);
        double weight = Double.parseDouble(weightStr);

        // cm → m
        if (height > 10) {
            height = height / 100.0;
        }

        // Prevent divide by zero
        if (height <= 0) {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Invalid Input")
                    .setMessage("Height must be greater than 0.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        // Calculate BMI
        double BMI = weight / (height * height);
        DecimalFormat df = new DecimalFormat("#.##");
        String BMI_trimmed = df.format(BMI);

        // Show result
        TextView BMIResult = view.findViewById(R.id.BMIResult);
        BMIResult.setText(BMI_trimmed);

        // Category + thresholds
        String BMI_Cat = "";
        String prevCat = "None";
        String nextCat = "None";
        double lower = 0, upper = 0;

        if (BMI < 15) {
            BMI_Cat = "Very severely underweight";
            nextCat = "Severely underweight";
            lower = 0;
            upper = 15;
        } else if (BMI < 16) {
            BMI_Cat = "Severely underweight";
            prevCat = "Very severely underweight";
            nextCat = "Underweight";
            lower = 15;
            upper = 16;
        } else if (BMI < 18.5) {
            BMI_Cat = "Underweight";
            prevCat = "Severely underweight";
            nextCat = "Normal";
            lower = 16;
            upper = 18.5;
        } else if (BMI < 25) {
            BMI_Cat = "Normal";
            prevCat = "Underweight";
            nextCat = "Overweight";
            lower = 18.5;
            upper = 25;
        } else if (BMI < 30) {
            BMI_Cat = "Overweight";
            prevCat = "Normal";
            nextCat = "Obese Class 1 – Moderately Obese";
            lower = 25;
            upper = 30;
        } else if (BMI < 35) {
            BMI_Cat = "Obese Class 1 – Moderately Obese";
            prevCat = "Overweight";
            nextCat = "Obese Class 2 – Severely Obese";
            lower = 30;
            upper = 35;
        } else if (BMI < 40) {
            BMI_Cat = "Obese Class 2 – Severely Obese";
            prevCat = "Obese Class 1 – Moderately Obese";
            nextCat = "Obese Class 3 – Very Severely Obese";
            lower = 35;
            upper = 40;
        } else {
            BMI_Cat = "Obese Class 3 – Very Severely Obese";
            prevCat = "Obese Class 2 – Severely Obese";
            lower = 40;
            upper = Double.MAX_VALUE;
        }

        TextView BMICategory = view.findViewById(R.id.BMICategory);
        BMICategory.setText(BMI_Cat);

        // Distance to categories
        double toLower = (lower == 0) ? 0 : BMI - lower;
        double toUpper = (upper == Double.MAX_VALUE) ? 0 : upper - BMI;

        StringBuilder msg = new StringBuilder("Your BMI category: " + BMI_Cat + "\n\n");

        if (toLower > 0 && !prevCat.equals("None")) {
            msg.append("You need to lose ")
                    .append(df.format(toLower))
                    .append(" BMI to reach the previous category (")
                    .append(prevCat)
                    .append(").\n");
        }
        if (toUpper > 0 && !nextCat.equals("None")) {
            msg.append("You need to gain ")
                    .append(df.format(toUpper))
                    .append(" BMI to reach the next category (")
                    .append(nextCat)
                    .append(").");
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("BMI Info")
                .setMessage(msg.toString())
                .setPositiveButton("OK", null)
                .show();
    }
}