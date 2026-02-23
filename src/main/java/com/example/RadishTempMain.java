package com.example;

import com.example.httpClient.RedisHttpClient;
import com.example.serviceImpl.RedisQueueServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

public class RadishTempMain {

  public static void main(String[] args) throws InterruptedException {

    String queueName = "jsonQueueTest";
    ObjectMapper mapper = new ObjectMapper();

    QueueService qs = new RedisQueueServiceImpl(new RedisHttpClient());

    String json1 = "{ \"name\": \"John\", \"id\": \"123\" ,\"age\": 30 }";
    String json2 = "{ \"name\": \"Alice\",  \"id\": \"12\" ,\"age\": 25 }";
    String json3 = "{ \"name\": \"Bob\", \"id\": \"1234\" ,\"age\": 40,  \"school\": \"Saket\" }";

    System.out.println("Pushing String messages...");
    qs.push(queueName, json1);
    qs.push(queueName, json2);
    qs.push(queueName, json3);

    System.out.println("Pulling messages...");

    Thread.sleep(2000);

    Message msg;
    Map<String, Object> data;

    while ((msg = qs.pull(queueName)) != null) {

      try {

        Map<String, String> outer = mapper.readValue(msg.getBody(), Map.class);

        String innerJson = outer.get("result");

        data = mapper.readValue(innerJson, Map.class);

        System.out.println(data);

      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }
}
