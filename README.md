######## Overview ########
This project is a Spring Boot REST API implementation that fetches data from an external API (dummyjson.com/users) and returns the results in a paginated format.
The external API provides 100 users, but does not support pagination.
The API's tasks are:
Retrieve all data (100 users) from the external API
Perform pagination on the internal side
Return a structured response in a paginated format
Provide error handling for invalid parameters and external API failures

######## Tech Stack ########
Java 17+
Spring Boot 3+
Dependencies:
Spring Web
Lombok
Jackson (JSON Parsing)

######## HOW TO RUN MVN TEST ########
./mvnw test
or
mvn test

######## HOW TO RUN MVN ########
Clone project with Git or Extract file zip 
go to project
run > ./mvnw spring-boot:run 
or 
mvn spring-boot:run

running on : http://localhost:8080

######## external data source ########
https://dummyjson.com/users
Response
{
  "users": [ ... ],
  "total": 100,
  "skip": 0,
  "limit": 100
}


######## Example Request ########
GET /api/users?page=1&size=5

url : http://localhost:8080/api/users?page=1&size=5

##Exemple Response OK
{
    "page": 1,
    "size": 5,
    "totalItems": 30,
    "totalPages": 6,
    "data": [
        {
            "id": 1,
            "firstName": "Emily",
            "lastName": "Johnson",
            "age": 29,
            "email": "emily.johnson@x.dummyjson.com"
        },
        {
            "id": 2,
            "firstName": "Michael",
            "lastName": "Williams",
            "age": 36,
            "email": "michael.williams@x.dummyjson.com"
        },
        {
            "id": 3,
            "firstName": "Sophia",
            "lastName": "Brown",
            "age": 43,
            "email": "sophia.brown@x.dummyjson.com"
        },
        {
            "id": 4,
            "firstName": "James",
            "lastName": "Davis",
            "age": 46,
            "email": "james.davis@x.dummyjson.com"
        },
        {
            "id": 5,
            "firstName": "Emma",
            "lastName": "Miller",
            "age": 31,
            "email": "emma.miller@x.dummyjson.com"
        }
    ]
}

######## Error Handling ########
{
  "timestamp": "2025-11-11T10:23:00Z",
  "status": 400,
  "error": "Invalid pagination parameter",
  "message": "Size must be greater than 0"
}

{
  "timestamp": "2025-11-11T10:23:00Z",
  "status": 500,
  "error": "External API error",
  "message": "Failed to call external API"
}




