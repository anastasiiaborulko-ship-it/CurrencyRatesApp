package com.example.currencyratesapp;

import android.os.AsyncTask;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class DataLoader extends AsyncTask<String, Void, String> {

    public interface DataLoadedListener {
        void onDataLoaded(String result);
    }

    private DataLoadedListener listener;

    public DataLoader(DataLoadedListener listener) {
        this.listener = listener;
    }

    @Override
    protected String doInBackground(String... urls) {
        StringBuilder result = new StringBuilder();

        try {
            URL url = new URL(urls[0]);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(conn.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }

            reader.close();
        } catch (Exception e) {
            return null;
        }

        return result.toString();
    }

    @Override
    protected void onPostExecute(String result) {
        listener.onDataLoaded(result);
    }
}
