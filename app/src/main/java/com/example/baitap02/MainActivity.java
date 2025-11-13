package com.example.baitap02;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class MainActivity extends AppCompatActivity {

    // Views for string processing
    private EditText stringInput;
    private Button processStringButton;
    private TextView stringResultTextview;

    // Views for integer array processing
    private EditText numberInput;
    private Button addToArrayButton;
    private Button showResultButton;
    private TextView currentArrayTextview;
    private TextView evenNumbersTextview;
    private TextView oddNumbersTextview;

    private ArrayList<Integer> numbersList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_main);

        // Initialize views
        stringInput = findViewById(R.id.string_input);
        processStringButton = findViewById(R.id.process_string_button);
        stringResultTextview = findViewById(R.id.string_result_textview);
        numberInput = findViewById(R.id.number_input);
        addToArrayButton = findViewById(R.id.add_to_array_button);
        showResultButton = findViewById(R.id.show_result_button);
        currentArrayTextview = findViewById(R.id.current_array_textview);
        evenNumbersTextview = findViewById(R.id.even_numbers_textview);
        oddNumbersTextview = findViewById(R.id.odd_numbers_textview);

        setupClickListeners();
    }

    private void setupClickListeners() {
        processStringButton.setOnClickListener(v -> {
            String inputText = stringInput.getText().toString();
            if (!inputText.isEmpty()) {
                String[] words = inputText.trim().split("\\s+");
                Collections.reverse(Arrays.asList(words));
                String reversedWords = String.join(" ", words).toUpperCase();
                stringResultTextview.setText(reversedWords);
                Toast.makeText(MainActivity.this, reversedWords, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Vui lòng nhập chuỗi", Toast.LENGTH_SHORT).show();
            }
        });

        addToArrayButton.setOnClickListener(v -> {
            String numberStr = numberInput.getText().toString();
            if (!numberStr.isEmpty()) {
                try {
                    numbersList.add(Integer.parseInt(numberStr));
                    numberInput.setText("");
                    updateCurrentArrayTextView();
                    Toast.makeText(MainActivity.this, "Đã thêm " + numberStr, Toast.LENGTH_SHORT).show();
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập một số nguyên hợp lệ", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(MainActivity.this, "Vui lòng nhập một số", Toast.LENGTH_SHORT).show();
            }
        });

        showResultButton.setOnClickListener(v -> {
            if (numbersList.isEmpty()) {
                Toast.makeText(MainActivity.this, "Mảng đang rỗng", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<Integer> evenNumbers = new ArrayList<>();
            ArrayList<Integer> oddNumbers = new ArrayList<>();
            for (Integer number : numbersList) {
                if (number % 2 == 0) evenNumbers.add(number); else oddNumbers.add(number);
            }

            Log.d("IntegerArray", "Các số chẵn: " + evenNumbers.toString());
            Log.d("IntegerArray", "Các số lẻ: " + oddNumbers.toString());

            // Animate the results
            Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
            evenNumbersTextview.setText("Số chẵn: " + evenNumbers.toString());
            oddNumbersTextview.setText("Số lẻ: " + oddNumbers.toString());
            evenNumbersTextview.startAnimation(fadeIn);
            oddNumbersTextview.startAnimation(fadeIn);
        });
    }

    private void updateCurrentArrayTextView() {
        String arrayString = numbersList.stream().map(String::valueOf).collect(Collectors.joining(" "));
        currentArrayTextview.setText(arrayString);
    }
}
