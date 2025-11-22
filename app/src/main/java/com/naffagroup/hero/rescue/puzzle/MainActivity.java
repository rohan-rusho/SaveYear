package com.naffagroup.hero.rescue.puzzle;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputMonthlySaving;
    private AppCompatButton btnCalculate, btnCopyResult, btnShareResult, btnReset;
    private CardView resultCardSaveYear;
    private TextView textSaveYearResult;
    private String result = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputMonthlySaving = findViewById(R.id.inputMonthlySaving);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopyResult = findViewById(R.id.btnCopyResult);
        btnShareResult = findViewById(R.id.btnShareResult);
        btnReset = findViewById(R.id.btnReset);
        resultCardSaveYear = findViewById(R.id.resultCardSaveYear);
        textSaveYearResult = findViewById(R.id.textSaveYearResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateYearlySaving();
            }
        });

        btnCopyResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShareResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateYearlySaving() {
        String monthlyStr = inputMonthlySaving.getText().toString().trim();
        if (TextUtils.isEmpty(monthlyStr)) {
            Toast.makeText(this, "Please enter monthly saving!", Toast.LENGTH_SHORT).show();
            return;
        }
        double monthly;
        try {
            monthly = Double.parseDouble(monthlyStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (monthly < 0) {
            Toast.makeText(this, "Please enter a positive value.", Toast.LENGTH_SHORT).show();
            return;
        }
        double yearly = monthly * 12;
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.getDefault());
        result = "Total Saved in a Year: " + currency.format(yearly);

        textSaveYearResult.setText(result);
        resultCardSaveYear.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (TextUtils.isEmpty(result)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SaveYear Result", result);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (TextUtils.isEmpty(result)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, result + " (via SaveYear!)");
        startActivity(Intent.createChooser(shareIntent, "Share SaveYear Result"));
    }

    private void resetAll() {
        inputMonthlySaving.setText("");
        result = "";
        textSaveYearResult.setText("Yearly savings will appear here");
        resultCardSaveYear.setVisibility(View.GONE);
    }
}