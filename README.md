# GreetingApp

A Spring Boot Greeting App with full CRUD operations using JPA and H2 Database.

## BridgeLabz - PP02: Greeting App Development

### Architecture
```
controller/  → GreetingController
service/     → IGreetingService (interface) + GreetingService
repository/  → GreetingRepository (JPA)
model/       → Greeting (Entity) + GreetingDTO
```

### Use Cases

| UC | Description | Method | Endpoint |
|----|-------------|--------|----------|
| UC1 | Return Greeting JSON for HTTP methods | GET | `/greeting` |
| UC2 | Service layer returns "Hello World" | GET | `/greeting` |
| UC3 | Smart greeting (firstName+lastName / firstName / lastName / Hello World) | POST | `/greeting` |
| UC4 | Save greeting to repository | POST | `/greeting` |
| UC5 | Find greeting by Id | GET | `/greeting/{id}` |
| UC6 | List all greetings | GET | `/greetings` |
| UC7 | Edit greeting by Id | PUT | `/greeting/{id}` |
| UC8 | Delete greeting by Id | DELETE | `/greeting/{id}` |

### Tech Stack
- Java 21
- Spring Boot 3.2.5
- Spring Data JPA
- H2 In-Memory Database
- Maven

### How to Run
```bash
./mvnw spring-boot:run
```

### H2 Console
```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:greetingdb
Username: sa
Password: (empty)
```

### CURL Commands
```bash
# UC1 & UC2 - Get simple greeting
curl localhost:8080/greeting -w "\n"

# UC3 & UC4 - Save greeting with both names
curl -X POST -H "Content-Type: application/json" \
  -d '{"firstName":"Mark","lastName":"Taylor"}' \
  http://localhost:8080/greeting -w "\n"

# UC3 & UC4 - Save greeting with firstName only
curl -X POST -H "Content-Type: application/json" \
  -d '{"firstName":"Mark","lastName":""}' \
  http://localhost:8080/greeting -w "\n"

# UC3 & UC4 - Save greeting with no name
curl -X POST -H "Content-Type: application/json" \
  -d '{"firstName":"","lastName":""}' \
  http://localhost:8080/greeting -w "\n"

# UC5 - Find by id
curl localhost:8080/greeting/1 -w "\n"

# UC6 - List all
curl localhost:8080/greetings -w "\n"

# UC7 - Edit greeting
curl -X PUT -H "Content-Type: application/json" \
  -d '{"message":"Hello Updated!"}' \
  http://localhost:8080/greeting/1 -w "\n"

# UC8 - Delete greeting
curl -X DELETE localhost:8080/greeting/1 -w "\n"
```
