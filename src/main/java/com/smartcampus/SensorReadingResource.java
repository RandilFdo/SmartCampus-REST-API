package com.smartcampus;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

public class SensorReadingResource {
    private String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Reading> getReadings() {
        return DatabaseClass.getReadings().get(sensorId);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addReading(Reading reading) {
        // Logic to update the parent sensor's current value 
        Sensor s = DatabaseClass.getSensors().get(sensorId);
        if (s != null) {
            s.setCurrentValue(reading.getValue());
        }
        DatabaseClass.addReading(sensorId, reading);
        return Response.status(Response.Status.CREATED).entity(reading).build();
    }
}