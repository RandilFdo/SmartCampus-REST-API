# SmartCampus IoT Management API - Coursework Report

## 1. Project Information
* **Student Name:** Randil Fernando
* **Student ID:** 20231388
* **Video Demo Link (Use IIT email):** https://drive.google.com/drive/folders/1MAFIEZxWdM_NE67M1Sb47u5unO03hnYr?usp=sharing 
* **GitHub Repository:** https://github.com/RandilFdo/SmartCampus-REST-API

---

## 2. Conceptual Questions & Answers

### Part 1: JAX-RS Lifecycle & Persistence
**Question:** Explain the default lifecycle of a JAX-RS Resource class and how it affects data storage.
**Answer:** By default, JAX-RS resources are request-scoped. A new instance of `RoomResource` or `SensorResource` is created for every single HTTP request and destroyed after the response is sent. To prevent data from being lost, I used **static** `ConcurrentHashMaps` in a separate `DatabaseClass`. This ensures that even though the resource instances are temporary, the data remains in the JVM's memory for the duration of the server's runtime.

### Part 1.2: HATEOAS & Discovery
**Question:** What is the benefit of providing a Discovery endpoint with links?
**Answer:** Implementing a versioned discovery endpoint (`/api/v1`) follows HATEOAS (Hypermedia as the Engine of Application State). It makes the API "discoverable," allowing client-side developers to find resource URIs dynamically. This reduces hard-coding on the client side and allows the API to evolve without breaking consumers.

### Part 2: Object Mapping vs. IDs
**Question:** Discuss the implications of returning full objects versus just IDs.
**Answer:** Returning full objects (e.g., a Room with all its Sensors) reduces the number of network calls a client must make (avoiding the N+1 problem). However, returning only IDs keeps payloads small and fast. My implementation returns full objects for specific lookups to provide a rich data experience while using query parameters for filtering to keep lists manageable.

### Part 2.2: Idempotency in DELETE
**Question:** Is your DELETE operation idempotent?
**Answer:** Yes. Idempotency means that making the same request multiple times has the same effect on the server state. In my implementation, deleting an existing room removes it. If the same DELETE request is sent again, the room is already gone, so the server state remains unchanged (even if the response code changes from 204 to 404).

### Part 4: Sub-Resource Locators
**Question:** What are the architectural benefits of using Sub-Resource Locators for sensor readings?
**Answer:** Using a Sub-Resource Locator (`/sensors/{id}/readings`) allows for a clean hierarchical structure. It delegates the responsibility of handling reading-specific logic to a dedicated `SensorReadingResource` class. This follows the Single Responsibility Principle, making the code easier to test and maintain compared to putting all logic in one massive class.

### Part 5: Exception Mapping & Security
**Question:** Why should we avoid showing Java stack traces to API users?
**Answer:** Exposing stack traces is a security risk known as "Information Exposure." It reveals internal class names, library versions, and server file paths that attackers can use to find vulnerabilities. My `GlobalExceptionMapper` intercepts all unhandled errors and returns a sanitized JSON error message, hiding the system's internal details.

---

## 3. Sample API Usage (CURL)
```bash
# Get Discovery Metadata
curl -X GET http://localhost:8080/api/v1

# Create a Room
curl -X POST -H "Content-Type: application/json" -d '{"id":"R1","name":"Lab"}' http://localhost:8080/api/v1/rooms

# Add a Sensor to Room R1
curl -X POST -H "Content-Type: application/json" -d '{"id":"S1","roomId":"R1","sensorType":"Temperature"}' http://localhost:8080/api/v1/sensors

# Add a Reading (Sub-resource)
curl -X POST -H "Content-Type: application/json" -d '{"value":23.5}' http://localhost:8080/api/v1/sensors/S1/readings
