package com.example.calculator;

import java.net.HttpURLConnection;
import java.net.URL;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        URL url = new URL("http://www.dneonline.com/calculator.asmx");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);
        con.setRequestMethod("GET");
        int code = con.getResponseCode();
        System.out.println("Response code: " + code);
    }
}

