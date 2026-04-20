package com.smartcampus;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

// This tells the server to route ALL web traffic to our JAX-RS classes
@ApplicationPath("/")
public class RestApplication extends Application {
}