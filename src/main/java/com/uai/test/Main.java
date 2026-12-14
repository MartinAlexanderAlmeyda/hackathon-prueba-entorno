package com.uai.test;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static final String STATUS_MESSAGE = "ENTORNO MULTIPLATAFORMA OK";

    public static String generarJsonEstado() {
        Map<String, String> payload = new LinkedHashMap<>();
        payload.put("proyecto", "hackathon-test");
        payload.put("estado", STATUS_MESSAGE);
        payload.put("os", System.getProperty("os.name"));
        payload.put("java", System.getProperty("java.version"));

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(payload);
    }

    public static void main(String[] args) {
        System.out.println(generarJsonEstado());
        System.out.println(STATUS_MESSAGE);
    }
}
