package com.example.unitconverterapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class ConverterActivity extends AppCompatActivity {

    private Spinner spinnerFrom, spinnerTo;
    private EditText etInput;
    private TextView tvResult, tvResultUnit;
    private String categoryName;
    private String[] units;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        categoryName = getIntent().getStringExtra("category_name");
        String categoryIcon = getIntent().getStringExtra("category_icon");
        units = getIntent().getStringArrayExtra("category_units");
        int categoryColor = getIntent().getIntExtra("category_color", getColor(R.color.primary));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.header), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        // Header
        TextView tvTitle = findViewById(R.id.tvCategoryTitle);
        TextView tvSubtitle = findViewById(R.id.tvCategorySubtitle);
        TextView tvIcon = findViewById(R.id.tvCategoryIcon);
        tvTitle.setText(categoryName);
        tvSubtitle.setText(units.length + " units available");
        tvIcon.setText(categoryIcon);

        // Back button
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Spinners
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        etInput = findViewById(R.id.etInput);
        tvResult = findViewById(R.id.tvResult);
        tvResultUnit = findViewById(R.id.tvResultUnit);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        // Default: select index 1 for "To" to avoid same unit
        if (units.length > 1) spinnerTo.setSelection(1);

        // Live conversion
        etInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) { performConversion(); }
        });

        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                performConversion();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        };
        spinnerFrom.setOnItemSelectedListener(spinnerListener);
        spinnerTo.setOnItemSelectedListener(spinnerListener);

        // Swap button
        ImageButton btnSwap = findViewById(R.id.btnSwap);
        btnSwap.setOnClickListener(v -> {
            int fromPos = spinnerFrom.getSelectedItemPosition();
            int toPos = spinnerTo.getSelectedItemPosition();
            spinnerFrom.setSelection(toPos);
            spinnerTo.setSelection(fromPos);
        });

        // Convert button
        findViewById(R.id.btnConvert).setOnClickListener(v -> performConversion());
    }

    private void performConversion() {
        String inputStr = etInput.getText().toString().trim();
        if (inputStr.isEmpty() || inputStr.equals("-") || inputStr.equals(".")) {
            tvResult.setText("—");
            tvResultUnit.setText("");
            return;
        }

        try {
            double value = Double.parseDouble(inputStr);
            String fromUnit = (String) spinnerFrom.getSelectedItem();
            String toUnit = (String) spinnerTo.getSelectedItem();

            double result = ConversionEngine.convert(categoryName, fromUnit, toUnit, value);
            tvResult.setText(formatResult(result));
            tvResultUnit.setText(toUnit);
        } catch (NumberFormatException e) {
            tvResult.setText("—");
            tvResultUnit.setText("");
        }
    }

    private String formatResult(double value) {
        if (Double.isInfinite(value) || Double.isNaN(value)) return "—";

        if (value == 0) return "0";

        double abs = Math.abs(value);
        DecimalFormat df;

        if (abs >= 1_000_000_000) {
            df = new DecimalFormat("0.####E0");
        } else if (abs >= 0.001) {
            df = new DecimalFormat("#,##0.########");
        } else {
            df = new DecimalFormat("0.####E0");
        }

        return df.format(value);
    }
}
