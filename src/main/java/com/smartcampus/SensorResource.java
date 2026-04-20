package com.smartcampus;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Path("api/v1/sensors")
public class SensorResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSensors(@QueryParam("type") String type) {
        List<Sensor> allSensors = new ArrayList<>(DatabaseClass.getSensors().values());
        
        if (type != null && !type.isEmpty()) {
            allSensors = allSensors.stream()
                    .filter(s -> s.getSensorType().equalsIgnoreCase(type))
                    .collect(Collectors.toList());
        }
        return Response.ok(allSensors).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addSensor(Sensor sensor) {
        // Dependency Validation (422 error)
        if (!DatabaseClass.getRooms().containsKey(sensor.getRoomId())) {
            return Response.status(422)
                    .entity("{\"error\": \"LinkedResourceNotFound: Room " + sensor.getRoomId() + " does not exist.\"}")
                    .build();
        }

        DatabaseClass.getSensors().put(sensor.getId(), sensor);
        return Response.status(Response.Status.CREATED).entity(sensor).build();
    }

    // Sub-Resource Locator for Readings
    @Path("/{sensorId}/readings")
    public SensorReadingResource getReadingsResource(@PathParam("sensorId") String sensorId) {
        // First check if sensor exists
        if (!DatabaseClass.getSensors().containsKey(sensorId)) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return new SensorReadingResource(sensorId);
    }
}