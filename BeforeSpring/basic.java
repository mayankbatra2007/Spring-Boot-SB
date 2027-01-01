package BeforeSpring;
import java.net.*;
class Student {
    int id;
    String name;
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void display() {
        System.out.println(id + " " + name);
    }
}
public class basic {
    
}
// we have Student class
// We can create objects, store student data and perform operations.
// How will someone access this Java application from a browser?
// http://localhost:8080/students
// How will the browser communicate with our Java code?
// This brings us to Java Networking.

// Java Networking using Sockets
// - Socket
// - ServerSocket



// public class Server {
//     public static void main(String[] args) throws Exception {
//         ServerSocket server = new ServerSocket(5000);
//         System.out.println("Server started");
//         Socket socket = server.accept();
//         System.out.println("Client connected");
//     }
// }
// ServerSocket waits for incoming connections.
// Socket represents a connection between client and server.
// accept() waits until a client connects
// Core Java provides networking capabilities, but it doesn't automatically provide a complete web application framework.

// That leads us to Servlets.

// A Servlet is a Java technology used to create dynamic web applications.
// Servlet is a Java class that receives HTTP requests, processes them and sends HTTP responses.
// import java.io.*;
// import jakarta.servlet.*;
// import jakarta.servlet.http.*;
// import jakarta.servlet.annotation.*;

// @WebServlet("/hello")
// public class HelloServlet extends HttpServlet {
//     @Override
//     protected void doGet(
//         HttpServletRequest request,
//         HttpServletResponse response
//     ) throws IOException {
//         response.setContentType("text/html");
//         PrintWriter out = response.getWriter();
//         out.println("<h1>Hello Mayank!</h1>");
//     }
// }