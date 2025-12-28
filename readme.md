# Student REST API

A simple Spring Boot–based RESTful API for managing student data. This project demonstrates clean REST design using Controller–Service–Repository architecture, DTO mapping, validation, and CRUD operations.

⸻

## 🚀 Features
•	Create, Read, Update, Delete (CRUD) operations for Students\
•	DTO-based request/response handling\
•	Partial updates using PATCH\
•	Input validation using Jakarta Validation\
•	Clean layered architecture (Controller → Service → Repository)\
•	Model mapping configuration

⸻

## 🛠 Tech Stack
•	Java\
•	Spring Boot\
•	Spring Web (REST)\
•	Spring Data JPA\
•	Hibernate\
•	Lombok\
•	Jakarta Validation\
•	Maven / Gradle (depending on your setup)

⸻

## 📁 Project Structure

StudentRestAPI
├── src/main/java/org/example
│   ├── controller        # REST Controllers
│   ├── service           # Service interfaces
│   ├── serviceImplementation # Service implementations
│   ├── repository        # JPA repositories
│   ├── entity            # JPA entities
│   ├── dto               # Data Transfer Objects
│   ├── config            # Mapper & configuration classes
│   └── Main.java         # Application entry point

⸻

## 🔗 API Endpoints

### ➤ Get all students

    GET /students

### ➤ Get student by ID

    GET /students/{id}

### ➤ Add a new student

    POST /students

### Request Body:

    {
    "name": "John Doe",
    "email": "john@example.com",
    "age": 21
    }

### ➤ Update a student (Full update)

    PUT /students/{id}

### ➤ Update a student (Partial update)

    PATCH /students/{id}

### Example Body:

    {
    "email": "newemail@example.com"
    }

### ➤ Delete a student

    DELETE /students/{id}


⸻

▶️ How to Run
1.	Clone the repository

    git clone <repository-url>

2.	Navigate to the project directory

    cd StudentRestAPI

3.	Run the application

    ./mvnw spring-boot:run
# or
    mvn spring-boot:run

4.	Application will start on:

    http://localhost:8080


⸻

🧪 Testing the API

You can test the endpoints using:\
•	Postman\
•	cURL\
•	Browser (for GET requests)

⸻

📌 Learning Objectives\
•	Understanding RESTful API design\
•	DTO vs Entity separation\
•	Service abstraction and implementation\
•	Partial updates using PATCH\
•	Validation and clean code practices

⸻

📄 License

This project is for educational purposes.

⸻

✨ Author

Parmod Kumar

Developed as a learning project to strengthen backend development concepts using Spring Boot.