package ClientServerArchitecture;

public class basic {
    
}
// Client-Server Architecture is a network architecture in which two main components, 
// Client and Server, communicate with each other to exchange data and provide services.

// Client: Requests services or resources
// Server: Receives requests, processes them, and sends responses.

// Components
// Component	Function
// Client	Sends requests
// Server	Processes requests
// Network	Connects client and server
// Protocol	Defines communication rules
// Database	Stores application data

// HTTP and HTTPS (Hypertext Transfer Protocol)
// TTP and HTTPS are communication protocols used to transfer data 
// between a client (browser) and a server over a network.

// HTTP
// It follows a request-response model.
// - it is stateless (does not remember previous requests by default).
// - It transfers HTML, CSS, JavaScript, images, JSON, etc.
// - HTTP does not provide encryption by itself.

// HTTPS (secure)
// It uses SSL/TLS encryption to protect communication between the client and server

// Data is encrypted during transmission.
// Server and client communicate securely.
// Provides authentication of the server through digital certificates.

// SSL (Secure Sockets Layer) and TLS (Transport Layer Security) are cryptographic protocols used to secure communication.
// - SSL: Older protocol, now deprecated.
// - TLS: Modern and secure replacement for SSL.
// - HTTPS uses TLS to encrypt HTTP communication.

// Request Format
// HTTP Request is a message sent by a client (browser, frontend, mobile app) to a server to request a resource or perform an operation.
// client <---> server
// Browser search coderarmy.in -> req -> server of coderarmy
// GET /courses
// Host: www.coderarmy.in

// Req structure
// 1. Method name
// 2.URL/Path
// 3. headers
// 4. Body

// METHOD /path HTTP/version
// Host: example.com
// Header-Name: Header-Value
// Content-Type: application/json
// Authorization: Bearer token
// {
//     "name": "Mayank",
//     "age": 19
// }

// POST /users HTTP/1.1
// Host: example.com
// Content-Type: application/json
// {
//     "name": "Mayank",
//     "email": "mayank@gmail.com"
// }
// GET /users/10 HTTP/1.1
// Host: example.com
// Accept: application/json

// Response Structure
// An HTTP Response is a message sent by the server to the client after receiving and processing an HTTP request.
// Parts of Response
// 1. status code
// 2. Response Headers
// 3. Response Body

// HTTP/1.1 200 OK
// Content-Type: application/json
// Content-Length: 65
// Server: Express
// {
//     "name": "Mayank",
//     "message": "User fetched successfully"
// }