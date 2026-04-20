package com.smartcampus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DatabaseClass {

    // Using ConcurrentHashMap to safely handle multiple requests at the exact same time
    private static Map<String, Room> rooms = new ConcurrentHashMap<>();
    private static Map<String, Sensor> sensors = new ConcurrentHashMap<>();
    private static Map<String, List<Reading>> readings = new ConcurrentHashMap<>();
    

    public static Map<String, Room> getRooms() {
        return rooms;
    }

    public static Map<String, Sensor> getSensors() {
        return sensors;
    }
    public static Map<String, List<Reading>> getReadings() {
    return readings;
}

    public static void addReading(String sensorId, Reading reading) {
        readings.computeIfAbsent(sensorId, k -> new ArrayList<>()).add(reading);
    }
    
}



