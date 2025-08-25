package com.lb.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * @Title: SMSSender
 * @Author Wood
 * @Package com.lb.utils
 * @Date 2025/8/25 8:26
 * @description: 第三方短信服务
 */
public class SMSSender {
    public static String sendSMS(String code, String phone) throws IOException {
        String url=String.format("https://push.spug.cc/send/%s?code=%s&targets=%s",
                "ApaWxrRkxy87YLGB", code, phone);

        URL obj = new URL(url);
        HttpURLConnection con= (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("POST");

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = br.readLine()) != null){
            response.append(inputLine);
        }

        br.close();
        return response.toString();
    }
}
