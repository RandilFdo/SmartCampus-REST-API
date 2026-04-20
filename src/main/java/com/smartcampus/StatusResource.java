package com.smartcampus;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDateTime;

@Path("/api/v1/status") 
public class StatusResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSystemStatus() {
        int roomCount = DatabaseClass.getRooms().size();
        int sensorCount = DatabaseClass.getSensors().size();
        
        
        String json = "{" +
                "\"status\": \"Operational\"," +
                "\"currentTime\": \"" + LocalDateTime.now() + "\"," +
                "\"stats\": {" +
                    "\"totalRooms\": " + roomCount + "," +
                    "\"totalSensors\": " + sensorCount +
                "}" +
                "}";
        
        return Response.ok(json).build();
    }
}