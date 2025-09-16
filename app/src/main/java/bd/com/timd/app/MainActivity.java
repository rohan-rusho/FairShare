package bd.com.timd.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import bd.com.timd.app.AboutActivity;

public class MainActivity extends AppCompatActivity {

    private EditText amountInput, peopleInput;
    private Button namesBtn, calcBtn, resetBtn, aboutBtn;
    private TextView resultsTitle, resultsText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        amountInput = findViewById(R.id.amountInput);
        peopleInput = findViewById(R.id.peopleInput);

        calcBtn = findViewById(R.id.calcBtn);
        resetBtn = findViewById(R.id.resetBtn);
        aboutBtn = findViewById(R.id.aboutBtn);
        resultsTitle = findViewById(R.id.resultsTitle);
        resultsText = findViewById(R.id.resultsText);

        // Calculate Button logic
        calcBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amountStr = amountInput.getText().toString().trim();
                String peopleStr = peopleInput.getText().toString().trim();
                if (TextUtils.isEmpty(amountStr) || TextUtils.isEmpty(peopleStr)) {
                    Toast.makeText(MainActivity.this, "Please enter both the total amount and number of people.", Toast.LENGTH_SHORT).show();
                    return;
                }
                double amount;
                int people;
                try {
                    amount = Double.parseDouble(amountStr);
                    people = Integer.parseInt(peopleStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid input!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (amount <= 0 || people <= 0) {
                    Toast.makeText(MainActivity.this, "Amount and people must be positive.", Toast.LENGTH_SHORT).show();
                    return;
                }
                double perPerson = amount / people;
                resultsTitle.setVisibility(View.VISIBLE);
                resultsText.setVisibility(View.VISIBLE);
                resultsText.setText(String.format("Each person owes: %.2f", perPerson));
            }
        });

        // Reset Button logic
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                amountInput.setText("");
                peopleInput.setText("");
                resultsTitle.setVisibility(View.GONE);
                resultsText.setVisibility(View.GONE);
            }
        });

        // About Button logic
        aboutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(aboutIntent);
            }
        });

        // Names/Custom Shares Button (for now, just a Toast)

    }
}