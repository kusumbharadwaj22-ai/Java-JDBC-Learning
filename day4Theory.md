
# Day 4 - HTTP and REST API

## 1. HTTP
HTTP stands for Hypertext Transfer Protocol.
It is used for communication between clients and servers.

## 2. HTTP Request Structure
An HTTP request contains:

1. Request Line
2. Headers
3. Blank Line
4. Request Body (optional)

Example:

GET /students/1 HTTP/1.1
Host: localhost:8080
Accept: application/json

## 3. HTTP Response Structure
An HTTP response contains:

1. Status Line
2. Headers
3. Blank Line
4. Response Body (optional)

Example:

HTTP/1.1 200 OK
Content-Type: application/json

{
"id": 1,
"name": "Rahul",
"age": 21,
"course": "Java"
}

## 4. HTTP Methods

- GET - Retrieve data
- POST - Create data
- PUT - Replace an existing resource
- PATCH - Partially update a resource
- DELETE - Delete a resource

## 5. REST API

REST stands for Representational State Transfer.

REST is an architectural style used for designing APIs.

Examples:

GET /students       - Get all students
GET /students/1     - Get student with ID 1
POST /students      - Add a student
PUT /students/1     - Replace student 1
PATCH /students/1   - Partially update student 1
DELETE /students/1  - Delete student 1

## 6. HTTP Status Codes

- 200 - OK
- 201 - Created
- 204 - No Content
- 400 - Bad Request
- 401 - Unauthorized
- 403 - Forbidden
- 404 - Not Found
- 500 - Internal Server Error

## 7. JSON

JSON stands for JavaScript Object Notation.

It is a lightweight data format used for exchanging information between clients and servers.

## 8. Postman

Postman is an API testing tool used to send HTTP requests and inspect server responses.

## 9. Tomorrow's Practical Tasks

- Practice GET requests
- Practice GET by ID
- Practice POST
- Practice PUT
- Practice PATCH
- Practice DELETE
- Implement Java HttpClient
- Test requests using Postman
