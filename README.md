# Challenge API

## Overview

This project is a RESTful API built with Spring Boot for managing passengers and flights. It supports JWT authentication and provides endpoints for creating passengers, associating flights, and retrieving passenger flight information.

## Technologies

- Java
- Spring Boot
- Gradle
- H2 Database (for development)
- JWT (JSON Web Token) for authentication

## Setup

## API Documentation (Swagger)

After starting the application, access the Swagger UI at:
http://localhost:8080/swagger-ui.html

## Token
Use your JWT token in the "Authorize" button to test secured endpoints.

## Example JWT Token
For testing secured endpoints, use this JWT token:

eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiLCJST0xFX0FETUlOIl0sInN1YiI6InN3YWdnZXItdXNlciIsImlhdCI6MTc1OTc4MzEzMCwiZXhwIjoxNzU5ODY5NTMwfQ.wg8bwFp6xdi91ojlmjP2fdWFID-Hacd_Slbpyt0UCnQ

- In Swagger UI, click "Authorize" and paste the token above.
- For manual requests, add the header:
- Authorization: Bearer <token>
- OBs: You can also obtain a JWT token by making a request to the token API endpoint.


## Notes

Use '/api/token' only for local testing. In production, integrate with an identity provider and manage secrets securely.

## Api Calls

# Create a passenger
curl -X POST http://localhost:8080/passanger \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiLCJST0xFX0FETUlOIl0sInN1YiI6InN3YWdnZXItdXNlciIsImlhdCI6MTc1OTc4MzEzMCwiZXhwIjoxNzU5ODY5NTMwfQ.wg8bwFp6xdi91ojlmjP2fdWFID-Hacd_Slbpyt0UCnQ" \
  -d '{"name": "John Doe", "email": "john.doe@email.com", "phone": "123456789"}'

# Assign a flight to a passenger
curl -X POST http://localhost:8080/passanger/1/flight/1 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiLCJST0xFX0FETUlOIl0sInN1YiI6InN3YWdnZXItdXNlciIsImlhdCI6MTc1OTc4MzEzMCwiZXhwIjoxNzU5ODY5NTMwfQ.wg8bwFp6xdi91ojlmjP2fdWFID-Hacd_Slbpyt0UCnQ"

# Get flights for a passenger
curl -X GET http://localhost:8080/passanger/1/flights \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiLCJST0xFX0FETUlOIl0sInN1YiI6InN3YWdnZXItdXNlciIsImlhdCI6MTc1OTc4MzEzMCwiZXhwIjoxNzU5ODY5NTMwfQ.wg8bwFp6xdi91ojlmjP2fdWFID-Hacd_Slbpyt0UCnQ"
