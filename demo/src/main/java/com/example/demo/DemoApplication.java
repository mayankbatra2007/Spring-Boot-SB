package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		HelloController controller = new HelloController();
		String s = controller.hello();
		System.out.print(s);
	}

}
// <-- Notes -->

// work flow
// client sends HTTP req GET /hello -> App spring boot -> controller handle req -> HelloController-> hello() -> returns hello world -> http res

// endpoint -> a specific url through whoch the client access server functionality
// GET http://localhost:8080/hello
// Here, /hello is the endpoint path.

// IP address
// identifies a device on a network
// local app -> 127.0.0.1 -> localhost

// Port number
// identifies a particular service or app running on a device

// Why port 8080?
// Spring Boot's embedded Tomcat server uses port 8080 by default in a standard web application.

// in application.properties
// server.port = 9090

// spring initializer
// Spring Initializr is an online tool that generates the initial structure of a Spring Boot project.

// Folder Structure
// 1. DemoApplication.java
// Main entry point of your Spring Boot application.
// 2. HelloController.java
// Contains the endpoints that handle incoming HTTP requests.
// 3. application.properties
// Contains application configuration such as port number and database settings.
// 4. pom.xml
// Contains project dependencies and Maven configuration.

// Main Method
// @SpringBootApplication
// An annotation provides metadata or instructions to the Java/Spring framework.

// SpringApplication.run()
// This starts your Spring Boot application.

// Behind the scenes, Spring Boot:
// 1. Creates and prepares the Spring application context.
// 2. Performs auto-configuration.
// 3. Scans and registers components.
// 4. Starts the embedded web server when web dependencies are present.
// 5. Makes your application ready to accept requests.
// Important: This is not just calling your main class. It starts the Spring application environment.

