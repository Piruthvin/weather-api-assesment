Weather Data REST API

A Spring Boot based REST API that loads weather data from a CSV file and provides dynamic filtering and sorting capabilities.
Features
- Load weather data from CSV file
- Filter weather data by:
  - Date range
  - Weather condition
- Dynamic sorting (asc / desc)
- Clean layered architecture
- Uses JPA Specifications for dynamic query building
- Swagger API documentation

Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

Project Architecture

Controller → Service → Repository → Database

- **Controller**: Handles REST API requests
- **Service**: Business logic & dynamic filtering
- **Repository**: Database interaction using JPA
- **Entity**: Maps Java object to DB table

API Endpoint

### Get Weather Data
GET /weather
### Optional Query Parameters

| Parameter   | Description |
|------------|------------|
| start      | Start date (yyyy-MM-ddTHH:mm:ss) |
| end        | End date |
| condition  | Weather condition (Rain, Fog, etc.) |
| sortBy     | Field to sort by |
| direction  | asc / desc |

### Example Request
http://localhost:8080/weather?start=2023-01-01T00:00:00&end=2023-01-05T00:00:00&condition=Rain&sortBy=tempm&direction=desc

## Key Concepts Used

- JPA Entity Mapping
- Dynamic Query using Specification
- Sorting using Spring Data Sort
- Dependency Injection
- REST API Development
- Swagger API documentation

## ⚙️ How to Run

1. Clone the repository:
git clone https://github.com/your-username/weather-api-assesment.git
2. Navigate into the project folder:
cd weather-api-assesment
3. Configure `application.properties` with your database details.
4. Run the application:
mvn spring-boot:run
5. The server will start at:
http://localhost:8080
6. Open in browser:
http://localhost:8080/weather
## 🔐 Default Login Credentials (Spring Security)
If Spring Security is enabled, the application will ask for login credentials.
- **Username:** `user`
- **Password:** (Displayed in the console when the application starts)
Example console output:
Using generated security password: xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx
Copy that password and use it to log in.

## Future Improvements

- Pagination support
- Global Exception Handling
- DTO layer instead of exposing entity

## Author

Piruthvin M
