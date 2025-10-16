package com.example.weatherapp;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DownloadText taska = new DownloadText();
        taska.execute("https://api.openweathermap.org/data/2.5/weather?q=%D0%9C%D0%BE%D1%81%D0%BA%D0%B2%D0%B0&appid=78a425c16a2261cf860ecc12642d303f");




    }


    public static class DownloadText extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... strings) {
            URL url = null;
            StringBuilder result = new StringBuilder();
            HttpURLConnection urlConnection = null;
            try {
                url = new URL(strings[0]);
                urlConnection = (HttpURLConnection) url.openConnection();
                InputStream inputStream = urlConnection.getInputStream();
                InputStreamReader reader = new InputStreamReader(inputStream);
                BufferedReader buffer = new BufferedReader(reader);
                String line = buffer.readLine();
                while(line!=null){
                    result.append(line);
                    line = buffer.readLine();
                }
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);

            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }

            return result.toString();
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);

            try {
                JSONObject jsonObject = new JSONObject(s);
                //Получить по ключу строку
//                String name = jsonObject.getString("name");


                // Получаем обьект из обьекта
//                    JSONObject main = jsonObject.getJSONObject("main");
//                    String temp = main.getString("temp");






                // Получаем  обьект из массива JSON
//                JSONArray jsonArray = jsonObject.getJSONArray("weather");
//                JSONObject weather = jsonArray.getJSONObject(0);
//                String main = weather.getString("main");
//                String description = weather.getString("description");

//                Log.i("My result", main + " " + description);

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }


}