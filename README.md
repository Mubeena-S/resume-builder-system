# Resume System Backend

A backend system for managing user resumes, built with **Java**, **Spring Boot**, **Hibernate**, **JPA**, and **MySQL**. This project allows users to create, update, view, and delete resumes along with associated projects. JWT authentication is implemented for secure access.

## Features

- User registration and login with **JWT authentication**
- Create, update, and delete resumes
- Add multiple projects to each resume
- Secure endpoints for authenticated users only
- Ownership validation (users can only modify their own resumes)

## Technologies Used

- **Java 17**
- **Spring Boot**
- **Spring Security**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **JWT (JSON Web Token)**
- **Maven**
- **RESTful APIs**

## Project Structure

src/
├── main/
│ ├── java/com/resumesystem
│ │ ├── config # Security, JWT, CORS configurations
│ │ ├── controller # REST controllers
│ │ ├── dto # Data Transfer Objects
│ │ ├── entity # JPA entities
│ │ ├── repository # Spring Data JPA repositories
│ │ ├── service # Business logic services
│ │ └── util # Utility classes
│ └── resources/
│ └── application.properties
└── test/
└── java/com/resumesystem


## API Endpoints

### User

- `POST /api/users/register` - Register new user  
- `POST /api/users/login` - Login user (returns JWT token)

### Resumes

- `POST /api/resumes/create` - Create new resume  
- `GET /api/resumes/user/resumes` - Get all resumes of logged-in user  
- `GET /api/resumes/{resumeId}` - Get a single resume by ID  
- `PUT /api/resumes/{resumeId}` - Update resume by ID  
- `DELETE /api/resumes/{resumeId}` - Delete resume by ID  

> **Note:** All `/api/resumes/**` endpoints require a valid **JWT token**.

## Setup & Run

1. **Clone the repository**  

```bash
git clone https://github.com/Mubeena-S/resume-builder-system.git
cd resume-system-backend
2. Configure MySQL database
Update src/main/resources/application.properties with your MySQL credentials:
# ===============================
# = DATABASE CONFIGURATION =
# ===============================
spring.datasource.url=jdbc:mysql://localhost:3306/resume_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# ===============================
# = JPA / HIBERNATE CONFIGURATION =
# ===============================
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# ===============================
# = SERVER PORT (optional) =
# ===============================
server.port=8086
spring.main.allow-bean-definition-overriding=true

3. Build & run the project
   mvn clean install
   mvn spring-boot:run

4. Test API endpoints
   Use Postman or any REST client.
   Remember to include the JWT token in the Authorization header:
   Authorization: Bearer <your-token>

## **Future Enhancements**

- Add frontend UI with ReactJS
- Implement advanced search for resumes
- Add email notifications for users
- Integrate cloud database for scalability
- Add user roles and permissions

## **Author**

**Mubeena Savalagi**  
Email: **savalagimubeena@gmail.com**  
GitHub: **[Mubeena-S](https://github.com/Mubeena-S)**
