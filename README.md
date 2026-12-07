# UR Connections

UR Connections is a Spring Boot REST API application designed to manage citizen service requests. Citizens can submit complaints or requests related to services such as water supply, road maintenance, streetlights, and drainage.

The application allows users to create, retrieve, and delete service requests. The request details are stored in a MySQL database.

## Features

- Create citizen service requests
- Retrieve a service request by its ID
- Retrieve all service requests
- Delete a service request by its ID
- Store and manage request details using MySQL
- REST API integration using Spring Boot

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman
- Eclipse IDE

## Project Structure

```text
URConnections
│
├── src/main/java/com/GDGTeam/URConnections
│   ├── URConnectionsApplication.java
│   ├── controller
│   │   └── URConnectionsController.java
│   ├── entity
│   │   └── URConnections.java
│   ├── repo
│   │   └── URConnectionsRepo.java
│   └── service
│       ├── Urconnections.java
│       └── URConnectionServicesImpl.java
│
├── src/main/resources
│   └── application.properties
│
├── pom.xml
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE urconnections;
```

Configure the database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/urconnections
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the username and password with your own MySQL credentials.

## How to Run the Application

1. Clone the repository:

```bash
git clone https://github.com/Tejaswikandru2002/URConnections.git
```

2. Import the project into Eclipse as a Maven project.
3. Start the MySQL server.
4. Configure the database details in `application.properties`.
5. Run `URConnectionsApplication.java` as a Java application.

The application runs on port `2222` if configured in `application.properties`.

## API Endpoints

Base URL:

```text
http://localhost:2222
```

### 1. Check Application

**GET** `/hello`

```text
http://localhost:2222/hello
```

Response:

```text
Springboot is more simpler than java
```

### 2. Create a Service Request

**POST** `/create`

```text
http://localhost:2222/create
```

Request Body:

```json
{
  "citizenname": "Ravi Kumar",
  "phonenumber": "9876543210",
  "email": "ravi@gmail.com",
  "service": "Water Supply",
  "address": "Hyderabad, Telangana",
  "reqdate": "2026-12-07",
  "description": "Irregular water supply in the area",
  "charge": 250,
  "status": "Pending"
}
```

The request ID is generated automatically by the database.

### 3. Get All Service Requests

**GET** `/get`

```text
http://localhost:2222/get
```

Returns all service requests stored in the database.

### 4. Get Service Request by ID

**GET** `/gett/{requestId}`

Example:

```text
http://localhost:2222/gett/8
```

Returns the service request with the specified ID.

### 5. Delete a Service Request

**DELETE** `/del/{requestId}`

Example:

```text
http://localhost:2222/del/8
```

Deletes the service request with the specified ID.

## Testing

The REST API endpoints can be tested using Postman.

- Use GET to retrieve service requests.
- Use POST to create a new service request.
- Use DELETE to remove a service request.
- Verify the response and check the MySQL database to confirm the changes.

## Future Enhancements

- Update service request details
- Add user authentication and authorization
- Add request status tracking
- Develop a frontend for citizen interaction
- Add search and filtering functionality

## Author

Tejaswi Kandru
