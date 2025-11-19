package com.example.currencyratesapp;

import org.json.JSONObject;
import java.util.ArrayList;

public class Parser {

    public static ArrayList<String> parseRates(String json) {
        ArrayList<String> list = new ArrayList<>();

        try {
            JSONObject obj = new JSONObject(json);
            JSONObject rates = obj.getJSONObject("rates");

            for (int i = 0; i < rates.names().length(); i++) {
                String currency = rates.names().getString(i);
                double value = rates.getDouble(currency);

                list.add(currency + " - " + value);
            }

        } catch (Exception e) {
            list.add("Error parsing data");
        }

        return list;
    }
}
