# Message Queue Service (In-Memory + Redis Implementation)

A lightweight and extensible **Message Queue System** built in Java.

This project provides two implementations:

1.  In-Memory Priority Queue Implementation  
2.  Redis-Based Distributed Queue Implementation  

It demonstrates queue design, abstraction, and message broker fundamentals suitable for distributed systems and microservice communication.

---

##  Project Overview

This system allows:

- Pushing (enqueue) messages into a queue
- Pulling (dequeue) messages from a queue
- Switching between in-memory and Redis implementations
- Clean interface-based architecture

The goal of this project is to understand queue design, abstraction, and distributed messaging concepts.

---

## Architecture

```
                MessageQueueService (Interface)
                          ↓
        -----------------------------------------
        ↓                                       ↓
InMemoryQueueServiceImpl              RedisMessageQueueServiceImpl
        ↓                                       ↓
PriorityBlockingQueue                Redis (List Data Structure)
```

---

## In-Memory Queue Implementation

- Uses `PriorityBlockingQueue`
- Supports concurrent access
- Suitable for local development/testing
- Fast but not distributed
- Data lost on application restart

### Features

- Thread-safe queue
- Priority-based message ordering
- Visibility timeout logic (if implemented)
- No external dependency

---

## Redis Queue Implementation

- Uses Redis as backend message broker
- Stores queue data using Redis List
- Suitable for distributed systems
- Persistent (based on Redis configuration)

---

## ⚙️ Core Features

-  Push messages
-  Pull messages
-  Multiple queue support (via queueName)
-  Interface-based abstraction
-  Swappable implementations
-  Concurrent processing support

---

## Example Interface

```java
public interface MessageQueueService {
    void push(String queueName, String message);
    String pull(String queueName);
}
```

---

##  In-Memory Implementation Example

```java
public class InMemoryQueueServiceImpl implements MessageQueueService {

    private final Map<String, PriorityBlockingQueue<String>> queues;

    @Override
    public void push(String queueName, String message) {
        // Add message to in-memory queue
    }

    @Override
    public String pull(String queueName) {
        // Retrieve message from in-memory queue
        return null;
    }
}
```

---

## 📂 Redis Implementation Example

```java
public class RedisMessageQueueServiceImpl implements MessageQueueService {

    @Override
    public void push(String queueName, String message) {
        // Redis LPUSH logic
    }

    @Override
    public String pull(String queueName) {
        // Redis RPOP logic
        return null;
    }
}
```
---

## 🏁 Conclusion

This project demonstrates both **local in-memory queue implementation** and **Redis-backed distributed queue implementation**, showcasing a strong understanding of messaging systems and backend architecture principles.

It serves as a foundation for building scalable and distributed message-driven applications.
