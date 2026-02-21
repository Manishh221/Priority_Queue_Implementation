package com.example.httpClient;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

public class RedisHttpClient {

  private final String baseUrl;
  private final String token;

  public RedisHttpClient() {

    String propFileName = "config.properties";
    Properties confInfo = new Properties();

    try (InputStream inStream = getClass().getClassLoader().getResourceAsStream(propFileName)) {

      confInfo.load(inStream);

    } catch (Exception e) {
      e.printStackTrace();
    }

    this.baseUrl = confInfo.getProperty("redis.baseUrl");
    this.token = confInfo.getProperty("redis.token");
  }

  public String callRedisApi(String endpoint, String body) {

    HttpURLConnection con = null;

    try {
      URL url = new URL(baseUrl + "/" + endpoint);
      con = (HttpURLConnection) url.openConnection();

      con.setRequestMethod("POST");
      con.setRequestProperty("Authorization", "Bearer " + token);
      con.setRequestProperty("Content-Type", "text/plain");
      con.setDoOutput(true);

      if (body != null) {
        try (OutputStream os = con.getOutputStream()) {
          os.write(body.getBytes());
          os.flush();
        }
      }

      BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));

      StringBuilder response = new StringBuilder();
      String line;

      while ((line = br.readLine()) != null) {
        response.append(line);
      }

      return response.toString();

    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      if (con != null) {
        con.disconnect();
      }
    }
  }
}
