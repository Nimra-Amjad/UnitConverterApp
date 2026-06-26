package com.example.unitconverterapp;

import java.util.HashMap;
import java.util.Map;

public class ConversionEngine {

    // All units are stored as their value in the base SI unit
    private static final Map<String, Double> LENGTH = new HashMap<>();
    private static final Map<String, Double> WEIGHT = new HashMap<>();
    private static final Map<String, Double> AREA = new HashMap<>();
    private static final Map<String, Double> VOLUME = new HashMap<>();
    private static final Map<String, Double> SPEED = new HashMap<>();
    private static final Map<String, Double> TIME = new HashMap<>();

    static {
        // Length (base: meter)
        LENGTH.put("Meter (m)", 1.0);
        LENGTH.put("Kilometer (km)", 1000.0);
        LENGTH.put("Centimeter (cm)", 0.01);
        LENGTH.put("Millimeter (mm)", 0.001);
        LENGTH.put("Mile (mi)", 1609.344);
        LENGTH.put("Yard (yd)", 0.9144);
        LENGTH.put("Foot (ft)", 0.3048);
        LENGTH.put("Inch (in)", 0.0254);
        LENGTH.put("Nautical Mile", 1852.0);

        // Weight (base: kilogram)
        WEIGHT.put("Kilogram (kg)", 1.0);
        WEIGHT.put("Gram (g)", 0.001);
        WEIGHT.put("Milligram (mg)", 0.000001);
        WEIGHT.put("Pound (lb)", 0.453592);
        WEIGHT.put("Ounce (oz)", 0.0283495);
        WEIGHT.put("Ton (metric)", 1000.0);
        WEIGHT.put("Stone (st)", 6.35029);

        // Area (base: square meter)
        AREA.put("Sq Meter (m²)", 1.0);
        AREA.put("Sq Kilometer (km²)", 1_000_000.0);
        AREA.put("Sq Centimeter (cm²)", 0.0001);
        AREA.put("Sq Foot (ft²)", 0.092903);
        AREA.put("Sq Inch (in²)", 0.00064516);
        AREA.put("Sq Mile (mi²)", 2_589_988.11);
        AREA.put("Sq Yard (yd²)", 0.836127);
        AREA.put("Acre", 4046.856);
        AREA.put("Hectare (ha)", 10_000.0);

        // Volume (base: liter)
        VOLUME.put("Liter (L)", 1.0);
        VOLUME.put("Milliliter (mL)", 0.001);
        VOLUME.put("Cubic Meter (m³)", 1000.0);
        VOLUME.put("Cubic Centimeter (cm³)", 0.001);
        VOLUME.put("Gallon (US)", 3.78541);
        VOLUME.put("Gallon (UK)", 4.54609);
        VOLUME.put("Quart (US)", 0.946353);
        VOLUME.put("Pint (US)", 0.473176);
        VOLUME.put("Cup (US)", 0.236588);
        VOLUME.put("Fluid Oz (US)", 0.0295735);
        VOLUME.put("Tablespoon", 0.0147868);
        VOLUME.put("Teaspoon", 0.00492892);

        // Speed (base: m/s)
        SPEED.put("Meter/sec (m/s)", 1.0);
        SPEED.put("Kilometer/hr (km/h)", 0.277778);
        SPEED.put("Mile/hr (mph)", 0.44704);
        SPEED.put("Foot/sec (ft/s)", 0.3048);
        SPEED.put("Knot (kn)", 0.514444);

        // Time (base: second)
        TIME.put("Second (s)", 1.0);
        TIME.put("Minute (min)", 60.0);
        TIME.put("Hour (hr)", 3600.0);
        TIME.put("Day", 86400.0);
        TIME.put("Week", 604800.0);
        TIME.put("Month (avg)", 2_629_800.0);
        TIME.put("Year", 31_557_600.0);
    }

    public static double convert(String category, String fromUnit, String toUnit, double value) {
        if (fromUnit.equals(toUnit)) return value;

        if (category.equals("Temperature")) {
            return convertTemperature(fromUnit, toUnit, value);
        }

        Map<String, Double> map = getMap(category);
        if (map == null) return 0;

        Double fromFactor = map.get(fromUnit);
        Double toFactor = map.get(toUnit);
        if (fromFactor == null || toFactor == null) return 0;

        // Convert to base unit, then to target
        double baseValue = value * fromFactor;
        return baseValue / toFactor;
    }

    private static double convertTemperature(String from, String to, double value) {
        // Convert to Celsius first
        double celsius;
        switch (from) {
            case "Celsius (°C)": celsius = value; break;
            case "Fahrenheit (°F)": celsius = (value - 32) * 5.0 / 9.0; break;
            case "Kelvin (K)": celsius = value - 273.15; break;
            case "Rankine (°R)": celsius = (value - 491.67) * 5.0 / 9.0; break;
            default: return 0;
        }
        // Convert Celsius to target
        switch (to) {
            case "Celsius (°C)": return celsius;
            case "Fahrenheit (°F)": return celsius * 9.0 / 5.0 + 32;
            case "Kelvin (K)": return celsius + 273.15;
            case "Rankine (°R)": return (celsius + 273.15) * 9.0 / 5.0;
            default: return 0;
        }
    }

    private static Map<String, Double> getMap(String category) {
        switch (category) {
            case "Length": return LENGTH;
            case "Weight": return WEIGHT;
            case "Area": return AREA;
            case "Volume": return VOLUME;
            case "Speed": return SPEED;
            case "Time": return TIME;
            default: return null;
        }
    }
}
