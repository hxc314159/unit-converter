package com.google.unit_converter.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UnitConverterService {

    private Map<String, Double> LengthRates = new HashMap<>();
    private Map<String, Double> WeigthRates = new HashMap<>();
//    private Map<String, Double> TempRates = new HashMap<>();

    public UnitConverterService() {
        LengthRates.put("km", 1000.0);
        LengthRates.put("cm", 0.01);
        LengthRates.put("inch", 0.0254);
        LengthRates.put("mm", 0.001);
        LengthRates.put("m", 1.0);

        WeigthRates.put("kg", 1000.0);
        WeigthRates.put("mg", 0.001);
        WeigthRates.put("oz", 28.3495);
        WeigthRates.put("b", 453.592);
    }


    private double calculate(double value, String from, String to, Map<String, Double> rates) {
        if(!rates.containsKey(from) || !rates.containsKey(to)) {
            throw new IllegalArgumentException("not support unit: " + from + " or " + to);
        }
        double fromRate = rates.get(from);
        double toRate = rates.get(to);

        return  (value * fromRate) / toRate;
    }

    public double convertLength(double value, String fromUnit, String toUnit) {
        return  calculate(value, fromUnit, toUnit, LengthRates);
    }

    public double convertWeight(double value, String fromUnit, String toUnit) {
        return  calculate(value, fromUnit, toUnit, WeigthRates);
    }

    public double convertTemperate(double value, String from, String to) {
        double celsius = 0.0;
        if (from.equals("celsius")) {
            celsius = value;
        } else if (from.equals("fahrenheit")) {
            celsius = (value - 32) * 1.8;
        } else if (from.equals("kelvin")) {
            celsius = value - 273.15;
        }

        if (to.equals("celsius")) {
            return celsius;
        } else if (to.equals("fahrenheit")) {
            return celsius * 1.8 + 32;
        } else if (to.equals("kelvin")) {
            return  celsius + 273.15;
        }

        return  celsius;
    }


}
