# **Java News Aggregator API**

An API for fetching, storing, and searching Hacker News articles about Java, implemented with **Spring Boot**, **PostgreSQL**, and following a clean and modular architecture.

---

## **Features**

- **Fetch Articles**: Automatically fetches and stores the latest Java-related articles from Hacker News every hour using a scheduler.
- **Search Articles**: Supports dynamic filtering by:
    - **Author**
    - **Tags**
    - **Title**
    - **Month of creation**
- **Sorting**: Sort results by author or title in ascending or descending order.
- **Pagination**: Retrieve results in a paginated format.
- **Soft Deletes**: Allows marking articles as deleted without permanently removing them. That way, they are not added back if they are fetched again.
- **JWT Authentication**: Secures all endpoints with JWT-based authentication.
- **Swagger Documentation**: Access comprehensive API documentation at `/api/docs/swagger-ui.html`.

---

## **Technologies Used**

- **Java 21**: For the application backend.
- **Spring Boot**: Core framework for REST API development.
    - Spring Data JPA for database operations.
    - Spring Security for authentication and authorization.
    - Springdoc OpenAPI for API documentation.
- **PostgreSQL**: Relational database for storing articles and tags.
- **MapStruct**: For mapping between entities and DTOs.
- **Docker**: Containerized application deployment.
- **Gradle**: Build automation and dependency management.

---

## **Setup Instructions**

### **1. Clone the Repository**

```bash
git clone https://github.com/reigncl/Andres-Herrera-JAVA-BE.git
cd Andres-Herrera-JAVA-BE
```

### **2. Start PostgreSQL and the Application**

#### **Using Docker Compose**

Run the following command to start PostgreSQL and the API:

```bash
./gradlew composeUp
```

This will:
- Start a PostgreSQL container.
- Build and run the API container.

### **3. Access the API**

- **Base URL**: `http://localhost:8080`
- **Swagger Documentation**: `http://localhost:8080/api/docs/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api/docs`

---

## **Key Endpoints**

| Method   | Endpoint           | Description                                              | Authentication |
|----------|--------------------|----------------------------------------------------------|----------------|
| `POST`   | `/auth/register`   | Register new user and receive a JWT token                | No             |
| `POST`   | `/auth/login`      | Authenticate and receive a JWT token                     | No             |
| `POST`   | `/articles/search` | Search for articles with filters, sorting and pagination | Yes            |
| `DELETE` | `/articles`        | Delete an article                                        | Yes            |

---

## **Run Tests**

Run unit tests and check code coverage using:

```bash
./gradlew test
```

---

## Future improvements

### 1. Field Validation
  - Implement validation for filters and sorting criteria in ArticleSearchRequest.
  - Return meaningful error responses for invalid inputs.

### 2. Docker Hub Integration
  - Publish the Docker image to Docker Hub for easier deployment.
  - Automate image tagging and versioning using GitHub Actions.

### 3. Testing Enhancements
  - Increase test coverage for edge cases and error scenarios.
  - Add integration tests using test containers.