package com.smartcampus;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collection;

@Path("api/v1/rooms") 
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    // ---------------------------------------------------------
    // GET: Fetch all rooms
    // ---------------------------------------------------------
    @GET
    public Response getAllRooms() {
        Collection<Room> allRooms = DatabaseClass.getRooms().values();
        return Response.ok(allRooms).build();
    }

    // ---------------------------------------------------------
    // GET: Fetch a single room by ID (The fix for your 500 error!)
    // ---------------------------------------------------------
    @GET
    @Path("/{id}")
    public Response getRoomById(@PathParam("id") String id) {
        Room room = DatabaseClass.getRooms().get(id);
        
        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Room " + id + " not found.\"}")
                    .build();
        }
        
        return Response.ok(room).build();
    }

    // ---------------------------------------------------------
    // POST: Create a new room
    // ---------------------------------------------------------
    @POST
    public Response createRoom(Room newRoom) {
        if (newRoom.getId() == null || newRoom.getId().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Room ID is required.\"}")
                    .build();
        }
        
        DatabaseClass.getRooms().put(newRoom.getId(), newRoom);
        return Response.status(Response.Status.CREATED).entity(newRoom).build();
    }

    // ---------------------------------------------------------
    // DELETE: Remove a room (With Part 2.2 Safety Logic)
    // ---------------------------------------------------------
    @DELETE
    @Path("/{id}")
    public Response deleteRoom(@PathParam("id") String id) {
        // 1. Check if room exists
        if (!DatabaseClass.getRooms().containsKey(id)) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Room not found.\"}")
                    .build();
        }

        // 2. Business Logic: Check for active sensors
        boolean hasSensors = DatabaseClass.getSensors().values().stream()
                .anyMatch(s -> s.getRoomId().equals(id));

        if (hasSensors) {
            // Return 409 Conflict per rubric
            return Response.status(Response.Status.CONFLICT)
                    .entity("{\"error\": \"Cannot delete room. It still contains sensors assigned to it.\"}")
                    .build();
        }

        // 3. Delete the room
        DatabaseClass.getRooms().remove(id);
        return Response.noContent().build(); // 204 No Content
    }
}