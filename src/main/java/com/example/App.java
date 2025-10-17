package com.example;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.InputStreamReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        Gson gson = new Gson();

        try (InputStreamReader reader = new InputStreamReader(
                App.class.getResourceAsStream("/generalInfo.json"))) {

            if (reader == null) {
                System.out.println("data.json file not found in resources!");
                return;
            }

            JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
            System.out.println("File data: " + jsonObject.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
