package com.smartcampus;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getApiMetadata() {
        String metadata = "{" +
                "\"api_name\": \"Smart Campus Sensor Management API\"," +
                "\"version\": \"v1\"," +
                "\"author\": \"Randil Fernando/20231388\"," +
                "\"endpoints\": {" +
                "  \"rooms\": \"/api/v1/rooms\"," +
                "  \"sensors\": \"/api/v1/sensors\"" +
                "}" +
                "}";

        return Response.ok(metadata).build();
    }
}