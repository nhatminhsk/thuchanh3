package com.example.quote;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class QuoteThread  extends Thread {
    private MainActivity activity;

    public QuoteThread(MainActivity activity) {
        this.activity = activity;
    }
    @Override
    public void run() {
        try{
            // ket noi Api
            URL url = new URL("https://dummyjson.com/quotes/random");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            //doc du lieu
            InputStream inputStream = connection.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder response = new StringBuilder();
            String line;
            while((line = reader.readLine()) !=null){
                response.append((line));
            }
            reader.close();

            //Json
            JSONObject jsonObject = new JSONObject(response.toString());
            String quoteText = jsonObject.getString("quote");
            String author = jsonObject.getString("author");
            String result ="\"" + quoteText + "\"\n\n-" + author +" -";

            //UI
            activity.runOnUiThread(()->{
                activity.tvQuote.setText(result);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
