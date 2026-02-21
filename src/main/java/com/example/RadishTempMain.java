package com.example;

import com.example.serviceImpl.RedisQueueServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

public class RadishTempMain {

  public static void main(String[] args) throws InterruptedException {

    String queueName = "jsonQueueTest";
    ObjectMapper mapper = new ObjectMapper();

    QueueService qs = new RedisQueueServiceImpl();

    String json1 = "{ \"name\": \"John\", \"age\": 30 }";
    String json2 = "{ \"name\": \"Alice\", \"age\": 25 }";
    String json3 = "{ \"name\": \"Bob\", \"age\": 40,  \"school\": \"Saket\" }";

    System.out.println("Pushing JSON messages...");
    qs.push(queueName, json1);
    qs.push(queueName, json2);
    qs.push(queueName, json3);

    System.out.println("Pulling messages...");

    Message msg;

    Thread.sleep(5000);

    while ((msg = qs.pull(queueName)) != null) {

      try {

        Map<String, String> outer = mapper.readValue(msg.getBody(), Map.class);

        String innerJson = outer.get("result");

        Map<String, Object> data = mapper.readValue(innerJson, Map.class);

        System.out.println(data);

      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }
}
