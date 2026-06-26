package com.example.unitconverterapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupCategories();
    }

    private void setupCategories() {
        List<Category> categories = buildCategories();
        GridLayout grid = findViewById(R.id.categoryGrid);

        int totalWidth = getResources().getDisplayMetrics().widthPixels;
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        int gap = (int) (16 * getResources().getDisplayMetrics().density);
        int cardWidth = (totalWidth - padding * 2 - gap) / 2;

        for (Category category : categories) {
            View card = LayoutInflater.from(this).inflate(R.layout.item_category, grid, false);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = cardWidth;
            params.setMargins(8, 8, 8, 8);
            card.setLayoutParams(params);

            FrameLayout iconContainer = card.findViewById(R.id.iconContainer);
            iconContainer.getBackground().setTint(category.bgColor);

            TextView tvIcon = card.findViewById(R.id.tvIcon);
            tvIcon.setText(category.icon);

            TextView tvName = card.findViewById(R.id.tvCategoryName);
            tvName.setText(category.name);

            TextView tvDesc = card.findViewById(R.id.tvCategoryDesc);
            tvDesc.setText(category.description);

            card.setOnClickListener(v -> {
                Intent intent = new Intent(this, ConverterActivity.class);
                intent.putExtra("category_name", category.name);
                intent.putExtra("category_icon", category.icon);
                intent.putExtra("category_units", category.units);
                intent.putExtra("category_color", category.color);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            });

            grid.addView(card);
        }
    }

    private List<Category> buildCategories() {
        List<Category> list = new ArrayList<>();

        list.add(new Category("Length", "📏", "m, km, ft, mi...",
                getColor(R.color.cat_length), getColor(R.color.cat_length_light),
                new String[]{"Meter (m)", "Kilometer (km)", "Centimeter (cm)", "Millimeter (mm)",
                        "Mile (mi)", "Yard (yd)", "Foot (ft)", "Inch (in)", "Nautical Mile"}));

        list.add(new Category("Weight", "⚖️", "kg, lb, oz...",
                getColor(R.color.cat_weight), getColor(R.color.cat_weight_light),
                new String[]{"Kilogram (kg)", "Gram (g)", "Milligram (mg)",
                        "Pound (lb)", "Ounce (oz)", "Ton (metric)", "Stone (st)"}));

        list.add(new Category("Temperature", "🌡️", "°C, °F, K...",
                getColor(R.color.cat_temperature), getColor(R.color.cat_temperature_light),
                new String[]{"Celsius (°C)", "Fahrenheit (°F)", "Kelvin (K)", "Rankine (°R)"}));

        list.add(new Category("Area", "⬛", "m², km², acre...",
                getColor(R.color.cat_area), getColor(R.color.cat_area_light),
                new String[]{"Sq Meter (m²)", "Sq Kilometer (km²)", "Sq Centimeter (cm²)",
                        "Sq Foot (ft²)", "Sq Inch (in²)", "Sq Mile (mi²)",
                        "Sq Yard (yd²)", "Acre", "Hectare (ha)"}));

        list.add(new Category("Volume", "🧪", "L, mL, gallon...",
                getColor(R.color.cat_volume), getColor(R.color.cat_volume_light),
                new String[]{"Liter (L)", "Milliliter (mL)", "Cubic Meter (m³)",
                        "Cubic Centimeter (cm³)", "Gallon (US)", "Gallon (UK)",
                        "Quart (US)", "Pint (US)", "Cup (US)", "Fluid Oz (US)",
                        "Tablespoon", "Teaspoon"}));

        list.add(new Category("Speed", "🚀", "km/h, mph, m/s...",
                getColor(R.color.cat_speed), getColor(R.color.cat_speed_light),
                new String[]{"Kilometer/hr (km/h)", "Mile/hr (mph)", "Meter/sec (m/s)",
                        "Foot/sec (ft/s)", "Knot (kn)"}));

        list.add(new Category("Time", "⏱️", "s, min, hr, day...",
                getColor(R.color.cat_time), getColor(R.color.cat_time_light),
                new String[]{"Second (s)", "Minute (min)", "Hour (hr)",
                        "Day", "Week", "Month (avg)", "Year"}));

        return list;
    }
}
